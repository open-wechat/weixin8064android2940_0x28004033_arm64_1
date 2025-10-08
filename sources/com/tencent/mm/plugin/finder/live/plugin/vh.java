package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import wq4.a02;
import wq4.al2;
import wq4.ix3;
import wq4.jx3;

/* loaded from: classes3.dex */
public final class vh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b32.s1 f108704d;

    /* renamed from: e */
    public final /* synthetic */ wh f108705e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh(b32.s1 s1Var, wh whVar) {
        super(0);
        this.f108704d = s1Var;
        this.f108705e = whVar;
    }

    @Override // di5.a
    public Object invoke() {
        ix3 ix3Var;
        wh whVar = this.f108705e;
        b32.s1 s1Var = this.f108704d;
        if (s1Var != null) {
            boolean zF = j42.r.f(s1Var);
            boolean zA = j42.r.a(s1Var);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFollowGuidePlugin", "liveFollowGuideQuitBtnTv click, nickName:" + s1Var.G0() + ", isPrivate:" + zF + " , isBlock" + zA, null);
            bv4.m mVarC = bv4.n0.c(dz0.pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.pa paVar = (dz0.pa) mVarC;
            Context context = whVar.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3();
            String strO0 = s1Var.O0();
            long j16 = ((zd2.x0) whVar.P0(zd2.x0.class)).f444313m;
            qb2.dd ddVarV0 = whVar.V0();
            a02 a02VarH = ddVarV0 != null ? ((qb2.e4) ddVarV0).H(((zd2.x0) whVar.P0(zd2.x0.class)).f444317q.getLong(0)) : null;
            com.tencent.mm.protobuf.g gVarH = ah0.b0.h(((zd2.x0) whVar.P0(zd2.x0.class)).f444314n);
            jx3 jx3Var = ((zd2.x0) whVar.P0(zd2.x0.class)).f444310g;
            dz0.pa.O8(paVar, al2VarJ3, strO0, 1, j16, zF, null, a02VarH, 3, null, gVarH, (jx3Var == null || (ix3Var = (ix3) jx3Var.getCustom(2)) == null) ? null : ix3Var.getByteString(0), 288, null);
            ViewGroup viewGroup = whVar.f3734d;
            tw4.u7.h(viewGroup.getContext(), viewGroup.getContext().getString(R.string.fw4));
            if (zA) {
                String strO02 = s1Var.O0();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFollowGuidePlugin", "[doBlockOpLog] ", null);
                whVar.f108872q = new mh();
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                pp2.g8.a(b32.r.f11603a, strO02, false, null, null, whVar.f108872q, 12, null);
            }
        }
        whVar.K0(8);
        whVar.f108871p.statusChange(aj0.b.f3797p4, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa.j5((pp2.qa) mVarC2, yc2.q1.f434291h, null, null, null, null, null, false, 126, null);
        return oh5.f0.f319900a;
    }
}
