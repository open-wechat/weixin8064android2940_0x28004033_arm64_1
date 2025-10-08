package com.tencent.mm.plugin.ringtone.uic;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes9.dex */
public final class x1 extends UIComponent {

    /* renamed from: d */
    public jm3.d f149207d;

    /* renamed from: e */
    public boolean f149208e;

    /* renamed from: f */
    public final oh5.g f149209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149209f = oh5.h.a(new w1(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = findViewById(R.id.c8m);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        jm3.d dVar = new jm3.d(viewFindViewById);
        this.f149207d = dVar;
        androidx.lifecycle.j0 j0Var = dVar.f281264i;
        if (j0Var != null) {
            j0Var.observe(getActivity(), new o1(this));
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((k1) d05.z.f207384a.a(activity).a(k1.class)).f149107d.observe(getActivity(), new p1(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new q1(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        yl3.z zVar = (yl3.z) ((oh5.n) this.f149209f).getValue();
        zVar.getClass();
        zVar.d(1, this);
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
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new v1(this, null), 3, null);
        jm3.d dVar = this.f149207d;
        if (dVar != null) {
            dVar.b(false);
        }
    }
}
