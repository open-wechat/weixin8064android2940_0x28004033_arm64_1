package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f75817d;

    /* renamed from: e */
    public final /* synthetic */ c f75818e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75819f;

    /* renamed from: g */
    public final /* synthetic */ int f75820g;

    /* renamed from: h */
    public final /* synthetic */ j f75821h;

    public d(j jVar, Context context, c cVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f75821h = jVar;
        this.f75817d = context;
        this.f75818e = cVar;
        this.f75819f = lVar;
        this.f75820g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity = (Activity) this.f75817d;
        c cVar = this.f75818e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75819f;
        int i16 = this.f75820g;
        j jVar = this.f75821h;
        jVar.getClass();
        String[] strArr = {activity.getString(R.string.gp7), activity.getString(R.string.gp6)};
        i1 i1Var = new i1((Context) activity, 1, false);
        i1Var.f198461i = new e(jVar, strArr);
        i1Var.f198469q = new h(jVar, cVar, activity, lVar, i16);
        i1Var.A = new i(jVar, lVar, i16);
        i1Var.u();
    }
}
