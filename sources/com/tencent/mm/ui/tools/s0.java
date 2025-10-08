package com.tencent.mm.ui.tools;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BrandEcsDeleteUserNotifyEvent;
import com.tencent.mm.autogen.events.ExDeviceUnBindHardDeviceEvent;
import java.lang.ref.WeakReference;
import wq4.lq4;

/* loaded from: classes7.dex */
public class s0 implements op4.e {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.d3 f197396d;

    /* renamed from: e */
    public final /* synthetic */ vj.o f197397e;

    /* renamed from: f */
    public final /* synthetic */ WeakReference f197398f;

    /* renamed from: g */
    public final /* synthetic */ boolean f197399g;

    public s0(com.tencent.mm.storage.d3 d3Var, vj.o oVar, WeakReference weakReference, boolean z16) {
        this.f197396d = d3Var;
        this.f197397e = oVar;
        this.f197398f = weakReference;
        this.f197399g = z16;
    }

    @Override // op4.e
    public void A0(String str, int i16, lq4 lq4Var) {
        com.tencent.wechat.mm.biz.c0 c0VarC;
        com.tencent.mm.storage.d3 d3Var = this.f197396d;
        if (!str.equals(d3Var.h1())) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizContactDeleteUtil", "not current contact %s,%s", d3Var.h1(), str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizContactDeleteUtil", "dealDelContactEvent callBack %s, ret=%d", str, Integer.valueOf(i16));
        ((ti1.n) ((op4.g) rg0.j1.s(op4.g.class))).c(this);
        WeakReference weakReference = u0.f197431b;
        if (weakReference != null && weakReference.get() != null) {
            ((com.tencent.mm.ui.widget.dialog.r3) u0.f197431b.get()).dismiss();
        }
        WeakReference weakReference2 = this.f197398f;
        if (i16 != 0) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(lq4Var.f404323d)) {
                tw4.e1.r((Context) weakReference2.get(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.t1), "");
                return;
            } else {
                tw4.e1.r((Context) weakReference2.get(), lq4Var.f404323d, lq4Var.f404324e);
                return;
            }
        }
        Activity activity = (Activity) weakReference2.get();
        vj.o oVar = this.f197397e;
        if (oVar == null) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(oVar == null);
            objArr[1] = false;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizContactDeleteUtil", "error args, %b, %b", objArr);
            return;
        }
        String strH1 = d3Var.h1();
        if (nt0.b2.K(strH1)) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().k(strH1);
            ((com.tencent.mm.storage.f2) nt0.n8.b().m()).x0(strH1);
        } else {
            t0 t0Var = new t0(oVar, strH1);
            bu0.x2.da().getClass();
            bu0.d.f17805a = strH1;
            bu0.d.f17806b = System.currentTimeMillis();
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().o0(strH1, d3Var);
            if (oVar.P0()) {
                bu0.z.a(oVar.field_username);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().k(strH1);
            } else {
                nt0.g9.h(strH1, t0Var);
                ((o90.e) ((p90.j) bv4.n0.c(p90.j.class))).getClass();
                com.tencent.mm.modelsimple.h1.L(strH1, 15);
                ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(strH1);
            }
            if (activity != null && this.f197399g) {
                activity.setResult(-1, activity.getIntent().putExtra("_delete_ok_", true));
            }
        }
        if (com.tencent.mm.app.plugin.exdevice.b.a(oVar)) {
            ExDeviceUnBindHardDeviceEvent exDeviceUnBindHardDeviceEvent = new ExDeviceUnBindHardDeviceEvent();
            exDeviceUnBindHardDeviceEvent.f51533g.f214338a = strH1;
            exDeviceUnBindHardDeviceEvent.e();
        }
        bu0.x2.Na().x0(strH1);
        bu0.x2.Ra().O0(strH1);
        bu0.x2.Sa().O0(strH1);
        if (((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).sa() && (c0VarC = cv.a3.f206169a.c()) != null) {
            c0VarC.c(strH1 == null ? "" : strH1, av.d1.f9402a);
        }
        if (d3Var.p2()) {
            ((gu.t0) ((iu.i) bv4.n0.c(iu.i.class))).getClass();
            if (gu.r.f256012a.f()) {
                com.tencent.wechat.aff.brand_service.u uVarB = cv.n2.f206282a.b();
                if (uVarB != null) {
                    uVarB.d(strH1 != null ? strH1 : "", gu.s0.f256047a);
                }
                if (strH1 != null) {
                    BrandEcsDeleteUserNotifyEvent brandEcsDeleteUserNotifyEvent = new BrandEcsDeleteUserNotifyEvent();
                    brandEcsDeleteUserNotifyEvent.f51359g.f212535a = strH1;
                    brandEcsDeleteUserNotifyEvent.e();
                }
            }
        }
        if (rg0.j1.s(vj.w6.class) == null || rg0.j1.s(sj1.u.class) == null || !((vj.w6) rg0.j1.s(vj.w6.class)).isTeenMode()) {
            return;
        }
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.f89033i.getClass();
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.p1.f89028d.a();
    }
}
