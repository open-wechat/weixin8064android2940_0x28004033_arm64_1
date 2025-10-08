package com.tencent.mm.plugin.finder.assist;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.viewmodel.component.ki;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes2.dex */
public final class f0 implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASCommonFragment f96663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bo2.q f96664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ki f96665f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f96666g;

    public f0(VASCommonFragment vASCommonFragment, bo2.q qVar, ki kiVar, String str) {
        this.f96663d = vASCommonFragment;
        this.f96664e = qVar;
        this.f96665f = kiVar;
        this.f96666g = str;
    }

    @Override // w65.d
    public void a(float f16) throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.activity.poi.uic.m1 m1Var;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "onDrawerTranslation percent:" + f16, null);
        bo2.q qVar = this.f96664e;
        if (qVar != null) {
            qVar.u(false);
        }
        VASCommonFragment vASCommonFragment = this.f96663d;
        if (vASCommonFragment == null || (m1Var = (com.tencent.mm.plugin.finder.activity.poi.uic.m1) d05.z.f207384a.b(vASCommonFragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.m1.class)) == null) {
            return;
        }
        m1Var.A4();
    }

    @Override // w65.d
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "onDrawerDetach", null);
        d();
        c(false, false, 0);
        this.f96665f.F3(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "onDrawerOpen isOpen:" + z16 + " isBegin:" + z17, null);
        VASCommonFragment vASCommonFragment = this.f96663d;
        if (!z16) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).t4(vASCommonFragment);
            return;
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).d1(vASCommonFragment);
        bo2.q qVar = this.f96664e;
        if (qVar != null) {
            qVar.u(false);
        }
    }

    @Override // w65.d
    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "onDrawerPeek", null);
        bo2.q qVar = this.f96664e;
        if (qVar != null) {
            qVar.u(true);
        }
        VASCommonFragment vASCommonFragment = this.f96663d;
        if (vASCommonFragment != null) {
            com.tencent.mm.plugin.finder.activity.poi.uic.m1 m1Var = (com.tencent.mm.plugin.finder.activity.poi.uic.m1) d05.z.f207384a.b(vASCommonFragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.m1.class);
            if (m1Var != null) {
                m1Var.F = 0L;
                m1Var.C4();
                m1Var.B4();
            }
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            VASActivity vASActivity = vASCommonFragment.f197740p;
            String str = this.f96666g;
            if (str == null) {
                str = "";
            }
            ((kq1.a) vVar).hc("fold_half_page", vASActivity, ph5.b1.d(new oh5.l("poiid", str)), 27051);
        }
    }

    @Override // w65.d
    public void f() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "onDrawerExpand", null);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        VASCommonFragment vASCommonFragment = this.f96663d;
        VASActivity vASActivity = vASCommonFragment != null ? vASCommonFragment.f197740p : null;
        String str = this.f96666g;
        if (str == null) {
            str = "";
        }
        ((kq1.a) vVar).hc("expand_half_page", vASActivity, ph5.b1.d(new oh5.l("poiid", str)), 27051);
    }
}
