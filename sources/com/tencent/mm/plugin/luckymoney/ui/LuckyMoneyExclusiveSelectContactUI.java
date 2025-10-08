package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateSearchIndexAtOnceEvent;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import wq4.hv;

/* loaded from: classes7.dex */
public class LuckyMoneyExclusiveSelectContactUI extends MMBaseSelectContactUI implements w95.f {
    public static final /* synthetic */ int K = 0;
    public String D;
    public String E;
    public int H;
    public final List F = new ArrayList();
    public List G = new ArrayList();
    public w95.b0 I = null;

    /* renamed from: J, reason: collision with root package name */
    public String[] f137424J = null;

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.z4 Q6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyExclusiveSelectContactUI", "user WalletSelectContactAdapter:%s", Boolean.TRUE);
        com.tencent.mm.wallet_core.ui.c2 c2Var = new com.tencent.mm.wallet_core.ui.c2();
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(this.G, ",");
        kotlin.jvm.internal.o.g(strC1, "<set-?>");
        c2Var.f200765b = strC1;
        String str = this.D;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        c2Var.f200766c = str;
        c2Var.f200764a = true;
        return new com.tencent.mm.wallet_core.ui.e2(this, this.F, true, false, c2Var);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public com.tencent.mm.ui.contact.n4 R6() {
        d90.j1 j1Var = (d90.j1) bv4.n0.c(d90.j1.class);
        String str = this.D;
        HashSet hashSet = new HashSet(this.F);
        ((c90.z0) j1Var).getClass();
        return new com.tencent.mm.ui.contact.d5(this, str, 11, false, hashSet);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        String stringExtra = getIntent().getStringExtra("key_title");
        return !com.tencent.mm.sdk.platformtools.x8.K0(stringExtra) ? stringExtra : getString(R.string.glt);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void Y6(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyExclusiveSelectContactUI", "handleItemClick: %s", Integer.valueOf(i16));
        com.tencent.mm.ui.contact.item.d item = S6().getItem(i16 - this.f193522e.getHeaderViewsCount());
        if (item == null || (str = item.f193927r) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyExclusiveSelectContactUI", "ClickUser=%s", str);
        String str2 = item.f193927r;
        boolean z16 = true;
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
        if (com.tencent.mm.storage.d3.d4(str2)) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(d3VarN.V0(), d3VarN.O0()))) {
                mx0.b0 b0Var = (mx0.b0) bv4.n0.c(mx0.b0.class);
                String str3 = this.D;
                ((ox0.i2) b0Var).getClass();
                com.tencent.mm.storage.d3 d3VarN2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
                if (d3VarN2.J4() && com.tencent.mm.storage.d3.d4(d3VarN2.h1())) {
                    com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
                    if (d3VarN2.u2() || str3 == null) {
                        str3 = "";
                    }
                    s1Var.g(new ox0.x(str2, str3, ""));
                }
            }
        }
        String str4 = item.f193927r;
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String str5 = this.D;
        ((o53.a) u0Var).getClass();
        String strD = nt0.x1.d(str4, str5);
        Iterator it = this.G.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            String str6 = (String) it.next();
            if (!str6.equals(str4)) {
                p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
                String str7 = this.D;
                ((o53.a) u0Var2).getClass();
                if (strD.equals(nt0.x1.d(str6, str7))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyExclusiveSelectContactUI", "find same display name: %s", strD);
                    break;
                }
            }
        }
        if (!z16) {
            n7(item.f193927r);
            return;
        }
        String stringExtra = getIntent().getStringExtra("key_same_name_tips");
        if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
            stringExtra = getString(R.string.gkq);
        }
        tw4.e1.G(getContext(), stringExtra, "", false, new e4(this, item), new f4(this));
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        String[] strArr = this.f137424J;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.f193523f.setAlphabet(strArr);
    }

    public final void n7(String str) {
        this.E = str;
        if (!com.tencent.mm.storage.d3.d4(str) || this.H != 31) {
            o7();
        } else {
            this.I.d(new com.tencent.mm.plugin.remittance.model.j(str, this.D), true);
        }
    }

    public final void o7() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.E)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyExclusiveSelectContactUI", "selectedUsername is null", null);
        }
        Intent intent = new Intent();
        intent.putExtra("Select_Contact", this.E);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        w95.b0 b0Var = new w95.b0(this, this);
        this.I = b0Var;
        b0Var.c(4465);
        this.D = getIntent().getStringExtra("chatroomName");
        this.H = getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        ((ArrayList) this.F).add(nt0.w1.s());
        List listD1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().d1(this.D);
        this.G = listD1;
        if (listD1 != null) {
            listD1.remove(nt0.w1.s());
        }
        super.onCreate(bundle);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.I.i(4465);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        UpdateSearchIndexAtOnceEvent updateSearchIndexAtOnceEvent = new UpdateSearchIndexAtOnceEvent();
        updateSearchIndexAtOnceEvent.f52264g.f212357a = 0L;
        updateSearchIndexAtOnceEvent.e();
    }

    @Override // w95.f
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        if ((n1Var instanceof com.tencent.mm.plugin.remittance.model.j) && i16 == 0 && i17 == 0) {
            hv hvVar = ((com.tencent.mm.plugin.remittance.model.j) n1Var).f147551r;
            if (hvVar.f401077d == 268492929) {
                String string = hvVar.f401078e;
                if (TextUtils.isEmpty(string)) {
                    string = getString(R.string.l0g);
                }
                tw4.e1.F(this, string, null, false, new g4(this));
                return;
            }
        }
        o7();
    }
}
