package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

@tw4.a(19)
/* loaded from: classes10.dex */
public class WalletBalanceFetchResultUI extends WalletBaseUI {

    /* renamed from: e, reason: collision with root package name */
    public ImageView f167744e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f167745f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f167746g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f167747h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f167748i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f167749m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f167750n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f167751o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f167752p;

    /* renamed from: q, reason: collision with root package name */
    public LinearLayout f167753q;

    /* renamed from: r, reason: collision with root package name */
    public Orders f167754r;

    public static void L6(WalletBalanceFetchResultUI walletBalanceFetchResultUI) {
        if (!walletBalanceFetchResultUI.getInput().containsKey("key_realname_guide_helper")) {
            walletBalanceFetchResultUI.getProcess().o(walletBalanceFetchResultUI, 0, walletBalanceFetchResultUI.getInput());
            return;
        }
        RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) walletBalanceFetchResultUI.getInput().getParcelable("key_realname_guide_helper");
        if (realnameGuideHelper != null) {
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".balance.ui.WalletBalanceResultUI");
            bundle.putString("realname_verify_process_jump_plugin", "wallet");
            realnameGuideHelper.a(walletBalanceFetchResultUI, bundle, new e(walletBalanceFetchResultUI), null);
            walletBalanceFetchResultUI.getInput().remove("key_realname_guide_helper");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44284js;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f167744e = (ImageView) findViewById(R.id.axk);
        this.f167745f = (ImageView) findViewById(R.id.axl);
        this.f167746g = (ImageView) findViewById(R.id.axm);
        this.f167744e.setImageResource(R.drawable.f37688er);
        this.f167745f.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f167745f.setImageResource(R.raw.remittance_wait);
        this.f167746g.setImageResource(R.drawable.f37689es);
        this.f167747h = (TextView) findViewById(R.id.axv);
        this.f167748i = (TextView) findViewById(R.id.axw);
        this.f167749m = (TextView) findViewById(R.id.axx);
        this.f167747h.setText(R.string.kex);
        this.f167748i.setText(R.string.kev);
        this.f167748i.setTextColor(getResources().getColor(R.color.a0c));
        this.f167749m.setText(R.string.kes);
        this.f167750n = (TextView) findViewById(R.id.axh);
        this.f167751o = (TextView) findViewById(R.id.axi);
        this.f167752p = (TextView) findViewById(R.id.axj);
        this.f167750n.setVisibility(8);
        this.f167751o.setText(getString(R.string.kem, new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(this.f167754r.E))));
        this.f167751o.setVisibility(0);
        this.f167752p.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.axb);
        this.f167753q = linearLayout;
        linearLayout.setBackgroundResource(R.drawable.f37687eq);
        String string = getInput().getString("key_fetch_result_show_info");
        ArrayList arrayList = new ArrayList();
        if (!x8.K0(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    com.tencent.mm.plugin.wallet_core.model.a aVarA = com.tencent.mm.plugin.wallet_core.model.a.a(jSONArray.optJSONObject(i16));
                    if (aVarA != null) {
                        arrayList.add(aVarA);
                    }
                }
            } catch (JSONException e16) {
                m2.n("MicroMsg.WalletBalanceFetchResultUI", e16, "", new Object[0]);
            }
        }
        arrayList.size();
        if (arrayList.isEmpty()) {
            WalletBalanceFetchResultItemView walletBalanceFetchResultItemView = new WalletBalanceFetchResultItemView((Context) this, true);
            Orders orders = this.f167754r;
            walletBalanceFetchResultItemView.b(R.string.kfg, com.tencent.mm.wallet_core.ui.r1.n(orders.f169646h, orders.f169649m));
            this.f167753q.addView(walletBalanceFetchResultItemView);
            if (this.f167754r.f169650n > 0.0d) {
                WalletBalanceFetchResultItemView walletBalanceFetchResultItemView2 = new WalletBalanceFetchResultItemView((Context) this, true);
                Orders orders2 = this.f167754r;
                walletBalanceFetchResultItemView2.b(R.string.kfa, com.tencent.mm.wallet_core.ui.r1.n(orders2.f169650n, orders2.f169649m));
                this.f167753q.addView(walletBalanceFetchResultItemView2);
            }
            List list = this.f167754r.M;
            if (list != null && ((ArrayList) list).size() > 0) {
                Orders.Commodity commodity = (Orders.Commodity) ((ArrayList) this.f167754r.M).get(0);
                String str = commodity.f169685s;
                if (!x8.K0(commodity.f169690x)) {
                    str = str + " " + getString(R.string.kvh) + commodity.f169690x;
                }
                WalletBalanceFetchResultItemView walletBalanceFetchResultItemView3 = new WalletBalanceFetchResultItemView((Context) this, false);
                walletBalanceFetchResultItemView3.b(R.string.kek, str);
                this.f167753q.addView(walletBalanceFetchResultItemView3);
            }
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                com.tencent.mm.plugin.wallet_core.model.a aVar = (com.tencent.mm.plugin.wallet_core.model.a) it.next();
                if (aVar.f169788b != null) {
                    WalletBalanceFetchResultItemView walletBalanceFetchResultItemView4 = new WalletBalanceFetchResultItemView(this, aVar.f169787a != 3);
                    Orders.ShowInfo showInfo = aVar.f169788b;
                    walletBalanceFetchResultItemView4.c(showInfo.f169775d, showInfo.f169776e, showInfo.f169777f, showInfo.f169778g, aVar.f169787a == 3);
                    this.f167753q.addView(walletBalanceFetchResultItemView4);
                }
            }
        }
        ((Button) findViewById(R.id.axe)).setOnClickListener(new d(this));
        View viewFindViewById = findViewById(R.id.axz);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchResultUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchResultUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.axc);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchResultUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet/balance/ui/WalletBalanceFetchResultUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getSupportActionBar().w(new ColorDrawable(getResources().getColor(R.color.aaw)));
        View viewJ = getSupportActionBar().j();
        if (viewJ != null) {
            View viewFindViewById = viewJ.findViewById(R.id.d0v);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(getResources().getColor(R.color.f36052ta));
            }
            View viewFindViewById2 = viewJ.findViewById(android.R.id.text1);
            if (viewFindViewById2 != null && (viewFindViewById2 instanceof TextView)) {
                ((TextView) viewFindViewById2).setTextColor(getResources().getColor(R.color.a0c));
            }
        }
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(getResources().getColor(R.color.aaw));
        getContentView().setFitsSystemWindows(true);
        Orders orders = (Orders) getInput().getParcelable("key_orders");
        this.f167754r = orders;
        if (orders == null) {
            m2.s("MicroMsg.WalletBalanceFetchResultUI", "order is null!", null);
            finish();
        } else {
            initView();
            setMMTitle((String) getNetController().a(0));
            setBackBtn(new c(this));
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
