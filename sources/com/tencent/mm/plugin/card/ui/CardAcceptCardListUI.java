package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.model.CardInfo;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.pr;

/* loaded from: classes13.dex */
public class CardAcceptCardListUI extends MMActivity implements com.tencent.mm.modelbase.u0, v9 {
    public static final /* synthetic */ int N = 0;

    /* renamed from: e, reason: collision with root package name */
    public View f89356e;

    /* renamed from: f, reason: collision with root package name */
    public View f89357f;

    /* renamed from: g, reason: collision with root package name */
    public View f89358g;

    /* renamed from: n, reason: collision with root package name */
    public View f89362n;

    /* renamed from: o, reason: collision with root package name */
    public Button f89363o;

    /* renamed from: p, reason: collision with root package name */
    public View f89364p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f89365q;

    /* renamed from: r, reason: collision with root package name */
    public Button f89366r;

    /* renamed from: u, reason: collision with root package name */
    public int f89369u;

    /* renamed from: v, reason: collision with root package name */
    public String f89370v;

    /* renamed from: w, reason: collision with root package name */
    public int f89371w;

    /* renamed from: x, reason: collision with root package name */
    public String f89372x;

    /* renamed from: h, reason: collision with root package name */
    public ListView f89359h = null;

    /* renamed from: i, reason: collision with root package name */
    public b f89360i = null;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f89361m = null;

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f89367s = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public String f89368t = "";

    /* renamed from: y, reason: collision with root package name */
    public int f89373y = 8;

    /* renamed from: z, reason: collision with root package name */
    public int f89374z = 7;
    public String A = "";
    public String B = "";
    public String C = "";
    public boolean D = false;
    public int E = 0;
    public String F = "";
    public String G = "";
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();

    /* renamed from: J, reason: collision with root package name */
    public final LinkedList f89355J = new LinkedList();
    public final LinkedList K = new LinkedList();
    public final HashMap L = new HashMap();
    public String M = "";

    public static LinkedList K6(CardAcceptCardListUI cardAcceptCardListUI) {
        cardAcceptCardListUI.getClass();
        LinkedList linkedList = new LinkedList();
        int i16 = 0;
        while (true) {
            LinkedList linkedList2 = cardAcceptCardListUI.f89367s;
            if (i16 >= linkedList2.size()) {
                return linkedList;
            }
            linkedList.add((pr) linkedList2.get(i16));
            i16++;
        }
    }

    public final void L6(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "CardAcceptCardListUI finishUI() result_code:" + i16, null);
        Intent intent = new Intent();
        intent.putExtra("card_list", this.f89368t);
        intent.putExtra("result_code", i16);
        setResult(0, intent);
        finish();
    }

    public final String M6() {
        if (TextUtils.isEmpty(this.F) || TextUtils.isEmpty(this.G)) {
            return !TextUtils.isEmpty(this.F) ? this.F : !TextUtils.isEmpty(this.G) ? um1.a0.j(this.G) : "";
        }
        return this.F + "," + um1.a0.j(this.G);
    }

    public final void N6() {
        if (TextUtils.isEmpty(this.f89372x)) {
            this.f89365q.setText(R.string.av6);
        } else {
            this.f89365q.setText(this.f89372x);
        }
    }

    public void O6(boolean z16) {
        if (z16) {
            this.f89361m = com.tencent.mm.ui.widget.dialog.r3.g(this, getString(R.string.ggc), false, 0, null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f89361m;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f89361m.dismiss();
        this.f89361m = null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44373oq;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.ar7);
        setBackBtn(new c(this));
        this.f89356e = findViewById(R.id.b7a);
        this.f89357f = findViewById(R.id.ofx);
        this.f89358g = findViewById(R.id.i3k);
        View view = this.f89357f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f89359h = (ListView) findViewById(android.R.id.list);
        this.f89359h.setEmptyView((RelativeLayout) findViewById(R.id.cho));
        b bVar = new b(this);
        this.f89360i = bVar;
        this.f89359h.setAdapter((ListAdapter) bVar);
        this.f89359h.setOnItemClickListener(new d(this));
        this.f89362n = findViewById(R.id.b7e);
        Button button = (Button) findViewById(R.id.b76);
        this.f89363o = button;
        button.setOnClickListener(new e(this));
        this.f89363o.setEnabled(false);
        this.f89364p = findViewById(R.id.bbi);
        this.f89365q = (TextView) findViewById(R.id.bbj);
        Button button2 = (Button) findViewById(R.id.bbh);
        this.f89366r = button2;
        button2.setOnClickListener(new f(this));
        Intent intent = getIntent();
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardAcceptCardListUI", "CardAcceptCardListUI initView () intent == null", null);
            L6(2);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "CardAcceptCardListUI handle data", null);
        String stringExtra = intent.getStringExtra("key_in_card_list");
        this.f89373y = intent.getIntExtra("key_from_scene", 8);
        String stringExtra2 = intent.getStringExtra("key_package_name");
        String stringExtra3 = intent.getStringExtra("key_sign");
        this.f89374z = getIntent().getIntExtra("key_stastic_scene", 7);
        this.A = getIntent().getStringExtra("src_username");
        this.B = getIntent().getStringExtra("js_url");
        this.C = getIntent().getStringExtra("key_consumed_card_id");
        this.M = getIntent().getStringExtra("key_template_id");
        ArrayList arrayListA = um1.v.a(stringExtra, this.f89373y);
        if (arrayListA == null || arrayListA.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardAcceptCardListUI", "CardAcceptCardListUI initView () tempList == null || tempList.size() == 0", null);
            L6(2);
            return;
        }
        LinkedList linkedList = this.f89367s;
        linkedList.clear();
        linkedList.addAll(arrayListA);
        this.f89355J.clear();
        this.K.clear();
        this.L.clear();
        O6(true);
        rg0.j1.n().f345592b.g(new gm1.i0(linkedList, this.f89373y, stringExtra2, stringExtra3, this.A, this.B, this.C, this.f89374z));
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 2 && i17 == -1) {
            int intExtra = intent.getIntExtra("Ktag_range_index", 0);
            this.E = intExtra;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "mPrivateSelelct : %d", Integer.valueOf(intExtra));
            if (this.E < 2) {
                N6();
                return;
            }
            this.F = intent.getStringExtra("Klabel_name_list");
            this.G = intent.getStringExtra("Kother_user_name_list");
            if (TextUtils.isEmpty(this.F) && TextUtils.isEmpty(this.G)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardAcceptCardListUI", "mLabelNameList by getIntent is empty", null);
                N6();
                return;
            }
            List listAsList = Arrays.asList(this.F.split(","));
            this.I = um1.a0.h(listAsList);
            this.H = um1.a0.i(listAsList);
            String str = this.G;
            if (str != null && str.length() > 0) {
                this.H.addAll(Arrays.asList(this.G.split(",")));
            }
            if (this.I != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "mPrivateIdsList size is " + this.I.size(), null);
            }
            if (this.H != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "mPrivateNamesList size is " + this.H.size(), null);
                Iterator it = this.H.iterator();
                while (it.hasNext()) {
                }
            }
            if (TextUtils.isEmpty(this.F)) {
                N6();
                return;
            }
            int i18 = this.E;
            if (i18 == 2) {
                this.f89365q.setText(getString(R.string.av8, M6()));
            } else if (i18 == 3) {
                this.f89365q.setText(getString(R.string.av7, M6()));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.n().f345592b.a(1079, this);
        rg0.j1.n().f345592b.a(1049, this);
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX, this);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        rg0.j1.n().f345592b.s(1079, this);
        rg0.j1.n().f345592b.s(1049, this);
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.lbs.r0.CTRL_INDEX, this);
        this.f89367s.clear();
        b bVar = this.f89360i;
        ((ArrayList) bVar.f89553d).clear();
        bVar.f89555f = null;
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "CardAcceptCardListUI onKeyDown() back cancel", null);
            L6(1);
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException {
        ArrayList arrayList;
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardAcceptCardListUI", "CardAddEntranceUI onSceneEnd() netsene type" + n1Var.getType() + "errType = " + i16 + " errCode = " + i17, null);
            O6(false);
            um1.r.d(this, str, i17);
            if (n1Var instanceof gm1.x) {
                this.f89368t = str;
                return;
            } else {
                if (n1Var instanceof om1.e) {
                    this.f89368t = "";
                    return;
                }
                return;
            }
        }
        if (!(n1Var instanceof gm1.i0)) {
            if (n1Var instanceof gm1.x) {
                O6(false);
                gm1.x xVar = (gm1.x) n1Var;
                if (xVar.f254547g != 0) {
                    String string = xVar.f254548h;
                    if (TextUtils.isEmpty(string)) {
                        string = getString(R.string.arl);
                    }
                    tw4.e1.F(this, string, null, false, new g(this));
                    this.f89368t = xVar.f254546f;
                    return;
                }
                tw4.e1.S(this, getResources().getString(R.string.aso));
                Intent intent = new Intent();
                intent.putExtra("card_list", xVar.f254546f);
                setResult(-1, intent);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "CardAcceptCardListUI setResult RESULT_OK for card", null);
                um1.a0.J();
                finish();
                return;
            }
            if (n1Var instanceof om1.e) {
                O6(false);
                om1.e eVar = (om1.e) n1Var;
                String str2 = eVar.f320863f;
                int i18 = eVar.f320864g;
                String string2 = eVar.f320865h;
                this.f89368t = str2;
                if (i18 != 0) {
                    if (TextUtils.isEmpty(string2)) {
                        string2 = getString(R.string.avg);
                    }
                    tw4.e1.F(this, string2, null, false, new h(this));
                    return;
                }
                tw4.e1.S(this, getResources().getString(R.string.arc));
                Intent intent2 = new Intent();
                intent2.putExtra("card_list", this.f89368t);
                setResult(-1, intent2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "CardAcceptCardListUI setResult RESULT_OK for sharecard", null);
                um1.a0.K();
                ShareCardInfo shareCardInfo = new ShareCardInfo();
                um1.t.q(shareCardInfo, str2);
                um1.a0.E(shareCardInfo);
                gm1.t0.Ra().b();
                finish();
                return;
            }
            return;
        }
        O6(false);
        gm1.i0 i0Var = (gm1.i0) n1Var;
        String str3 = i0Var.f254432f;
        this.f89369u = i0Var.f254433g;
        this.f89370v = i0Var.f254434h;
        this.f89371w = i0Var.f254435i;
        this.f89372x = i0Var.f254436m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "accept_button_status: " + this.f89369u + "  accept_button_wording: " + this.f89370v, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "private_status: " + this.f89371w + "  private_wording: " + this.f89372x, null);
        ArrayList arrayListC = um1.t.c(str3);
        HashMap map = this.L;
        if (arrayListC == null || arrayListC.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardAcceptCardListUI", "geCardInfoListByTpId list is empty!", null);
            arrayList = null;
        } else {
            this.f89355J.clear();
            LinkedList linkedList = this.K;
            linkedList.clear();
            map.clear();
            arrayList = new ArrayList();
            for (int i19 = 0; i19 < arrayListC.size(); i19++) {
                CardInfo cardInfo = (CardInfo) arrayListC.get(i19);
                if (linkedList.contains(cardInfo.field_card_tp_id)) {
                    map.put(cardInfo.field_card_tp_id, Integer.valueOf(((Integer) map.get(cardInfo.field_card_tp_id)).intValue() + 1));
                } else {
                    arrayList.add(cardInfo);
                    map.put(cardInfo.field_card_tp_id, 1);
                    linkedList.add(cardInfo.field_card_tp_id);
                }
            }
        }
        if (arrayListC == null || arrayListC.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardAcceptCardListUI", "The card info list size is 0!", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardAcceptCardListUI", "The card info list size is " + arrayListC.size(), null);
            if (arrayList != null && arrayList.size() > 0) {
                b bVar = this.f89360i;
                ArrayList arrayList2 = (ArrayList) bVar.f89553d;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
                bVar.f89554e.putAll(map);
            }
            this.f89360i.notifyDataSetChanged();
            if (((CardInfo) arrayListC.get(0)).i()) {
                this.D = true;
            }
        }
        View view = this.f89357f;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (this.f89360i.getCount() <= 0) {
            View view2 = this.f89362n;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f89364p;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f89356e.setBackgroundColor(getResources().getColor(R.color.f35618h0));
            return;
        }
        CardInfo cardInfo2 = (CardInfo) ((ArrayList) this.f89360i.f89553d).get(0);
        setActionbarColor(um1.a0.d(cardInfo2.x0().f397571p));
        this.f89356e.setBackgroundColor(um1.a0.d(cardInfo2.x0().f397571p));
        View view4 = this.f89362n;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(0);
        Collections.reverse(arrayList6);
        ie0.a.d(view4, arrayList6.toArray(), "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        StateListDrawable stateListDrawable = new StateListDrawable();
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.f37004qw);
        if (this.f89369u == 1) {
            this.f89363o.setEnabled(true);
            ShapeDrawable shapeDrawableN = um1.a0.n(this, um1.a0.d(cardInfo2.x0().f397571p), dimensionPixelOffset);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, um1.a0.n(this, um1.a0.e(cardInfo2.x0().f397571p, 175), dimensionPixelOffset));
            stateListDrawable.addState(new int[0], shapeDrawableN);
        } else {
            this.f89363o.setEnabled(false);
            stateListDrawable.addState(new int[0], um1.a0.n(this, um1.a0.e(cardInfo2.x0().f397571p, 175), dimensionPixelOffset));
        }
        this.f89363o.setBackgroundDrawable(stateListDrawable);
        if (!TextUtils.isEmpty(this.f89370v)) {
            this.f89363o.setText(this.f89370v);
        }
        if (this.f89371w != 1) {
            View view5 = this.f89364p;
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view5, arrayList7.toArray(), "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f89357f.getLayoutParams();
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.f36735j3);
            layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36681hj);
            this.f89357f.setLayoutParams(layoutParams);
            this.f89357f.invalidate();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f89362n.getLayoutParams();
            layoutParams2.addRule(8, R.id.i3k);
            this.f89362n.setLayoutParams(layoutParams2);
            this.f89362n.invalidate();
            return;
        }
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.i_);
        ShapeDrawable shapeDrawableL = um1.a0.l(this, getResources().getColor(R.color.aaw), dimensionPixelOffset2);
        ShapeDrawable shapeDrawableN2 = um1.a0.n(this, getResources().getColor(R.color.aaw), dimensionPixelOffset2);
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(new int[]{android.R.attr.state_pressed}, shapeDrawableN2);
        stateListDrawable2.addState(new int[0], shapeDrawableL);
        this.f89366r.setBackgroundDrawable(stateListDrawable2);
        this.f89366r.setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled}, new int[0]}, new int[]{um1.a0.d(cardInfo2.x0().f397571p), getResources().getColor(R.color.aaw)}));
        View view6 = this.f89364p;
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(0);
        Collections.reverse(arrayList8);
        ie0.a.d(view6, arrayList8.toArray(), "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/plugin/card/ui/CardAcceptCardListUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (TextUtils.isEmpty(this.f89372x)) {
            this.f89365q.setText(R.string.av6);
        } else {
            this.f89365q.setText(this.f89372x);
        }
    }
}
