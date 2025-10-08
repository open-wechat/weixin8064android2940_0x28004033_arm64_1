package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class a8 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f179871a;

    /* renamed from: b, reason: collision with root package name */
    public final u7 f179872b;

    /* renamed from: c, reason: collision with root package name */
    public s7 f179873c;

    /* renamed from: d, reason: collision with root package name */
    public final SharedPreferences f179874d;

    /* renamed from: e, reason: collision with root package name */
    public View f179875e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f179876f;

    /* renamed from: h, reason: collision with root package name */
    public tw4.d5 f179878h;

    /* renamed from: i, reason: collision with root package name */
    public final View f179879i;

    /* renamed from: j, reason: collision with root package name */
    public final View f179880j;

    /* renamed from: l, reason: collision with root package name */
    public t7 f179882l;

    /* renamed from: m, reason: collision with root package name */
    public final z7 f179883m;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f179877g = null;

    /* renamed from: k, reason: collision with root package name */
    public boolean f179881k = true;

    public a8(Context context, View view, View view2, z7 z7Var) {
        this.f179875e = null;
        this.f179876f = null;
        this.f179871a = context;
        this.f179879i = view;
        this.f179880j = view2;
        this.f179872b = new u7(context);
        this.f179874d = context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0);
        this.f179883m = z7Var;
        View viewInflate = View.inflate(context, R.layout.f44546tc, null);
        this.f179875e = viewInflate;
        this.f179876f = (ImageView) viewInflate.findViewById(R.id.llu);
        tw4.d5 d5Var = new tw4.d5(this.f179875e, -2, -2, false);
        this.f179878h = d5Var;
        d5Var.setBackgroundDrawable(new ColorDrawable(0));
        this.f179878h.setOutsideTouchable(true);
        this.f179875e.setOnClickListener(new v7(this));
    }

    public final float a(int i16) {
        return TypedValue.applyDimension(1, i16, this.f179871a.getResources().getDisplayMetrics());
    }

    public s7 b() {
        String str;
        long j16;
        String str2;
        Cursor cursorQuery;
        u7 u7Var = this.f179872b;
        if (u7Var == null) {
            return null;
        }
        u7Var.getClass();
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"_id", "_data", "date_added"};
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        try {
            if (Build.VERSION.SDK_INT < 30 || com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationInfo().targetSdkVersion < 30) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecentPhotoTips.ImageQuery", "query excludeImageWithFeatureDate", null);
                str = "";
                j16 = 0;
                try {
                    cursorQuery = u7Var.f180267b.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, "date_added <= ?", new String[]{jCurrentTimeMillis + ""}, "date_added desc limit 1");
                } catch (Exception e16) {
                    e = e16;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecentPhotoTips.ImageQuery", "query photo exception e : %s", e.toString());
                    arrayList = null;
                    if (arrayList != null) {
                    }
                    return null;
                }
            } else {
                Bundle bundle = new Bundle();
                bundle.putInt("android:query-arg-limit", 1);
                bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date_added"});
                bundle.putInt("android:query-arg-sort-direction", 1);
                bundle.putString("android:query-arg-sql-selection", "date_added <= ?");
                bundle.putStringArray("android:query-arg-sql-selection-args", new String[]{jCurrentTimeMillis + ""});
                cursorQuery = u7Var.f180267b.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, strArr, bundle, null);
                str = "";
                j16 = 0;
            }
            if (cursorQuery != null) {
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_id"));
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("date_added"));
                        if (com.tencent.mm.sdk.platformtools.x8.K0(string2) || !com.tencent.mm.vfs.w6.k(string2)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecentPhotoTips.ImageQuery", "file not exist", null);
                        } else if (string2.startsWith(vj0.b.m())) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentPhotoTips.ImageQuery", "exclude weixin path image", null);
                        } else {
                            s7 s7Var = new s7();
                            s7Var.f180219a = com.tencent.mm.sdk.platformtools.x8.U(string, j16);
                            s7Var.f180221c = com.tencent.mm.sdk.platformtools.x8.U(string3, j16);
                            if (!com.tencent.mm.sdk.platformtools.x8.K0(string2) && com.tencent.mm.vfs.w6.k(string2)) {
                                s7Var.f180220b = string2;
                            }
                            if (com.tencent.mm.sdk.platformtools.x8.K0(s7Var.f180220b) && com.tencent.mm.sdk.platformtools.x8.K0(s7Var.f180220b)) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecentPhotoTips.ImageQuery", "thumb file and orignal file both not exist", null);
                            } else {
                                arrayList.add(s7Var);
                            }
                        }
                    } while (cursorQuery.moveToNext());
                }
                cursorQuery.close();
            }
        } catch (Exception e17) {
            e = e17;
            str = "";
            j16 = 0;
        }
        if (arrayList != null || arrayList.size() == 0) {
            return null;
        }
        s7 s7Var2 = (s7) arrayList.get(0);
        if (s7Var2 != null) {
            if (com.tencent.mm.sdk.platformtools.x8.H1(s7Var2.f180221c) < j16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RecentImageBubble", "we found u have a future pic that lead to forbid this featur. file : %s", s7Var2.f180220b);
                return null;
            }
        }
        if (s7Var2 != null && (str2 = s7Var2.f180220b) != null && str2.contains("/MicroMsg/")) {
            return null;
        }
        if (s7Var2 != null) {
            if (com.tencent.mm.sdk.platformtools.x8.H1(s7Var2.f180221c) <= 30) {
                if (this.f179874d.getString("chattingui_recent_shown_image_path", str).equals(s7Var2.f180220b)) {
                    return null;
                }
                return s7Var2;
            }
        }
        return null;
    }
}
