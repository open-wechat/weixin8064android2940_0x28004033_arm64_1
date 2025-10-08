package com.tencent.mm.plugin.luckymoney.ui;

import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import java.util.HashMap;
import wq4.em3;
import wq4.la5;

@tw4.a(7)
/* loaded from: classes10.dex */
public class LuckyMoneyBeforeDetailUI extends LuckyMoneyBaseUI {

    /* renamed from: v */
    public static final /* synthetic */ int f137287v = 0;

    /* renamed from: h */
    public Dialog f137288h;

    /* renamed from: i */
    public String f137289i;

    /* renamed from: m */
    public String f137290m;

    /* renamed from: n */
    public int f137291n;

    /* renamed from: o */
    public String f137292o;

    /* renamed from: p */
    public e23.b f137293p;

    /* renamed from: q */
    public int f137294q;

    /* renamed from: r */
    public int f137295r;

    /* renamed from: s */
    public String f137296s;

    /* renamed from: t */
    public String f137297t;

    /* renamed from: u */
    public int f137298u;

    public final void M6() {
        com.tencent.mm.plugin.luckymoney.model.z0 z0VarA;
        com.tencent.mm.plugin.luckymoney.model.d6 d6VarA;
        em3 em3Var;
        boolean booleanExtra = getIntent().getBooleanExtra("key_has_story", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "try fetch story info : %s", Boolean.valueOf(booleanExtra));
        if (!booleanExtra) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "no story, don't fetch data", null);
            N6(false);
            return;
        }
        String stringExtra = getIntent().getStringExtra("key_packet_id");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) && (z0VarA = i13.g.a(this.f137289i)) != null && (d6VarA = com.tencent.mm.plugin.luckymoney.model.d6.a(z0VarA.T)) != null && (em3Var = d6VarA.f136573b) != null) {
            stringExtra = em3Var.f398298f;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "no packet id", null);
            N6(false);
            return;
        }
        f23.a aVar = new f23.a();
        aVar.field_packet_id = stringExtra;
        boolean z16 = j13.m.ma().Ba().get(aVar, new String[0]);
        long j16 = aVar.field_update_time;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "has story info: %s, %s", Boolean.valueOf(z16), Long.valueOf(j16));
        if (System.currentTimeMillis() - j16 > 86400000) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyBeforeDetailUI", "need refetch story", null);
            z16 = false;
        }
        if (z16) {
            la5 la5VarY0 = f23.a.y0(aVar);
            la5VarY0.f403895i.addAll(j13.m.ma().Fa().x0(stringExtra));
            ((HashMap) i13.g.f266206b).put(stringExtra, la5VarY0);
            N6(false);
            return;
        }
        if (this.f137288h == null) {
            this.f137288h = tw4.e1.N(getContext(), null, 3, R.style.i6, getString(R.string.ggc), true, true, new m(this));
        }
        e23.b bVar = new e23.b();
        this.f137293p = bVar;
        bVar.f200528c = new e23.a(stringExtra, true, this.f137292o);
        this.f137293p.c(new n(this, stringExtra), true);
    }

    public final void N6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "go to detail ui", null);
        Dialog dialog = this.f137288h;
        if (dialog != null) {
            dialog.dismiss();
        }
        p pVar = new p(this);
        if (z16) {
            com.tencent.mm.sdk.platformtools.x3.i(pVar, 100L);
        } else {
            pVar.run();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.modelbase.n1 j5Var;
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var;
        super.onCreate(bundle);
        overridePendingTransition(0, R.anim.dq);
        com.tencent.mm.ui.oj.m0(this, getResources().getColor(R.color.a9e));
        setContentViewVisibility(8);
        this.f137289i = getIntent().getStringExtra("key_sendid");
        this.f137290m = getIntent().getStringExtra("key_receiveid");
        this.f137291n = getIntent().getIntExtra("scene_id", 0);
        getIntent().getStringExtra("key_username");
        this.f137292o = getIntent().getStringExtra("key_from_username");
        this.f137294q = getIntent().getIntExtra("key_hb_kind", 1);
        this.f137295r = getIntent().getIntExtra("key_from", 0);
        this.f137296s = getIntent().getStringExtra("key_live_id");
        this.f137297t = getIntent().getStringExtra("key_live_attach");
        this.f137298u = getIntent().getIntExtra("key_live_anchor_type", 0);
        String stringExtra = getIntent().getStringExtra("key_native_url");
        int intExtra = getIntent().getIntExtra("key_jump_from", 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "[onCreate] mFromScene: %s \uff0cmJumpFrom\uff1a%s ,mSendId:%s ", Integer.valueOf(this.f137295r), Integer.valueOf(intExtra), this.f137289i);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "[onCreate] mNativeUrl : %s", stringExtra);
        if (intExtra == 2) {
            if (i13.g.a(this.f137289i) != null) {
                M6();
                return;
            }
            try {
                byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_detail_info");
                if (byteArrayExtra != null && (z0Var = (com.tencent.mm.plugin.luckymoney.model.z0) new com.tencent.mm.plugin.luckymoney.model.z0().parseFrom(byteArrayExtra)) != null) {
                    i13.g.b(this.f137289i, z0Var);
                    M6();
                    return;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyBeforeDetailUI", "Parse LuckyMoneyDetail fail!" + e16.getLocalizedMessage(), null);
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137289i) && !com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            try {
                this.f137289i = Uri.parse(stringExtra).getQueryParameter("sendid");
            } catch (Exception unused) {
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137289i)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyBeforeDetailUI", "sendid null or nil, finish", null);
            finish();
            return;
        }
        String str = this.f137289i;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "get recordList", null);
        this.f137288h = tw4.e1.N(getContext(), null, 3, R.style.i6, getString(R.string.ggc), true, true, new q(this));
        int i16 = this.f137291n;
        if (i16 != 0) {
            j5Var = com.tencent.mm.plugin.luckymoney.model.z4.t(i16) ? new com.tencent.mm.plugin.luckymoney.model.j5(str, 11, 0, stringExtra, "v1.0", "") : this.f137295r == 3 ? new a23.d(str, 11, 0, stringExtra, "v1.0", "", this.f137296s, this.f137297t, this.f137298u) : new com.tencent.mm.plugin.luckymoney.model.i5(str, 11, 0, stringExtra, "v1.0", "", this.f137290m);
        } else {
            int i17 = this.f137294q;
            j5Var = i17 == 5 ? new com.tencent.mm.plugin.luckymoney.model.j5(str, 11, 0, stringExtra, "v1.0", "") : (this.f137295r == 3 || i17 == 7) ? new a23.d(str, 11, 0, stringExtra, "v1.0", "", this.f137296s, this.f137297t, this.f137298u) : new com.tencent.mm.plugin.luckymoney.model.i5(str, 11, 0, stringExtra, "v1.0", "", this.f137290m);
        }
        doSceneProgress(j5Var, false);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyBeforeDetailUI", "onSceneEnd() errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " netsceneType:" + n1Var.getType(), null);
        if (!(n1Var instanceof com.tencent.mm.plugin.luckymoney.model.i5)) {
            return false;
        }
        if (i16 != 0 || i17 != 0) {
            tw4.e1.S(this, str);
            finish();
            return true;
        }
        com.tencent.mm.plugin.luckymoney.model.i5 i5Var = (com.tencent.mm.plugin.luckymoney.model.i5) n1Var;
        i13.g.b(this.f137289i, i5Var.f136698h);
        getIntent().putExtra("key_process_content", i5Var.f136699i);
        getIntent().putExtra("key_detail_emoji_md5", i5Var.f136700m);
        getIntent().putExtra("key_detail_emoji_type", i5Var.f136701n);
        getIntent().putExtra("key_emoji_switch", i5Var.f136702o);
        com.tencent.mm.plugin.luckymoney.model.z0 z0Var = i5Var.f136698h;
        if (z0Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(z0Var.Q)) {
            this.f137292o = i5Var.f136698h.Q;
        }
        M6();
        return true;
    }
}
