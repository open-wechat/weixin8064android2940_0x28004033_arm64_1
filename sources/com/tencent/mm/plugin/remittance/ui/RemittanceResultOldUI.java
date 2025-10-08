package com.tencent.mm.plugin.remittance.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.model.Orders;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@tw4.a(19)
/* loaded from: classes10.dex */
public class RemittanceResultOldUI extends RemittanceResultUI {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f148274m = 0;

    /* renamed from: f, reason: collision with root package name */
    public Orders f148275f;

    /* renamed from: g, reason: collision with root package name */
    public int f148276g;

    /* renamed from: h, reason: collision with root package name */
    public String f148277h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f148278i;

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceResultUI
    public boolean L6() {
        return false;
    }

    public final void N6() {
        if (!getInput().containsKey("key_realname_guide_helper")) {
            getProcess().f(this, getInput());
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new b8(this), 100L);
            return;
        }
        RealnameGuideHelper realnameGuideHelper = (RealnameGuideHelper) getInput().getParcelable("key_realname_guide_helper");
        if (realnameGuideHelper != null) {
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".ui.RemittanceResultUI");
            bundle.putString("realname_verify_process_jump_plugin", "remittance");
            realnameGuideHelper.a(this, bundle, new a8(this), null);
            getInput().remove("key_realname_guide_helper");
        }
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceResultUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ceg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        String string;
        boolean z16;
        List list;
        setMMTitle(getString(R.string.i17));
        setBackBtn(null);
        showHomeBtn(false);
        enableBackMenu(false);
        TextView textView = (TextView) findViewById(R.id.f42911lx0);
        Orders orders = this.f148275f;
        if (orders != null) {
            textView.setText(com.tencent.mm.wallet_core.ui.r1.n(orders.f169646h, orders.f169649m));
        }
        PayInfo payInfo = (PayInfo) getInput().getParcelable("key_pay_info");
        if (payInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemittanceResultOldUI", "payInfo is null!!!", null);
            finish();
            return;
        }
        Bundle bundle = payInfo.f181662u;
        if (bundle != null) {
            this.f148278i = bundle.getBoolean("extinfo_key_4");
            string = payInfo.f181662u.getString("extinfo_key_1");
        } else {
            string = "";
        }
        int i16 = payInfo.f181649e;
        this.f148276g = i16;
        this.f148277h = string;
        String strZ = com.tencent.mm.wallet_core.ui.r1.z(string);
        if (i16 == 31) {
            TextView textView2 = (TextView) findViewById(R.id.f42913lx2);
            String string2 = getString(R.string.i16, strZ);
            if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
                textView2.setVisibility(8);
            } else {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                float textSize = textView2.getTextSize();
                ((w90.e) xVar).getClass();
                textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string2, textSize));
                textView2.setVisibility(0);
            }
            View viewFindViewById = findViewById(R.id.lwt);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (this.f148275f.f169650n > 0.0d) {
                Resources resources = getResources();
                Orders orders2 = this.f148275f;
                ((TextView) findViewById(R.id.f40290bf1)).setText(resources.getString(R.string.f48628i14, com.tencent.mm.wallet_core.ui.r1.n(orders2.f169650n, orders2.f169649m)));
                View viewFindViewById2 = findViewById(R.id.f40291bf2);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            Bundle bundle2 = payInfo.f181662u;
            String string3 = bundle2 != null ? bundle2.getString("extinfo_key_2") : "";
            if (i16 != 32 && i16 != 33) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(string3)) {
                    strZ = strZ + getString(R.string.i1n);
                } else {
                    strZ = strZ + "\uff08" + com.tencent.mm.wallet_core.ui.r1.A(string3) + "\uff09";
                }
            }
            TextView textView3 = (TextView) findViewById(R.id.f42913lx2);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strZ)) {
                textView3.setVisibility(8);
            } else {
                String string4 = getString(R.string.f48629i15, strZ);
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                float textSize2 = textView3.getTextSize();
                ((w90.e) xVar2).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string4, textSize2));
                textView3.setVisibility(0);
            }
            if (i16 == 33 || i16 == 32) {
                View viewFindViewById3 = findViewById(R.id.lwy);
                TextView textView4 = (TextView) findViewById(R.id.lwz);
                TextView textView5 = (TextView) findViewById(R.id.lwx);
                String string5 = payInfo.f181662u.getString("extinfo_key_3");
                String string6 = payInfo.f181662u.getString("extinfo_key_8");
                boolean z17 = true;
                if (com.tencent.mm.sdk.platformtools.x8.K0(string5)) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    z16 = false;
                } else {
                    x90.x xVar3 = (x90.x) bv4.n0.c(x90.x.class);
                    float textSize3 = textView5.getTextSize();
                    ((w90.e) xVar3).getClass();
                    textView5.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string5, textSize3));
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById3, arrayList4.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById3.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(string6)) {
                        textView4.setText(string6);
                    }
                    z16 = true;
                }
                View viewFindViewById4 = findViewById(R.id.lwv);
                TextView textView6 = (TextView) findViewById(R.id.lww);
                TextView textView7 = (TextView) findViewById(R.id.lwu);
                String string7 = payInfo.f181662u.getString("extinfo_key_6");
                String string8 = payInfo.f181662u.getString("extinfo_key_7");
                if (com.tencent.mm.sdk.platformtools.x8.K0(string8)) {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(8);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById4, arrayList5.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById4.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    z17 = false;
                } else {
                    x90.x xVar4 = (x90.x) bv4.n0.c(x90.x.class);
                    float textSize4 = textView7.getTextSize();
                    ((w90.e) xVar4).getClass();
                    textView7.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string8, textSize4));
                    textView7.setVisibility(0);
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(string7)) {
                        x90.x xVar5 = (x90.x) bv4.n0.c(x90.x.class);
                        float textSize5 = textView6.getTextSize();
                        ((w90.e) xVar5).getClass();
                        textView6.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string7, textSize5));
                    }
                }
                if (!z16 && !z17) {
                    View viewFindViewById5 = findViewById(R.id.lwt);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewFindViewById5, arrayList6.toArray(), "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById5.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/remittance/ui/RemittanceResultOldUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else if (i16 == 5 && (list = this.f148275f.M) != null && ((ArrayList) list).get(0) != null && !TextUtils.isEmpty(((Orders.Commodity) ((ArrayList) this.f148275f.M).get(0)).f169676g)) {
                textView3.setText(((Orders.Commodity) ((ArrayList) this.f148275f.M).get(0)).f169676g);
            }
        }
        ((Button) findViewById(R.id.f42912lx1)).setOnClickListener(new z7(this));
        ((cq2.j2) ((cq2.e1) bv4.n0.c(cq2.e1.class))).da(this);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceResultUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f148275f = (Orders) getInput().getParcelable("key_orders");
        initView();
        if (this.f148276g == 31) {
            String str = ((ArrayList) this.f148275f.M).size() > 0 ? ((Orders.Commodity) ((ArrayList) this.f148275f.M).get(0)).f169684r : "";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceResultOldUI", "transId: %s", str);
            rk3.p.da().ga().d(str, this.f148277h, "");
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            N6();
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // com.tencent.mm.plugin.remittance.ui.RemittanceResultUI, com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        return false;
    }
}
