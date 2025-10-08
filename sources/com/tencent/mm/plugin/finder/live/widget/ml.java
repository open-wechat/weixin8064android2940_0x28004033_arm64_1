package com.tencent.mm.plugin.finder.live.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tencent.mm.autogen.events.FinderLiveBgChangeEvent;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class ml implements mc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wl f112510a;

    public ml(wl wlVar) {
        this.f112510a = wlVar;
    }

    public void a(Drawable drawable) {
        jp1 jp1Var;
        kotlin.jvm.internal.o.g(drawable, "drawable");
        y00.n0 n0Var = (y00.n0) bv4.n0.c(y00.n0.class);
        wl wlVar = this.f112510a;
        tb2.e eVar = wlVar.f113544m;
        long j16 = (eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
        Context context = wlVar.f113532a.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        int iHashCode = activity != null ? activity.hashCode() : 0;
        f82.j0 j0Var = (f82.j0) n0Var;
        j0Var.getClass();
        if (j16 == j0Var.f227257d && j0Var.q9()) {
            FinderLiveBgChangeEvent finderLiveBgChangeEvent = new FinderLiveBgChangeEvent();
            dl.nb nbVar = finderLiveBgChangeEvent.f51629g;
            nbVar.f213657a = drawable;
            nbVar.f213658b = iHashCode;
            finderLiveBgChangeEvent.e();
        }
    }
}
