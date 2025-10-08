package com.tencent.liteav.videobase.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.util.LiteavLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: f, reason: collision with root package name */
    private static final Object f28337f = new Object();

    /* renamed from: g, reason: collision with root package name */
    private static c f28338g;

    /* renamed from: a, reason: collision with root package name */
    final Context f28339a;

    /* renamed from: e, reason: collision with root package name */
    private final Handler f28343e;

    /* renamed from: b, reason: collision with root package name */
    final HashMap<BroadcastReceiver, ArrayList<b>> f28340b = new HashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final HashMap<String, ArrayList<b>> f28342d = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList<a> f28341c = new ArrayList<>();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final Intent f28345a;

        /* renamed from: b, reason: collision with root package name */
        final ArrayList<b> f28346b;

        public a(Intent intent, ArrayList<b> arrayList) {
            this.f28345a = intent;
            this.f28346b = arrayList;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        final IntentFilter f28347a;

        /* renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f28348b;

        /* renamed from: c, reason: collision with root package name */
        boolean f28349c;

        /* renamed from: d, reason: collision with root package name */
        boolean f28350d;

        public final String toString() {
            StringBuilder sb6 = new StringBuilder(128);
            sb6.append("Receiver{");
            sb6.append(this.f28348b);
            sb6.append(" filter=");
            sb6.append(this.f28347a);
            if (this.f28350d) {
                sb6.append(" DEAD");
            }
            sb6.append("}");
            return sb6.toString();
        }
    }

    private c(Context context) {
        this.f28339a = context;
        this.f28343e = new Handler(context.getMainLooper()) { // from class: com.tencent.liteav.videobase.utils.c.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int size;
                a[] aVarArr;
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                c cVar = c.this;
                while (true) {
                    synchronized (cVar.f28340b) {
                        size = cVar.f28341c.size();
                        if (size <= 0) {
                            return;
                        }
                        aVarArr = new a[size];
                        cVar.f28341c.toArray(aVarArr);
                        cVar.f28341c.clear();
                    }
                    for (int i16 = 0; i16 < size; i16++) {
                        a aVar = aVarArr[i16];
                        int size2 = aVar.f28346b.size();
                        for (int i17 = 0; i17 < size2; i17++) {
                            b bVar = aVar.f28346b.get(i17);
                            if (!bVar.f28350d) {
                                bVar.f28348b.onReceive(cVar.f28339a, aVar.f28345a);
                            }
                        }
                    }
                }
            }
        };
    }

    public static c a() {
        c cVar;
        synchronized (f28337f) {
            if (f28338g == null) {
                f28338g = new c(ContextUtils.getApplicationContext());
            }
            cVar = f28338g;
        }
        return cVar;
    }

    public final boolean a(Intent intent) {
        int i16;
        String str;
        ArrayList arrayList;
        ArrayList<b> arrayList2;
        String str2;
        synchronized (this.f28340b) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f28339a.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z16 = (intent.getFlags() & 8) != 0;
            if (z16) {
                LiteavLog.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
            }
            ArrayList<b> arrayList3 = this.f28342d.get(intent.getAction());
            if (arrayList3 != null) {
                if (z16) {
                    LiteavLog.v("LocalBroadcastManager", "Action list: ".concat(String.valueOf(arrayList3)));
                }
                ArrayList arrayList4 = null;
                int i17 = 0;
                while (i17 < arrayList3.size()) {
                    b bVar = arrayList3.get(i17);
                    if (z16) {
                        LiteavLog.v("LocalBroadcastManager", "Matching against filter " + bVar.f28347a);
                    }
                    if (bVar.f28349c) {
                        if (z16) {
                            LiteavLog.v("LocalBroadcastManager", "  Filter's target already added");
                        }
                        i16 = i17;
                        arrayList2 = arrayList3;
                        str = action;
                        str2 = strResolveTypeIfNeeded;
                        arrayList = arrayList4;
                    } else {
                        i16 = i17;
                        str = action;
                        arrayList = arrayList4;
                        arrayList2 = arrayList3;
                        str2 = strResolveTypeIfNeeded;
                        int iMatch = bVar.f28347a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                        if (iMatch >= 0) {
                            if (z16) {
                                LiteavLog.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                            }
                            arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                            arrayList4.add(bVar);
                            bVar.f28349c = true;
                            i17 = i16 + 1;
                            action = str;
                            arrayList3 = arrayList2;
                            strResolveTypeIfNeeded = str2;
                        } else if (z16) {
                            LiteavLog.v("LocalBroadcastManager", "  Filter did not match: ".concat(iMatch != -4 ? iMatch != -3 ? iMatch != -2 ? iMatch != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
                        }
                    }
                    arrayList4 = arrayList;
                    i17 = i16 + 1;
                    action = str;
                    arrayList3 = arrayList2;
                    strResolveTypeIfNeeded = str2;
                }
                ArrayList arrayList5 = arrayList4;
                if (arrayList5 != null) {
                    for (int i18 = 0; i18 < arrayList5.size(); i18++) {
                        ((b) arrayList5.get(i18)).f28349c = false;
                    }
                    this.f28341c.add(new a(intent, arrayList5));
                    if (!this.f28343e.hasMessages(1)) {
                        this.f28343e.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }
}
