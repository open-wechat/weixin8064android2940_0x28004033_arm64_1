package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class LuckyMoneyIndexUI extends LuckyMoneyBaseUI {

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f137447h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f137448i;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f137449m;

    /* renamed from: n, reason: collision with root package name */
    public int f137450n;

    public static void M6(LuckyMoneyIndexUI luckyMoneyIndexUI, int i16) {
        luckyMoneyIndexUI.getClass();
        Intent intent = new Intent();
        ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).ya();
        intent.setClass(luckyMoneyIndexUI.getContext(), LuckyMoneyNewPrepareUI.class);
        intent.putExtra("key_way", 3);
        intent.putExtra("key_type", i16);
        intent.putExtra("pay_channel", luckyMoneyIndexUI.f137450n);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(luckyMoneyIndexUI, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyIndexUI", "goPrepareLuckmoney", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        luckyMoneyIndexUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(luckyMoneyIndexUI, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyIndexUI", "goPrepareLuckmoney", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void N6() {
        String stringExtra = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        com.tencent.mm.plugin.luckymoney.model.x0 x0VarA = nt0.b2.Q(stringExtra) ? j13.m.ma().ga().a() : j13.m.ma().aa().a();
        if (x0VarA == null) {
            return;
        }
        ImageView imageView = (ImageView) findViewById(R.id.j2d);
        if ((x0VarA.f136963n & 1) != 1) {
            imageView.setImageResource(R.drawable.c_q);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyIndexUI", "initView: topBg use money bg", null);
            imageView.setImageResource(R.drawable.c_p);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bum;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.f48278go2);
        setBackBtn(new u5(this));
        this.f137447h = (LinearLayout) findViewById(R.id.j2c);
        this.f137448i = (LinearLayout) findViewById(R.id.j2a);
        this.f137449m = (LinearLayout) findViewById(R.id.j28);
        ((Button) findViewById(R.id.j2b)).setOnClickListener(new v5(this));
        ((Button) findViewById(R.id.j2_)).setOnClickListener(new w5(this));
        addTextOptionMenu(0, getString(R.string.glo), new y5(this), null, com.tencent.mm.ui.xa.TRANSPARENT_GOLD_TEXT);
        N6();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa().c(this, null);
        initView();
        String stringExtra = getIntent().getStringExtra("key_username");
        String stringExtra2 = getIntent().getStringExtra("key_username");
        HashMap map = com.tencent.mm.plugin.luckymoney.model.z4.f137047a;
        if (nt0.b2.Q(stringExtra2)) {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.l5("v1.0", ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 0)).intValue(), stringExtra), false);
        } else {
            doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.k5(com.tencent.mm.storage.d3.E4(stringExtra) ? 0 : 25, "v1.0", ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 0)).intValue(), stringExtra), false);
        }
        this.f137450n = getIntent().getIntExtra("pay_channel", -1);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 3, 0, 0, 0, 1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        tg4.g gVarAa = ((sg4.i) ((tg4.k) bv4.n0.c(tg4.k.class))).aa();
        gVarAa.h(this, gVarAa.j(), null);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.k5)) {
            return false;
        }
        if (i16 != 0 || i17 != 0) {
            return true;
        }
        com.tencent.mm.plugin.luckymoney.model.k5 k5Var = (com.tencent.mm.plugin.luckymoney.model.k5) n1Var;
        tj tjVar = new tj();
        tjVar.f138843a = getResources().getColor(R.color.f36188xe);
        tjVar.f138846d = 101;
        wj.b(this, this.f137447h, k5Var.f136752u, tjVar, "Text");
        tj tjVar2 = new tj();
        tjVar2.f138843a = getResources().getColor(R.color.f36188xe);
        tjVar2.f138846d = 100;
        wj.b(this, this.f137448i, k5Var.f136754w, tjVar2, "Text");
        tj tjVar3 = new tj();
        tjVar3.f138846d = 102;
        wj.b(this, this.f137449m, k5Var.f136751t, tjVar3, "Pic");
        N6();
        return true;
    }
}
