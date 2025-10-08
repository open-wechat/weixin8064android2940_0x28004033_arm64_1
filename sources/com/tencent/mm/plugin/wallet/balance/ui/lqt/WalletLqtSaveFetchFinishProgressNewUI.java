package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceFetchResultItemView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.util.Arrays;
import kotlin.Metadata;
import wq4.ya5;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtSaveFetchFinishProgressNewUI;", "Lcom/tencent/mm/wallet_core/ui/WalletBaseUI;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class WalletLqtSaveFetchFinishProgressNewUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public TextView f168011e;

    /* renamed from: f, reason: collision with root package name */
    public View f168012f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f168013g;

    /* renamed from: h, reason: collision with root package name */
    public ya5 f168014h;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bto;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.iwf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f168011e = (TextView) viewFindViewById;
        ya5 ya5Var = this.f168014h;
        if (ya5Var == null) {
            kotlin.jvm.internal.o.o("redeemFundRes");
            throw null;
        }
        if (x8.K0(ya5Var.f415065r)) {
            TextView textView = this.f168011e;
            if (textView == null) {
                kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                throw null;
            }
            textView.setText(getString(R.string.b_8));
        } else {
            Object[] objArr = new Object[1];
            ya5 ya5Var2 = this.f168014h;
            if (ya5Var2 == null) {
                kotlin.jvm.internal.o.o("redeemFundRes");
                throw null;
            }
            objArr[0] = ya5Var2.f415065r;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchFinishProgressNewUI", "redeemFundRes.pre_arrival_time_headline: %s", objArr);
            TextView textView2 = this.f168011e;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                throw null;
            }
            ya5 ya5Var3 = this.f168014h;
            if (ya5Var3 == null) {
                kotlin.jvm.internal.o.o("redeemFundRes");
                throw null;
            }
            textView2.setText(ya5Var3.f415065r);
        }
        View viewFindViewById2 = findViewById(R.id.iwc);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f168013g = (LinearLayout) viewFindViewById2;
        WalletBalanceFetchResultItemView walletBalanceFetchResultItemView = new WalletBalanceFetchResultItemView((Context) this, true);
        if (this.f168014h == null) {
            kotlin.jvm.internal.o.o("redeemFundRes");
            throw null;
        }
        walletBalanceFetchResultItemView.b(R.string.kqq, com.tencent.mm.wallet_core.ui.r1.m(r4.f415061n / 100.0f));
        LinearLayout linearLayout = this.f168013g;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("contentLayout");
            throw null;
        }
        linearLayout.addView(walletBalanceFetchResultItemView);
        ya5 ya5Var4 = this.f168014h;
        if (ya5Var4 == null) {
            kotlin.jvm.internal.o.o("redeemFundRes");
            throw null;
        }
        if (!x8.K0(ya5Var4.f415062o)) {
            ya5 ya5Var5 = this.f168014h;
            if (ya5Var5 == null) {
                kotlin.jvm.internal.o.o("redeemFundRes");
                throw null;
            }
            String string = ya5Var5.f415062o;
            if (ya5Var5 == null) {
                kotlin.jvm.internal.o.o("redeemFundRes");
                throw null;
            }
            if (!x8.K0(ya5Var5.f415063p)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append(" (");
                ya5 ya5Var6 = this.f168014h;
                if (ya5Var6 == null) {
                    kotlin.jvm.internal.o.o("redeemFundRes");
                    throw null;
                }
                sb6.append(ya5Var6.f415063p);
                sb6.append(')');
                string = sb6.toString();
            }
            WalletBalanceFetchResultItemView walletBalanceFetchResultItemView2 = new WalletBalanceFetchResultItemView((Context) this, false);
            walletBalanceFetchResultItemView2.b(R.string.kpf, string);
            LinearLayout linearLayout2 = this.f168013g;
            if (linearLayout2 == null) {
                kotlin.jvm.internal.o.o("contentLayout");
                throw null;
            }
            linearLayout2.addView(walletBalanceFetchResultItemView2);
        }
        View viewFindViewById3 = findViewById(R.id.iwb);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f168012f = viewFindViewById3;
        viewFindViewById3.setOnClickListener(new e5(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(1024, 1024);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        supportActionBar.o();
        showHomeBtn(false);
        enableBackMenu(false);
        setBackBtnVisible(false);
        this.mController.H0(getResources().getColor(R.color.aaw));
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_redeem_res");
        ya5 ya5Var = new ya5();
        this.f168014h = ya5Var;
        try {
            ya5Var.parseFrom(byteArrayExtra);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletLqtSaveFetchFinishProgressNewUI", e16, "parse redeemFundRes error!", new Object[0]);
            finish();
        }
        Object[] objArr = new Object[1];
        ya5 ya5Var2 = this.f168014h;
        if (ya5Var2 == null) {
            kotlin.jvm.internal.o.o("redeemFundRes");
            throw null;
        }
        String str = String.format("status:%s, wording_for_status2:%s, pre_arrive_time_wording:%s, redeem_fee:%s, bank_name:%s, card_tail:%s, failure_wording:%s", Arrays.copyOf(new Object[]{Integer.valueOf(ya5Var2.f415058h), ya5Var2.f415059i, ya5Var2.f415060m, Integer.valueOf(ya5Var2.f415061n), ya5Var2.f415062o, ya5Var2.f415063p, ya5Var2.f415064q}, 7));
        kotlin.jvm.internal.o.f(str, "format(...)");
        objArr[0] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchFinishProgressNewUI", "onCreate, redeemRes: %s", objArr);
        initView();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(20287, 8);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
