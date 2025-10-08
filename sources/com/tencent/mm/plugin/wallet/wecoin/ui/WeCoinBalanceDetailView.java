package com.tencent.mm.plugin.wallet.wecoin.ui;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wallet.balance.ui.WalletBalanceFetchResultItemView;
import com.tencent.mm.plugin.wallet.wecoin.model.WecoinEncashKVData;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.r1;
import ef4.t;
import ef4.u;
import ie0.a;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import wq4.kg0;
import wq4.lg0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/wallet/wecoin/ui/WeCoinBalanceDetailView;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class WeCoinBalanceDetailView extends MMActivity {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f169123p = 0;

    /* renamed from: e, reason: collision with root package name */
    public TextView f169124e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f169125f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f169126g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f169127h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f169128i;

    /* renamed from: m, reason: collision with root package name */
    public Orders f169129m;

    /* renamed from: n, reason: collision with root package name */
    public WecoinEncashKVData f169130n;

    /* renamed from: o, reason: collision with root package name */
    public int f169131o;

    public final void K6(int i16) {
        String str;
        String str2;
        WecoinEncashKVData wecoinEncashKVData = this.f169130n;
        int i17 = wecoinEncashKVData != null ? wecoinEncashKVData.f169120d : 1;
        String str3 = "";
        if (wecoinEncashKVData == null || (str = wecoinEncashKVData.f169121e) == null) {
            str = "";
        }
        if (wecoinEncashKVData != null && (str2 = wecoinEncashKVData.f169122f) != null) {
            str3 = str2;
        }
        g0.INSTANCE.c(21655, Integer.valueOf(i17), str, Integer.valueOf(i16), str3);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dgs;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        Parcelable parcelableExtra = getIntent().getParcelableExtra("key_orders");
        o.d(parcelableExtra);
        this.f169129m = (Orders) parcelableExtra;
        this.f169130n = (WecoinEncashKVData) getIntent().getParcelableExtra("wecoin_fetch_result_kv_data");
        this.f169131o = getIntent().getIntExtra("WECOIN_FETCH_RESULT_BIZ_TYPE", 0);
        if (this.f169129m == null) {
            o.o("mOrders");
            throw null;
        }
        View viewFindViewById = findViewById(R.id.axv);
        o.f(viewFindViewById, "findViewById(...)");
        this.f169124e = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.axw);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f169125f = (TextView) viewFindViewById2;
        TextView textView = this.f169124e;
        if (textView == null) {
            o.o("mPaymentStateTitleTv");
            throw null;
        }
        textView.setText(R.string.kex);
        TextView textView2 = this.f169125f;
        if (textView2 == null) {
            o.o("mCftHandleStateTitleTv");
            throw null;
        }
        textView2.setText(R.string.l8w);
        View viewFindViewById3 = findViewById(R.id.axh);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f169126g = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.axi);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f169127h = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.axb);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f169128i = (LinearLayout) viewFindViewById5;
        setActionbarColor(getResources().getColor(R.color.aaw));
        hideActionbarLine();
        setMMTitle(R.string.l9h);
        setBackBtn(new t(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        K6(23);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        TextView textView = this.f169127h;
        if (textView == null) {
            o.o("mCftHandleStateDescTv");
            throw null;
        }
        textView.setVisibility(0);
        LinearLayout linearLayout = this.f169128i;
        if (linearLayout == null) {
            o.o("mContentLayout");
            throw null;
        }
        linearLayout.setBackgroundResource(R.drawable.f37687eq);
        lg0 lg0Var = new lg0();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("WECOIN_ENCASH_RESULT_PAGE_INFO");
        if (byteArrayExtra == null) {
            lg0Var = null;
        } else {
            try {
                lg0Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if ((lg0Var != null ? lg0Var.f404040f : null) == null || lg0Var.f404040f.size() <= 0) {
            WalletBalanceFetchResultItemView walletBalanceFetchResultItemView = new WalletBalanceFetchResultItemView((Context) this, true);
            StringBuilder sb6 = new StringBuilder("");
            Orders orders = this.f169129m;
            if (orders == null) {
                o.o("mOrders");
                throw null;
            }
            sb6.append(orders.f169646h);
            double dDoubleValue = r1.i(sb6.toString(), "100", 2, RoundingMode.HALF_UP).doubleValue();
            Orders orders2 = this.f169129m;
            if (orders2 == null) {
                o.o("mOrders");
                throw null;
            }
            String strN = r1.n(dDoubleValue, orders2.f169649m);
            walletBalanceFetchResultItemView.b(R.string.kfg, strN);
            LinearLayout linearLayout2 = this.f169128i;
            if (linearLayout2 == null) {
                o.o("mContentLayout");
                throw null;
            }
            linearLayout2.addView(walletBalanceFetchResultItemView);
            WalletBalanceFetchResultItemView walletBalanceFetchResultItemView2 = new WalletBalanceFetchResultItemView((Context) this, false);
            walletBalanceFetchResultItemView2.d(getString(R.string.l8u), getString(R.string.l8x), -1, getResources().getColor(R.color.a09), false);
            LinearLayout linearLayout3 = this.f169128i;
            if (linearLayout3 == null) {
                o.o("mContentLayout");
                throw null;
            }
            linearLayout3.addView(walletBalanceFetchResultItemView2);
            WalletBalanceFetchResultItemView walletBalanceFetchResultItemView3 = new WalletBalanceFetchResultItemView((Context) this, false);
            walletBalanceFetchResultItemView3.d(getString(R.string.l8y), getString(R.string.l8x), -1, getResources().getColor(R.color.a09), false);
            LinearLayout linearLayout4 = this.f169128i;
            if (linearLayout4 == null) {
                o.o("mContentLayout");
                throw null;
            }
            linearLayout4.addView(walletBalanceFetchResultItemView3);
            WalletBalanceFetchResultItemView walletBalanceFetchResultItemView4 = new WalletBalanceFetchResultItemView((Context) this, false);
            walletBalanceFetchResultItemView4.b(R.string.l8v, getString(R.string.ked));
            LinearLayout linearLayout5 = this.f169128i;
            if (linearLayout5 == null) {
                o.o("mContentLayout");
                throw null;
            }
            linearLayout5.addView(walletBalanceFetchResultItemView4);
            if (this.f169131o == 2) {
                walletBalanceFetchResultItemView4.setVisibility(8);
                walletBalanceFetchResultItemView3.setVisibility(8);
                TextView textView2 = this.f169124e;
                if (textView2 == null) {
                    o.o("mPaymentStateTitleTv");
                    throw null;
                }
                textView2.setText(getResources().getString(R.string.l9h) + strN);
                TextView textView3 = this.f169126g;
                if (textView3 == null) {
                    o.o("mPaymentStateDescTv");
                    throw null;
                }
                textView3.setText(new SimpleDateFormat(getResources().getString(R.string.lpp), Locale.ENGLISH).format(new Date(kc.c())));
                TextView textView4 = this.f169125f;
                if (textView4 == null) {
                    o.o("mCftHandleStateTitleTv");
                    throw null;
                }
                textView4.setText(getResources().getString(R.string.l8w));
                TextView textView5 = this.f169127h;
                if (textView5 == null) {
                    o.o("mCftHandleStateDescTv");
                    throw null;
                }
                textView5.setText(getResources().getString(R.string.lpq));
            } else {
                walletBalanceFetchResultItemView4.setVisibility(8);
                TextView textView6 = this.f169124e;
                if (textView6 == null) {
                    o.o("mPaymentStateTitleTv");
                    throw null;
                }
                textView6.setText(getResources().getString(R.string.l9h) + strN);
                TextView textView7 = this.f169126g;
                if (textView7 == null) {
                    o.o("mPaymentStateDescTv");
                    throw null;
                }
                textView7.setText(new SimpleDateFormat(getResources().getString(R.string.lpp), Locale.ENGLISH).format(new Date(kc.c())));
                TextView textView8 = this.f169125f;
                if (textView8 == null) {
                    o.o("mCftHandleStateTitleTv");
                    throw null;
                }
                textView8.setText(getResources().getString(R.string.lpr));
                TextView textView9 = this.f169127h;
                if (textView9 == null) {
                    o.o("mCftHandleStateDescTv");
                    throw null;
                }
                textView9.setText(getResources().getString(R.string.lpq));
            }
        } else {
            Iterator it = lg0Var.f404040f.iterator();
            while (it.hasNext()) {
                kg0 kg0Var = (kg0) it.next();
                WalletBalanceFetchResultItemView walletBalanceFetchResultItemView5 = new WalletBalanceFetchResultItemView((Context) this, true);
                walletBalanceFetchResultItemView5.c(kg0Var.f403093d, kg0Var.f403094e, "", "", false);
                LinearLayout linearLayout6 = this.f169128i;
                if (linearLayout6 == null) {
                    o.o("mContentLayout");
                    throw null;
                }
                linearLayout6.addView(walletBalanceFetchResultItemView5);
            }
        }
        ((Button) findViewById(R.id.axe)).setOnClickListener(new u(this));
        View viewFindViewById = findViewById(R.id.axz);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinBalanceDetailView", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinBalanceDetailView", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.axc);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinBalanceDetailView", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinBalanceDetailView", "updateData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
