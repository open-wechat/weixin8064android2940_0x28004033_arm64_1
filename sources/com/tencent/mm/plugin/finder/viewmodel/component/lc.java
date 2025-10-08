package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes2.dex */
public final class lc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f127013d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderItem f127014e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc(xc xcVar, FinderItem finderItem) {
        super(0);
        this.f127013d = xcVar;
        this.f127014e = finderItem;
    }

    @Override // di5.a
    public Object invoke() {
        qo2.v vVar;
        xc xcVar = this.f127013d;
        if (xcVar.f128298r == null) {
            xcVar.f128298r = new qo2.v(xcVar.getContext(), ah0.v.t(this.f127014e.getFeedObject().getId()));
        }
        qo2.v vVar2 = xcVar.f128298r;
        if (((vVar2 == null || vVar2.isShowing()) ? false : true) && (vVar = xcVar.f128298r) != null) {
            Activity activity = vVar.f338423d;
            if (!activity.isDestroyed() && !activity.isFinishing()) {
                fk2.x1.h(fk2.x1.f230685a, vVar.f338423d, "eye_care_reminder", "view_exp", false, ph5.b1.d(new oh5.l("feed_id", vVar.f338424e)), 8, null);
                vVar.f338429m = qo2.r.f338415e;
                bv4.m mVarC = bv4.n0.c(ap.i.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
                vVar.f338428i.setText(activity.getString(R.string.nt6, Integer.valueOf(((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f118968bd).getValue()).p()).intValue())));
                vVar.show();
            }
        }
        return oh5.f0.f319900a;
    }
}
