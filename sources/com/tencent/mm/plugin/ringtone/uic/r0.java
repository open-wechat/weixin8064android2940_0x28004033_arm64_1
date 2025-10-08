package com.tencent.mm.plugin.ringtone.uic;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class r0 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f149136d;

    public r0(v0 v0Var) {
        this.f149136d = v0Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        int iA;
        String str;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        WxRecyclerAdapter wxRecyclerAdapter = (WxRecyclerAdapter) adapter;
        if (i16 < 0 || i16 >= wxRecyclerAdapter.getItemCount() - wxRecyclerAdapter.W()) {
            com.tencent.mm.sdk.platformtools.m2.e(d05.o.TAG, "invalid position:" + i16, null);
            return;
        }
        vl3.a aVar = (vl3.a) wxRecyclerAdapter.getData().get(i16);
        aVar.getClass();
        boolean z16 = aVar.f384298e;
        if (z16) {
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
        for (vl3.a aVar2 : wxRecyclerAdapter.getData()) {
            if (aVar2.getItemId() != aVar.getItemId()) {
                aVar2.f384298e = false;
                wxRecyclerAdapter.a0(aVar2.getItemId(), Boolean.FALSE);
            }
        }
        boolean z17 = !z16;
        aVar.f384298e = z17;
        cm3.i iVarA = xl3.b.a(aVar.getItemId());
        if (iVarA == null || (str = aVar.f384297d.f438757d) == null) {
            return;
        }
        if (aVar.f384298e) {
            boolean z18 = (iVarA.f25293r == null || iVarA.i().f298767b == null || !ua4.c.b(iVarA.i())) ? false : true;
            AppCompatActivity activity = this.f149136d.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((c3) d05.z.f207384a.a(activity).a(c3.class)).D3(iVarA, str, z18);
        }
        if (iA != 2) {
            v0 v0Var = this.f149136d;
            long itemId = aVar.getItemId();
            boolean z19 = aVar.f384298e;
            v0Var.getClass();
            if (iVarA.j()) {
                Activity context = v0Var.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(v.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                ((v) c1VarA).E3(iVarA, 39, 23, (56 & 8) != 0 ? 0L : 0L, (56 & 16) != 0 ? "" : null, (56 & 32) != 0 ? 0 : 0);
                Activity context2 = v0Var.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((c3) zVar.a((AppCompatActivity) context2).a(c3.class)).B3(iVarA, str);
            } else {
                AppCompatActivity activity2 = v0Var.getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                ((z1) d05.z.f207384a.a(activity2).a(z1.class)).C3(iVarA, itemId, z19, true, true);
            }
        } else {
            rd5.u0 u0Var = rd5.t0.f344539d;
            q0 q0Var = new q0(this.f149136d);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(q0Var, 200L, false);
        }
        wxRecyclerAdapter.a0(aVar.getItemId(), Boolean.valueOf(z17));
    }
}
