package com.tencent.mm.plugin.appbrand;

import android.app.Activity;
import android.view.View;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class rf extends nb1.b {

    /* renamed from: l, reason: collision with root package name */
    public final nb1.g f83343l;

    /* renamed from: m, reason: collision with root package name */
    public Activity f83344m;

    /* renamed from: n, reason: collision with root package name */
    public nb1.m f83345n;

    /* renamed from: o, reason: collision with root package name */
    public int f83346o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f83347p;

    /* renamed from: q, reason: collision with root package name */
    public nb1.m f83348q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rf(nb1.g windowAndroid, nb1.i iVar, Activity activity) {
        super(windowAndroid, iVar);
        kotlin.jvm.internal.o.g(windowAndroid, "windowAndroid");
        this.f83343l = windowAndroid;
        this.f83344m = activity;
        this.f83345n = nb1.m.PORTRAIT;
        this.f83346o = 1;
    }

    @Override // nb1.k
    public nb1.m a() {
        return this.f83348q;
    }

    @Override // nb1.b, nb1.k
    public void e(View view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        super.e(view, i16);
        h(i16);
        Iterator it = this.f309613i.iterator();
        while (it.hasNext()) {
            ((nb1.c) it.next()).o();
        }
        this.f83347p = true;
    }

    @Override // nb1.b, nb1.k
    public boolean g() {
        boolean z16 = this.f309615k;
        boolean z17 = false;
        if (z16) {
            this.f83347p = false;
        }
        if (super.g()) {
            boolean zB = nb1.m.b(this.f83345n);
            nb1.g gVar = this.f83343l;
            if (zB) {
                gVar.setSoftOrientation("landscape");
            } else {
                gVar.setSoftOrientation("portrait");
            }
            Activity activity = this.f83344m;
            if (activity != null) {
                kotlin.jvm.internal.o.d(activity);
                activity.setRequestedOrientation(this.f83346o);
            }
            i();
            z17 = true;
        } else if (z16) {
            this.f309615k = false;
            i();
            return true;
        }
        this.f83348q = null;
        return z17;
    }

    @Override // nb1.k
    public void h(int i16) {
        this.f309615k = true;
        String str = (i16 == -90 || i16 == 90) ? "landscape" : "portrait";
        this.f83348q = nb1.m.c(str);
        nb1.g gVar = this.f83343l;
        nb1.m mVarA = gVar.getOrientationHandler().a();
        kotlin.jvm.internal.o.f(mVarA, "getCurrentOrientation(...)");
        this.f83345n = mVarA;
        gVar.setSoftOrientation(str);
        if (this.f83344m == null || !kotlin.jvm.internal.o.b(str, "landscape")) {
            return;
        }
        Activity activity = this.f83344m;
        kotlin.jvm.internal.o.d(activity);
        if (nb1.m.b(nb1.m.d(activity.getRequestedOrientation()))) {
            return;
        }
        Activity activity2 = this.f83344m;
        kotlin.jvm.internal.o.d(activity2);
        this.f83346o = activity2.getRequestedOrientation();
        Activity activity3 = this.f83344m;
        kotlin.jvm.internal.o.d(activity3);
        activity3.setRequestedOrientation(6);
    }

    @Override // nb1.b, nb1.k
    public void release() {
        super.release();
        this.f83344m = null;
    }
}
