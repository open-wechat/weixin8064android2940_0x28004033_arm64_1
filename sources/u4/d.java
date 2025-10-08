package u4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes11.dex */
public final class d {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f369740f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static d f369741g;

    /* renamed from: a, reason: collision with root package name */
    public final Context f369742a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f369743b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f369744c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f369745d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final Handler f369746e;

    public d(Context context) {
        this.f369742a = context;
        this.f369746e = new a(this, context.getMainLooper());
    }

    public static d a(Context context) {
        d dVar;
        synchronized (f369740f) {
            if (f369741g == null) {
                f369741g = new d(context.getApplicationContext());
            }
            dVar = f369741g;
        }
        return dVar;
    }

    public void b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f369743b) {
            c cVar = new c(intentFilter, broadcastReceiver);
            ArrayList arrayList = (ArrayList) this.f369743b.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                this.f369743b.put(broadcastReceiver, arrayList);
            }
            arrayList.add(cVar);
            for (int i16 = 0; i16 < intentFilter.countActions(); i16++) {
                String action = intentFilter.getAction(i16);
                ArrayList arrayList2 = (ArrayList) this.f369744c.get(action);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList(1);
                    this.f369744c.put(action, arrayList2);
                }
                arrayList2.add(cVar);
            }
        }
    }

    public boolean c(Intent intent) {
        int i16;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        boolean z16;
        synchronized (this.f369743b) {
            String action = intent.getAction();
            String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f369742a.getContentResolver());
            Uri data = intent.getData();
            String scheme = intent.getScheme();
            Set<String> categories = intent.getCategories();
            boolean z17 = true;
            boolean z18 = (intent.getFlags() & 8) != 0;
            if (z18) {
                intent.toString();
            }
            ArrayList arrayList3 = (ArrayList) this.f369744c.get(intent.getAction());
            if (arrayList3 != null) {
                if (z18) {
                    arrayList3.toString();
                }
                ArrayList arrayList4 = null;
                int i17 = 0;
                while (i17 < arrayList3.size()) {
                    c cVar = (c) arrayList3.get(i17);
                    if (z18) {
                        Objects.toString(cVar.f369736a);
                    }
                    if (cVar.f369738c) {
                        i16 = i17;
                        arrayList2 = arrayList3;
                        str = action;
                        str2 = strResolveTypeIfNeeded;
                        arrayList = arrayList4;
                        z16 = z17;
                    } else {
                        IntentFilter intentFilter = cVar.f369736a;
                        String str3 = action;
                        String str4 = strResolveTypeIfNeeded;
                        i16 = i17;
                        str = action;
                        arrayList = arrayList4;
                        arrayList2 = arrayList3;
                        str2 = strResolveTypeIfNeeded;
                        z16 = z17;
                        int iMatch = intentFilter.match(str3, str4, scheme, data, categories, "LocalBroadcastManager");
                        if (iMatch >= 0) {
                            if (z18) {
                                Integer.toHexString(iMatch);
                            }
                            arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                            arrayList4.add(cVar);
                            cVar.f369738c = z16;
                        }
                        i17 = i16 + 1;
                        z17 = z16;
                        action = str;
                        arrayList3 = arrayList2;
                        strResolveTypeIfNeeded = str2;
                    }
                    arrayList4 = arrayList;
                    i17 = i16 + 1;
                    z17 = z16;
                    action = str;
                    arrayList3 = arrayList2;
                    strResolveTypeIfNeeded = str2;
                }
                ArrayList arrayList5 = arrayList4;
                boolean z19 = z17;
                if (arrayList5 != null) {
                    for (int i18 = 0; i18 < arrayList5.size(); i18++) {
                        ((c) arrayList5.get(i18)).f369738c = false;
                    }
                    this.f369745d.add(new b(intent, arrayList5));
                    if (!this.f369746e.hasMessages(z19 ? 1 : 0)) {
                        this.f369746e.sendEmptyMessage(z19 ? 1 : 0);
                    }
                    return z19;
                }
            }
            return false;
        }
    }

    public void d(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f369743b) {
            ArrayList arrayList = (ArrayList) this.f369743b.remove(broadcastReceiver);
            if (arrayList == null) {
                return;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                c cVar = (c) arrayList.get(size);
                cVar.f369739d = true;
                for (int i16 = 0; i16 < cVar.f369736a.countActions(); i16++) {
                    String action = cVar.f369736a.getAction(i16);
                    ArrayList arrayList2 = (ArrayList) this.f369744c.get(action);
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            c cVar2 = (c) arrayList2.get(size2);
                            if (cVar2.f369737b == broadcastReceiver) {
                                cVar2.f369739d = true;
                                arrayList2.remove(size2);
                            }
                        }
                        if (arrayList2.size() <= 0) {
                            this.f369744c.remove(action);
                        }
                    }
                }
            }
        }
    }
}
