package com.tencent.mm.plugin.luckymoney.hk.ui;

import android.app.Dialog;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.luckymoney.model.z0;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import i13.g;
import tw4.a;
import tw4.e1;
import z13.b;
import z13.c;
import z13.d;

@a(7)
/* loaded from: classes10.dex */
public class LuckyMoneyHKBeforeDetailUI extends LuckyMoneyBaseUI {

    /* renamed from: n */
    public static final String f136469n = a3.f181960a.getResources().getString(R.string.l0g);

    /* renamed from: h */
    public Dialog f136470h;

    /* renamed from: i */
    public String f136471i;

    /* renamed from: m */
    public y13.a f136472m;

    public final void M6(boolean z16) {
        m2.j("MicroMsg.LuckyMoneyHKBeforeDetailUI", "go to detail ui", null);
        Dialog dialog = this.f136470h;
        if (dialog != null) {
            dialog.dismiss();
        }
        b bVar = new b(this);
        if (z16) {
            x3.i(bVar, 100L);
        } else {
            bVar.run();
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
        z0 z0Var;
        super.onCreate(bundle);
        overridePendingTransition(0, R.anim.dq);
        oj.m0(this, getResources().getColor(R.color.a9e));
        setContentViewVisibility(8);
        this.f136471i = getIntent().getStringExtra("key_sendid");
        String stringExtra = getIntent().getStringExtra("key_native_url");
        int intExtra = getIntent().getIntExtra("key_jump_from", 2);
        StringBuilder sb6 = new StringBuilder("sendid=");
        String str = this.f136471i;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(", nativeurl=");
        sb6.append(stringExtra != null ? stringExtra : "");
        sb6.append(", jumpFrom=");
        sb6.append(intExtra);
        m2.j("MicroMsg.LuckyMoneyHKBeforeDetailUI", sb6.toString(), null);
        if (intExtra == 2) {
            if (g.a(this.f136471i) != null) {
                M6(false);
                return;
            }
            try {
                byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_detail_info");
                if (byteArrayExtra != null && (z0Var = (z0) new z0().parseFrom(byteArrayExtra)) != null) {
                    g.b(this.f136471i, z0Var);
                    M6(false);
                    return;
                }
            } catch (Exception e16) {
                m2.s("MicroMsg.LuckyMoneyHKBeforeDetailUI", "Parse LuckyMoneyDetail fail!" + e16.getLocalizedMessage(), null);
            }
        }
        if (x8.K0(this.f136471i) && !x8.K0(stringExtra)) {
            try {
                this.f136471i = Uri.parse(stringExtra).getQueryParameter("sendid");
            } catch (Exception unused) {
            }
        }
        if (x8.K0(this.f136471i)) {
            m2.s("MicroMsg.LuckyMoneyHKBeforeDetailUI", "sendid null or nil, finish", null);
            finish();
            return;
        }
        String str2 = this.f136471i;
        this.f136470h = e1.N(getContext(), null, 3, R.style.i6, getString(R.string.ggc), true, true, new c(this));
        m2.j("MicroMsg.LuckyMoneyHKBeforeDetailUI", "do query detail", null);
        y13.a aVar = new y13.a(stringExtra, str2, 11, 0, 1, getIntent().getIntExtra("key_hk_scene", 0));
        this.f136472m = aVar;
        aVar.j().s(new d(this, str2)).m(this);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}
