package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.balance.model.lqt.CgiLqtPlanIndex$PlanIndexParcel;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.jw4;
import wq4.tc;

/* loaded from: classes10.dex */
public class WalletLqtPlanHomeUI extends WalletLqtBasePresenterUI {

    /* renamed from: t */
    public static final /* synthetic */ int f167999t = 0;

    /* renamed from: f */
    public ListView f168000f;

    /* renamed from: g */
    public Button f168001g;

    /* renamed from: h */
    public RelativeLayout f168002h;

    /* renamed from: i */
    public LinearLayout f168003i;

    /* renamed from: m */
    public RelativeLayout f168004m;

    /* renamed from: n */
    public TextView f168005n;

    /* renamed from: o */
    public ViewGroup f168006o;

    /* renamed from: p */
    public final com.tencent.mm.plugin.wallet.balance.model.lqt.x1 f168007p = (com.tencent.mm.plugin.wallet.balance.model.lqt.x1) this.f167917e.a(this, com.tencent.mm.plugin.wallet.balance.model.lqt.x1.class);

    /* renamed from: q */
    public b5 f168008q = new b5(this, null);

    /* renamed from: r */
    public List f168009r = new ArrayList();

    /* renamed from: s */
    public int f168010s;

    public final void L6(boolean z16) {
        com.tencent.mm.plugin.wallet.balance.model.lqt.c0 c0Var = new com.tencent.mm.plugin.wallet.balance.model.lqt.c0();
        c0Var.f200528c = new com.tencent.mm.plugin.wallet.balance.model.lqt.r();
        c0Var.c(new x4(this, z16), true);
    }

    public final void M6(int i16) throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "go to add plan ui -> add", null);
        Intent intent = new Intent(this, (Class<?>) WalletLqtPlanAddUI.class);
        intent.putExtra("key_mode", 1);
        startActivityForResult(intent, i16);
    }

    public final void N6() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "show null plan home ui", null);
        setMMTitle(getString(R.string.kqr));
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.ixa);
        this.f168004m = relativeLayout;
        relativeLayout.setVisibility(0);
        ((LinearLayout) findViewById(R.id.ix_)).setOnClickListener(new v4(this));
    }

    public final void O6(jw4 jw4Var) {
        if (jw4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "resp is null", null);
            finish();
            return;
        }
        LinkedList linkedList = jw4Var.f402724f;
        if (linkedList == null || linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "show empty view", null);
            if (this.f168010s != 3) {
                finish();
                return;
            }
            N6();
            this.f168009r = linkedList;
            this.f168008q.notifyDataSetChanged();
            this.f168006o.setVisibility(8);
            return;
        }
        if (x8.K0(jw4Var.f402729n)) {
            setMMTitle("");
        } else {
            setMMTitle(jw4Var.f402729n);
        }
        setActionbarColor(getContext().getResources().getColor(R.color.a));
        this.f168002h.setVisibility(8);
        this.f168000f.setVisibility(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "limit: %s", Long.valueOf(jw4Var.f402725g));
        this.f168006o.setVisibility(0);
        if (jw4Var.f402725g <= linkedList.size()) {
            View viewFindViewById = this.f168006o.findViewById(R.id.iu4);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanHomeUI", "updateFooterView", "(Lcom/tencent/mm/protocal/protobuf/PlanIndexResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanHomeUI", "updateFooterView", "(Lcom/tencent/mm/protocal/protobuf/PlanIndexResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) this.f168006o.findViewById(R.id.iu5);
            textView.setPadding(is4.a.b(getContext(), 24), 0, 0, 0);
            textView.setText(jw4Var.f402728m);
            textView.setTextColor(getContext().getResources().getColor(R.color.tk));
            this.f168006o.setEnabled(false);
        } else {
            View viewFindViewById2 = this.f168006o.findViewById(R.id.iu4);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanHomeUI", "updateFooterView", "(Lcom/tencent/mm/protocal/protobuf/PlanIndexResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/wallet/balance/ui/lqt/WalletLqtPlanHomeUI", "updateFooterView", "(Lcom/tencent/mm/protocal/protobuf/PlanIndexResp;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = (TextView) this.f168006o.findViewById(R.id.iu5);
            textView2.setPadding(0, 0, 0, 0);
            textView2.setText(R.string.kol);
            textView2.setTextColor(getResources().getColor(R.color.a0c));
            this.f168006o.setEnabled(true);
        }
        this.f168009r = linkedList;
        this.f168008q.notifyDataSetChanged();
        tc tcVar = jw4Var.f402727i;
        if (tcVar == null || x8.K0(tcVar.f410663d)) {
            this.f168003i.setVisibility(8);
            return;
        }
        this.f168005n.setText(jw4Var.f402727i.f410663d);
        this.f168003i.setOnClickListener(new w4(this, jw4Var));
        this.f168003i.setVisibility(0);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.btr;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f168000f = (ListView) findViewById(R.id.it7);
        this.f168001g = (Button) findViewById(R.id.it2);
        this.f168002h = (RelativeLayout) findViewById(R.id.it4);
        this.f168003i = (LinearLayout) findViewById(R.id.iuu);
        this.f168005n = (TextView) findViewById(R.id.iuv);
        b5 b5Var = new b5(this, null);
        this.f168008q = b5Var;
        this.f168000f.setAdapter((ListAdapter) b5Var);
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this).inflate(R.layout.btq, (ViewGroup) this.f168000f, false);
        this.f168006o = viewGroup;
        viewGroup.setOnClickListener(new u4(this));
        this.f168000f.addFooterView(this.f168006o);
        this.f168001g.setOnClickListener(new s4(this));
        this.f168000f.setOnItemClickListener(new t4(this));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "activity result: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 5 && i17 == -1) {
            i16 = intent.getIntExtra("oper_type", -1);
        }
        this.f168010s = i16;
        if (i16 != 1 && i16 != 2 && i16 != 3) {
            switch (i16) {
                case 65281:
                    if (i17 == -1) {
                        L6(false);
                        break;
                    }
                    break;
                case 65282:
                    if (i17 != -1) {
                        finish();
                        break;
                    } else {
                        L6(false);
                        break;
                    }
                case 65283:
                    if (i17 == -1) {
                        L6(false);
                        this.f168004m.setVisibility(8);
                        break;
                    }
                    break;
            }
        } else if (i17 == -1) {
            String stringExtra = intent.getStringExtra("encrypt_pwd");
            int intExtra = intent.getIntExtra("oper_type", -1);
            int intExtra2 = intent.getIntExtra("plan_id", -1);
            Dialog dialogE = com.tencent.mm.wallet_core.ui.b2.e(getContext(), false, false, null);
            com.tencent.mm.plugin.wallet.balance.model.lqt.w1 w1Var = this.f168007p.f167723b;
            w1Var.getClass();
            ((e65.q) ((e65.q) e65.u.g(Integer.valueOf(intExtra), Integer.valueOf(intExtra2), stringExtra)).u(w1Var).s(new a5(this, dialogE))).p(new y4(this, dialogE));
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.wallet.balance.ui.lqt.WalletLqtBasePresenterUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        fixStatusbar(true);
        super.onCreate(bundle);
        setMMTitle("");
        setActionbarColor(getResources().getColor(R.color.a));
        setStatusColor();
        hideActionbarLine();
        overridePendingTransition(R.anim.ea, 0);
        initView();
        int intExtra = getIntent().getIntExtra("key_plan_go_scene_ui", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "WalletLqtPlanHomeUI scene\uff1a%s", Integer.valueOf(intExtra));
        if (intExtra == 1) {
            M6(65282);
            return;
        }
        if (intExtra == 2) {
            N6();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "go to plan home ui", null);
        Parcelable parcelableExtra = getIntent().getParcelableExtra("key_plan_index_resp");
        if (parcelableExtra instanceof CgiLqtPlanIndex$PlanIndexParcel) {
            O6(com.tencent.mm.plugin.wallet.balance.model.lqt.r.q((CgiLqtPlanIndex$PlanIndexParcel) parcelableExtra));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanHomeUI", "parcelable no instanceof CgiLqtPlanIndex.PlanIndexParcel", null);
            finish();
        }
    }
}
