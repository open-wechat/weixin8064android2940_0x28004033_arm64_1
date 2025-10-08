package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes9.dex */
public final class o1 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f149120d;

    public o1(x1 x1Var) {
        this.f149120d = x1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        cm3.i iVar;
        int iA;
        jm3.e eVar = (jm3.e) obj;
        int i16 = eVar == null ? -1 : n1.f149117a[eVar.ordinal()];
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 != 3) {
                    return;
                }
                AppCompatActivity activity = this.f149120d.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                d05.z zVar = d05.z.f207384a;
                k1 k1Var = (k1) zVar.a(activity).a(k1.class);
                r3 r3VarG = r3.g(k1Var.getContext(), k1Var.getContext().getResources().getString(R.string.f48777ik1), false, 3, null);
                r3VarG.show();
                kotlinx.coroutines.l.d(k1Var.getLifecycleScope(), null, null, new j1(k1Var, r3VarG, null), 3, null);
                AppCompatActivity activity2 = this.f149120d.getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                ((c3) zVar.a(activity2).a(c3.class)).getClass();
                dm3.a.c(6L, "", 3, null, false, false, 56, null);
                return;
            }
            AppCompatActivity activity3 = this.f149120d.getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            d05.z zVar2 = d05.z.f207384a;
            int i17 = ((v) zVar2.a(activity3).a(v.class)).f149166e;
            tl3.s sVar = tl3.u.f365573f;
            AppCompatActivity activity4 = this.f149120d.getActivity();
            String strS = nt0.w1.s();
            kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
            tl3.s.a(sVar, activity4, 1, strS, i17, false, null, 48, null);
            AppCompatActivity activity5 = this.f149120d.getActivity();
            kotlin.jvm.internal.o.g(activity5, "activity");
            cm3.i iVar2 = (cm3.i) ((k1) zVar2.a(activity5).a(k1.class)).f149107d.getValue();
            if (iVar2 != null) {
                x1 x1Var = this.f149120d;
                boolean z16 = (iVar2.f25293r == null || iVar2.i().f298767b == null || !ua4.c.b(iVar2.i())) ? false : true;
                AppCompatActivity activity6 = x1Var.getActivity();
                kotlin.jvm.internal.o.g(activity6, "activity");
                ((c3) zVar2.a(activity6).a(c3.class)).E3(iVar2, null, z16);
                return;
            }
            return;
        }
        AppCompatActivity activity7 = this.f149120d.getActivity();
        kotlin.jvm.internal.o.g(activity7, "activity");
        d05.z zVar3 = d05.z.f207384a;
        cm3.i iVar3 = (cm3.i) ((k1) zVar3.a(activity7).a(k1.class)).f149107d.getValue();
        if (iVar3 != null) {
            x1 x1Var2 = this.f149120d;
            if (iVar3.f25276a == null) {
                cm3.i iVarF = tl3.i0.f();
                iVar3.f25276a = iVarF.f25276a;
                iVar = iVarF;
            } else {
                iVar = iVar3;
            }
            r64.a aVar = iVar.f25276a;
            if (aVar != null) {
                aVar.f342876l = false;
            }
            if (x1Var2.f149208e) {
                if (im3.a.f271064b) {
                    iv0.m.g();
                    ((da3.j1) ((jv0.i) bv4.n0.c(jv0.i.class))).getClass();
                    iv0.r rVarB = iv0.m.b();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicFloatBallService", "resumeMusicFloatBall %s", rVarB);
                    if ((rVarB == null || rVarB.N) ? false : true) {
                        rVarB.N = true;
                        iv0.m.k(rVarB);
                    }
                    da3.q0.d(rVarB);
                }
                im3.a.f271064b = false;
                iA = 1;
            } else {
                iA = im3.a.f271063a.a();
                if (iA == 0) {
                    return;
                }
            }
            x1Var2.f149208e = !x1Var2.f149208e;
            ((rd5.t0) rd5.t0.f344539d).B(new l1(x1Var2));
            if (x1Var2.f149208e) {
                boolean z17 = (iVar.f25293r == null || iVar.i().f298767b == null || !ua4.c.b(iVar.i())) ? false : true;
                AppCompatActivity activity8 = x1Var2.getActivity();
                kotlin.jvm.internal.o.g(activity8, "activity");
                ((c3) zVar3.a(activity8).a(c3.class)).D3(iVar, null, z17);
            }
            if (iA == 2) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                m1 m1Var = new m1(x1Var2);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(m1Var, 200L, false);
                return;
            }
            AppCompatActivity activity9 = x1Var2.getActivity();
            kotlin.jvm.internal.o.g(activity9, "activity");
            androidx.lifecycle.c1 c1VarA = zVar3.a(activity9).a(z1.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            z1 z1Var = (z1) c1VarA;
            long jHashCode = nt0.w1.s().hashCode();
            boolean z18 = x1Var2.f149208e;
            boolean z19 = !iVar.j();
            r64.a aVar2 = iVar.f25276a;
            z1Var.C3(iVar, jHashCode, z18, z19, aVar2 != null ? aVar2.f342876l : false);
        }
    }
}
