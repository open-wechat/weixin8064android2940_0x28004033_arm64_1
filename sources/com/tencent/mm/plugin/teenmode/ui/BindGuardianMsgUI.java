package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import kotlin.Metadata;
import nt0.kc;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/teenmode/ui/BindGuardianMsgUI;", "Lcom/tencent/mm/ui/MMActivity;", "Ll44/g0;", "<init>", "()V", "plugin-teenmode_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class BindGuardianMsgUI extends MMActivity implements l44.g0 {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f162916r = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f162917e = oh5.h.a(new t0(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f162918f = oh5.h.a(new v0(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f162919g = oh5.h.a(new m0(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f162920h = oh5.h.a(new i0(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f162921i = oh5.h.a(new n0(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f162922m = oh5.h.a(new l0(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f162923n = oh5.h.a(new j0(this));

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f162924o = oh5.h.a(new k0(this));

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f162925p = oh5.h.a(new u0(this));

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f162926q = oh5.h.a(new s0(this));

    public final Button K6() {
        return (Button) ((oh5.n) this.f162920h).getValue();
    }

    public final String L6() {
        return (String) ((oh5.n) this.f162924o).getValue();
    }

    public final TextView M6() {
        return (TextView) ((oh5.n) this.f162919g).getValue();
    }

    public final Button N6() {
        return (Button) ((oh5.n) this.f162921i).getValue();
    }

    public final WeImageView O6() {
        return (WeImageView) ((oh5.n) this.f162917e).getValue();
    }

    public final TextView P6() {
        return (TextView) ((oh5.n) this.f162918f).getValue();
    }

    public final void Q6() {
        g0 g0Var;
        n44.j jVar = n44.j.f308728a;
        n44.d dVar = (n44.d) ((oh5.n) n44.j.f308731d).getValue();
        String str = (String) ((oh5.n) this.f162925p).getValue();
        kotlin.jvm.internal.o.d(str);
        dVar.getClass();
        l44.f0 f0Var = new l44.f0();
        f0Var.field_ticket = str;
        dVar.get(f0Var, "ticket");
        boolean zEquals = nt0.w1.s().equals(L6());
        oh5.g gVar = this.f162923n;
        oh5.g gVar2 = this.f162926q;
        if (zEquals) {
            if (f0Var.field_time > 0) {
                String str2 = (String) ((oh5.n) gVar).getValue();
                com.tencent.mm.storage.d3 d3VarHd = ((l44.a0) bv4.n0.c(l44.a0.class)).Hd();
                g0Var = wk5.i0.o(str2, d3VarHd != null ? d3VarHd.h1() : null, false, 2, null) ? g0.f163097e : g0.f163102m;
            } else {
                long jLongValue = ((Number) ((oh5.n) gVar2).getValue()).longValue();
                long j16 = Downloads.MAX_RETYR_AFTER;
                g0Var = ((jLongValue / j16) > (kc.c() / j16) ? 1 : ((jLongValue / j16) == (kc.c() / j16) ? 0 : -1)) == 0 ? g0.f163096d : g0.f163101i;
            }
        } else if (f0Var.field_time > 0) {
            g0Var = ((l44.a0) bv4.n0.c(l44.a0.class)).yd(L6()) ? g0.f163100h : g0.f163103n;
        } else {
            long jLongValue2 = ((Number) ((oh5.n) gVar2).getValue()).longValue();
            long j17 = Downloads.MAX_RETYR_AFTER;
            g0Var = ((jLongValue2 / j17) > (kc.c() / j17) ? 1 : ((jLongValue2 / j17) == (kc.c() / j17) ? 0 : -1)) == 0 ? getIntent().getBooleanExtra("intent_extra_adult_user", true) ? g0.f163098f : g0.f163099g : g0.f163101i;
        }
        switch (g0Var.ordinal()) {
            case 0:
                O6().s(R.raw.icons_filled_time, R.color.f35336g);
                P6().setText(R.string.jri);
                TextView textViewM6 = M6();
                if (getIntent().getIntExtra("intent_extra_msg_type", 0) == 102) {
                    textViewM6.setVisibility(0);
                    com.tencent.mm.storage.d3 d3VarHd2 = ((l44.a0) bv4.n0.c(l44.a0.class)).Hd();
                    com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) ((oh5.n) gVar).getValue(), true);
                    Object[] objArr = new Object[2];
                    String strL2 = d3VarN != null ? d3VarN.l2() : null;
                    if (strL2 == null) {
                        strL2 = "";
                    }
                    objArr[0] = strL2;
                    String strL22 = d3VarHd2 != null ? d3VarHd2.l2() : null;
                    objArr[1] = strL22 != null ? strL22 : "";
                    textViewM6.setText(getString(R.string.jrh, objArr));
                } else {
                    textViewM6.setVisibility(8);
                }
                K6().setVisibility(8);
                N6().setVisibility(0);
                break;
            case 1:
                O6().s(R.raw.icons_filled_done2, R.color.aaq);
                P6().setText(R.string.jr_);
                M6().setVisibility(8);
                K6().setVisibility(8);
                N6().setVisibility(0);
                break;
            case 2:
                O6().s(R.raw.icons_outlined_umbrella, R.color.aaq);
                P6().setText(R.string.jra);
                TextView textViewM62 = M6();
                textViewM62.setVisibility(0);
                textViewM62.setText(getString(R.string.jr5, nt0.b2.j(L6()).l2()));
                K6().setVisibility(0);
                N6().setVisibility(8);
                break;
            case 3:
                O6().s(R.raw.icons_filled_error, R.color.f35394ao);
                P6().setText(R.string.o_b);
                M6().setVisibility(8);
                K6().setVisibility(8);
                N6().setVisibility(0);
                break;
            case 4:
                O6().s(R.raw.icons_filled_done2, R.color.aaq);
                P6().setText(R.string.jr8);
                M6().setVisibility(8);
                K6().setVisibility(8);
                N6().setVisibility(0);
                break;
            case 5:
                O6().s(R.raw.icons_filled_error, R.color.f35394ao);
                P6().setText(R.string.jr7);
                TextView textViewM63 = M6();
                textViewM63.setVisibility(0);
                textViewM63.setText(R.string.jr7);
                K6().setVisibility(8);
                N6().setVisibility(0);
                break;
            case 6:
                O6().s(R.raw.icons_filled_error, R.color.f35394ao);
                P6().setText(R.string.jrg);
                M6().setVisibility(8);
                K6().setVisibility(8);
                N6().setVisibility(0);
                break;
            case 7:
                O6().s(R.raw.icons_filled_error, R.color.f35394ao);
                P6().setText(R.string.jrf);
                M6().setVisibility(8);
                K6().setVisibility(8);
                N6().setVisibility(0);
                break;
        }
        if (o44.x.f316525b) {
            N6().setVisibility(8);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (o44.x.f316525b) {
            return;
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cy_;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        initView();
        setBackBtnVisible(false);
        K6().setOnClickListener(new o0(this));
        N6().setOnClickListener(new p0(this));
        ((TextView) ((oh5.n) this.f162922m).getValue()).setOnClickListener(new q0(this));
        Q6();
        ((l44.a0) bv4.n0.c(l44.a0.class)).Cc(this);
    }

    @Override // l44.g0
    public void onDataChanged() {
        ah0.v.V(new r0(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((l44.a0) bv4.n0.c(l44.a0.class)).Bc(this);
        super.onDestroy();
    }
}
