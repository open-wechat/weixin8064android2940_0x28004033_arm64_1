package com.tencent.mm.plugin.ringtone.uic;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class v0 extends UIComponent {

    /* renamed from: d */
    public final oh5.g f149179d;

    /* renamed from: e */
    public LinearLayoutManager f149180e;

    /* renamed from: f */
    public final oh5.g f149181f;

    /* renamed from: g */
    public final oh5.g f149182g;

    /* renamed from: h */
    public final oh5.g f149183h;

    /* renamed from: i */
    public final oh5.g f149184i;

    /* renamed from: m */
    public WxRecyclerAdapter f149185m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149179d = oh5.h.a(new f0(this));
        this.f149181f = oh5.h.a(new e0(this));
        this.f149182g = oh5.h.a(new i0(this));
        this.f149183h = oh5.h.a(new g0(this));
        this.f149184i = oh5.h.a(new h0(this));
    }

    public final WxRecyclerView B3() {
        return (WxRecyclerView) ((oh5.n) this.f149179d).getValue();
    }

    public final void C3(ArrayList arrayList) {
        this.f149185m = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.ringtone.uic.RingtoneExclusiveMainUIC$reInitAdapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "getItemConvert, type:" + type, null);
                vl3.e eVar = new vl3.e();
                eVar.f384314e = new o0(this.this$0);
                return eVar;
            }
        }, arrayList, true);
        B3().f(new p0(this));
        WxRecyclerAdapter wxRecyclerAdapter = this.f149185m;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.f20416o = new r0(this);
        }
        B3().setAdapter(this.f149185m);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 8 && i17 == -1 && intent != null) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            if (stringExtra == null || stringExtra.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s(d05.o.TAG, "empty or null contact: " + stringExtra, null);
            } else {
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                tl3.s.a(tl3.u.f365573f, getContext(), 2, stringExtra, ((v) d05.z.f207384a.a(activity).a(v.class)).f149166e, false, null, 48, null);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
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
    public void onResume() {
        kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new l0(this, null), 3, null);
        this.f149180e = new LinearLayoutManager(getActivity());
        B3().setLayoutManager(this.f149180e);
        WxRecyclerView wxRecyclerViewB3 = B3();
        m0 m0Var = new m0();
        m0Var.e(2, 10);
        wxRecyclerViewB3.setRecycledViewPool(m0Var);
        B3().setNestedScrollingEnabled(false);
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new d0(this, null), 3, null);
        C3(new ArrayList());
    }
}
