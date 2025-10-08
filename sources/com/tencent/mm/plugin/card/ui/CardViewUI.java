package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.base.CardBaseUI;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.plugin.card.sharecard.ui.ShareCardListUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.o06;

/* loaded from: classes13.dex */
public class CardViewUI extends CardBaseUI {
    public View A;
    public int D;
    public int E;

    /* renamed from: z, reason: collision with root package name */
    public String f89539z;

    /* renamed from: x, reason: collision with root package name */
    public int f89537x = 1;

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f89538y = new LinkedList();
    public String B = "";
    public String C = "";

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public BaseAdapter K6() {
        return this.f89537x == 0 ? new s2(getApplicationContext()) : super.K6();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public gm1.r L6() {
        return gm1.r.CAN_GIFT_TYPE;
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void M6() {
        int i16 = this.f89537x;
        if (i16 == 0) {
            setMMTitle(R.string.aw7);
        } else if (i16 == 1) {
            setMMTitle(R.string.asn);
        }
        rg0.j1.n().f345592b.a(1099, this);
        int i17 = this.f89537x;
        int i18 = R.string.ar6;
        if (i17 == 0) {
            a7(true);
            o06 o06Var = new o06();
            String str = this.B;
            o06Var.f406176d = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardViewUI", "doBatchGetCardItemByTpInfo templateId:%s", str);
            rg0.j1.n().f345592b.g(new gm1.b0(this.f89538y, o06Var, this.D));
        } else if (i17 == 1) {
            View viewInflate = View.inflate(this, R.layout.f44437qi, null);
            this.A = viewInflate;
            LinearLayout linearLayout = this.f89265i;
            if (linearLayout != null) {
                linearLayout.addView(viewInflate);
            }
            i18 = R.string.avm;
        }
        View viewFindViewById = findViewById(R.id.kbw);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardViewUI", "initBaseUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/card/ui/CardViewUI", "initBaseUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) findViewById(R.id.kby)).setText(i18);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public boolean P6() {
        if (this.f89537x == 1) {
            return false;
        }
        return !(this instanceof ShareCardListUI);
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void R6(CardInfo cardInfo) throws Resources.NotFoundException {
        if (this.f89537x == 1) {
            this.f89270q = cardInfo;
            b7(this.f89539z, 1, true);
            return;
        }
        super.R6(cardInfo);
        if (this.f89270q != null) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Integer numValueOf = Integer.valueOf(this.f89270q.x0().f397566i);
            CardInfo cardInfo2 = this.f89270q;
            g0Var.c(11582, "OperGift", 4, numValueOf, cardInfo2.field_card_tp_id, cardInfo2.field_card_id, this.f89539z);
        }
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void S6(cm1.j jVar, int i16) {
        if (this.f89537x != 0) {
            super.S6(jVar, i16);
            return;
        }
        CardInfo cardInfo = (CardInfo) jVar;
        gm1.t0.ga().f231692b = cardInfo;
        Intent intent = new Intent(this, (Class<?>) CardDetailUI.class);
        intent.putExtra("key_card_id", cardInfo.field_card_id);
        intent.putExtra("key_from_scene", 51);
        intent.putExtra("key_from_appbrand_type", this.E);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardViewUI", "onGotoCardDetailUI", "(Lcom/tencent/mm/plugin/card/base/ICardInfo;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/card/ui/CardViewUI", "onGotoCardDetailUI", "(Lcom/tencent/mm/plugin/card/base/ICardInfo;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void T6() {
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI
    public void U6(cm1.j jVar, int i16) throws Resources.NotFoundException {
        if (this.f89537x == 1) {
            R6((CardInfo) jVar);
        } else {
            super.U6(jVar, i16);
        }
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardViewUI", "onCreate intent is null", null);
            finish();
            return;
        }
        this.D = intent.getIntExtra("key_previous_scene", 7);
        this.E = intent.getIntExtra("key_from_appbrand_type", 0);
        this.f89537x = intent.getIntExtra("view_type", 0);
        this.f89539z = intent.getStringExtra("user_name");
        this.C = intent.getStringExtra("key_app_id");
        String stringExtra = intent.getStringExtra("card_list");
        this.B = getIntent().getStringExtra("key_template_id");
        if (this.f89537x == 0) {
            if (TextUtils.isEmpty(stringExtra)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardViewUI", "oncreate card_list is empty", null);
                finish();
                return;
            }
            LinkedList linkedListA = um1.x.a(stringExtra, this.D, this.C);
            if (linkedListA != null && linkedListA.size() > 0) {
                LinkedList linkedList = this.f89538y;
                linkedList.clear();
                linkedList.addAll(linkedListA);
            }
        }
        initView();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.n().f345592b.s(1099, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.card.base.CardBaseUI, com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (!(n1Var instanceof gm1.b0)) {
            super.onSceneEnd(i16, i17, str, n1Var);
            return;
        }
        a7(false);
        if (i16 != 0 || i17 != 0) {
            um1.r.d(this, str, i17);
            return;
        }
        LinkedList linkedList = ((gm1.b0) n1Var).f254389f;
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        BaseAdapter baseAdapter = this.f89262f;
        if (baseAdapter instanceof s2) {
            s2 s2Var = (s2) baseAdapter;
            ArrayList arrayList = (ArrayList) s2Var.f89777e;
            arrayList.clear();
            arrayList.addAll(linkedList);
            ArrayList arrayList2 = (ArrayList) s2Var.f89778f;
            arrayList2.clear();
            for (int i18 = 0; i18 < linkedList.size(); i18++) {
                arrayList2.add(Boolean.TRUE);
            }
        }
        this.f89262f.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
        if (this.D == 26) {
            overridePendingTransition(0, 0);
        }
    }
}
