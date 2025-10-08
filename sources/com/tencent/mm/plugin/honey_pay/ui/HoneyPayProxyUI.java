package com.tencent.mm.plugin.honey_pay.ui;

import android.os.Bundle;
import ay2.l;
import ay2.m;
import bv4.n0;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import dy2.h;
import ey2.e1;
import ey2.f1;
import ey2.g1;
import ey2.h1;
import mq4.p;
import tw4.a;

@a(3)
/* loaded from: classes4.dex */
public class HoneyPayProxyUI extends HoneyPayBaseUI {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f133894i = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f133895g;

    /* renamed from: h, reason: collision with root package name */
    public String f133896h;

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI
    public void L6() {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        addSceneEndListener(2876);
        addSceneEndListener(2613);
        this.f133895g = getIntent().getBooleanExtra("key_is_payer", false);
        this.f133896h = getIntent().getStringExtra("key_card_no");
        Object[] objArr = {Boolean.valueOf(this.f133895g)};
        String str = this.f133794e;
        m2.j(str, "is payer: %s", objArr);
        if (h.g()) {
            finish();
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            if (!this.f133895g) {
                iTransmitKvDataCreate.putString("card_id", this.f133896h);
                ((p) n0.c(p.class)).startUseCase("honeyPayReceiverUseCase", iTransmitKvDataCreate, new h1(this));
                return;
            } else {
                iTransmitKvDataCreate.putString("card_no", this.f133896h);
                iTransmitKvDataCreate.putInt("request_source_type", 2);
                ((p) n0.c(p.class)).startUseCase("HoneyPayPayerDetailUseCase", iTransmitKvDataCreate, new g1(this));
                return;
            }
        }
        if (!this.f133895g) {
            m mVar = new m(this.f133896h);
            mVar.N(this);
            doSceneProgress(mVar, true);
        } else {
            m2.j(str, "do qry payer detail", null);
            l lVar = new l(this.f133896h);
            lVar.N(this);
            doSceneProgress(lVar, true);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(2876);
        removeSceneEndListener(2613);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onProgressFinish() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof l) {
            l lVar = (l) n1Var;
            lVar.R(new e1(this, lVar));
            return true;
        }
        if (!(n1Var instanceof m)) {
            return true;
        }
        m mVar = (m) n1Var;
        mVar.R(new f1(this, mVar));
        return true;
    }
}
