package com.tencent.mm.plugin.card.sharecard.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ConsumedCouponCardCodeEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.lbs.r0;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import gm1.q;
import gm1.t0;
import ie0.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import je0.c;
import k51.e;
import om1.g;
import om1.o;
import pm1.h;
import pm1.i;
import pm1.j;
import rg0.j1;
import tw4.e1;
import um1.a0;
import um1.r;
import um1.t;
import vj0.b;
import wq4.ds;
import wu0.f;

/* loaded from: classes13.dex */
public class CardConsumeSuccessUI extends MMActivity implements u0 {
    public static final /* synthetic */ int G = 0;

    /* renamed from: e */
    public View f89332e;

    /* renamed from: f */
    public TextView f89333f;

    /* renamed from: g */
    public TextView f89334g;

    /* renamed from: h */
    public TextView f89335h;

    /* renamed from: i */
    public TextView f89336i;

    /* renamed from: m */
    public TextView f89337m;

    /* renamed from: n */
    public ImageView f89338n;

    /* renamed from: o */
    public Button f89339o;

    /* renamed from: p */
    public CheckBox f89340p;

    /* renamed from: q */
    public g f89341q;

    /* renamed from: r */
    public String f89342r = "";

    /* renamed from: s */
    public String f89343s = "";

    /* renamed from: t */
    public String f89344t = "";

    /* renamed from: u */
    public String f89345u = "";

    /* renamed from: v */
    public int f89346v = 0;

    /* renamed from: w */
    public int f89347w = 0;

    /* renamed from: x */
    public int f89348x = 0;

    /* renamed from: y */
    public String f89349y = "";

    /* renamed from: z */
    public String f89350z = "";
    public ArrayList A = new ArrayList();
    public ArrayList B = new ArrayList();
    public long C = 0;
    public final q3 D = new q3(Looper.getMainLooper());
    public r3 E = null;
    public final View.OnClickListener F = new h(this);

    public final String K6() {
        if (TextUtils.isEmpty(this.f89349y) || TextUtils.isEmpty(this.f89350z)) {
            return !TextUtils.isEmpty(this.f89349y) ? this.f89349y : !TextUtils.isEmpty(this.f89350z) ? a0.j(this.f89350z) : "";
        }
        return this.f89349y + "," + a0.j(this.f89350z);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f8 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean L6(java.lang.String r12) {
        /*
            r11 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            java.lang.String r1 = "MicroMsg.CardConsumeSuccessUI"
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L10
            java.lang.String r12 = "parseCardConsumedJson the consumed json is empty!"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r12, r3)
            return r2
        L10:
            java.lang.String r0 = "parseShareCardConsumedInfoParser()"
            java.lang.String r4 = "MicroMsg.ShareCardConsumedInfoParser"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 == 0) goto L25
            java.lang.String r0 = "parseShareCardConsumedInfoParser json is empty"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r3)
        L22:
            r5 = r3
            goto Le2
        L25:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lc3
            r0.<init>(r12)     // Catch: org.json.JSONException -> Lc3
            om1.g r5 = new om1.g     // Catch: org.json.JSONException -> Lc3
            r5.<init>()     // Catch: org.json.JSONException -> Lc3
            java.lang.String r6 = "consumed_box_id"
            java.lang.String r6 = r0.optString(r6)     // Catch: org.json.JSONException -> Lc3
            r5.f320869b = r6     // Catch: org.json.JSONException -> Lc3
            java.lang.String r6 = "subscribe_wording"
            java.lang.String r6 = r0.optString(r6)     // Catch: org.json.JSONException -> Lc3
            r5.f320870c = r6     // Catch: org.json.JSONException -> Lc3
            java.lang.String r6 = "subscribe_app_username"
            java.lang.String r6 = r0.optString(r6)     // Catch: org.json.JSONException -> Lc3
            r5.f320871d = r6     // Catch: org.json.JSONException -> Lc3
            java.lang.String r6 = "list"
            org.json.JSONArray r0 = r0.optJSONArray(r6)     // Catch: org.json.JSONException -> Lc3
            if (r0 == 0) goto Lbc
            int r6 = r0.length()     // Catch: org.json.JSONException -> Lc3
            if (r6 != 0) goto L58
            goto Lbc
        L58:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: org.json.JSONException -> Lc3
            r6.<init>()     // Catch: org.json.JSONException -> Lc3
            r7 = r2
        L5e:
            int r8 = r0.length()     // Catch: org.json.JSONException -> Lc3
            if (r7 >= r8) goto L87
            org.json.JSONObject r8 = r0.optJSONObject(r7)     // Catch: org.json.JSONException -> Lc3
            om1.o r9 = new om1.o     // Catch: org.json.JSONException -> Lc3
            r9.<init>()     // Catch: org.json.JSONException -> Lc3
            java.lang.String r10 = "card_ext"
            java.lang.String r10 = r8.optString(r10)     // Catch: org.json.JSONException -> Lc3
            r9.f320893b = r10     // Catch: org.json.JSONException -> Lc3
            java.lang.String r10 = "card_tp_info"
            org.json.JSONObject r8 = r8.optJSONObject(r10)     // Catch: org.json.JSONException -> Lc3
            wq4.ds r8 = um1.t.k(r8)     // Catch: org.json.JSONException -> Lc3
            r9.f320892a = r8     // Catch: org.json.JSONException -> Lc3
            r6.add(r9)     // Catch: org.json.JSONException -> Lc3
            int r7 = r7 + 1
            goto L5e
        L87:
            r5.f320868a = r6     // Catch: org.json.JSONException -> Lc3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> Lc3
            r0.<init>()     // Catch: org.json.JSONException -> Lc3
            java.lang.String r7 = "parseShareCardConsumedInfoParser() tempList size is"
            r0.append(r7)     // Catch: org.json.JSONException -> Lc3
            int r6 = r6.size()     // Catch: org.json.JSONException -> Lc3
            r0.append(r6)     // Catch: org.json.JSONException -> Lc3
            java.lang.String r0 = r0.toString()     // Catch: org.json.JSONException -> Lc3
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)     // Catch: org.json.JSONException -> Lc3
            java.lang.String r0 = r5.f320869b     // Catch: org.json.JSONException -> Lc3
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> Lc3
            if (r0 == 0) goto Lae
            java.lang.String r0 = "parseShareCardConsumedInfoParser()  consumed_box_id is empty"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)     // Catch: org.json.JSONException -> Lc3
        Lae:
            java.lang.String r0 = r5.f320870c     // Catch: org.json.JSONException -> Lc3
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> Lc3
            if (r0 == 0) goto Le2
            java.lang.String r0 = "parseShareCardConsumedInfoParser()  subscribe_wording is empty"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)     // Catch: org.json.JSONException -> Lc3
            goto Le2
        Lbc:
            java.lang.String r0 = "parseShareCardConsumedInfoParser cardItemListJson is null"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r3)     // Catch: org.json.JSONException -> Lc3
            goto L22
        Lc3:
            r0 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "parseShareCardConsumedInfoParser exception:"
            r5.<init>(r6)
            java.lang.String r6 = r0.getMessage()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r4, r5, r3)
            java.lang.String r5 = ""
            java.lang.Object[] r6 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r4, r0, r5, r6)
            goto L22
        Le2:
            r11.f89341q = r5
            if (r5 != 0) goto Lf8
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "parseCardConsumedJson the mConsumedInfo is null! json is "
            r0.<init>(r4)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r1, r12, r3)
            return r2
        Lf8:
            r12 = 1
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.card.sharecard.ui.CardConsumeSuccessUI.L6(java.lang.String):boolean");
    }

    public final void M6(int i16) {
        m2.j("MicroMsg.CardConsumeSuccessUI", "pushConsumedEvent resultCode is " + i16, null);
        ConsumedCouponCardCodeEvent consumedCouponCardCodeEvent = new ConsumedCouponCardCodeEvent();
        consumedCouponCardCodeEvent.f51422g.f213740a = i16;
        consumedCouponCardCodeEvent.e();
    }

    public final void N6() {
        getContentView().setBackgroundColor(getResources().getColor(R.color.h0));
        View viewFindViewById = findViewById(R.id.m7i);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeSuccessUI", "resetBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeSuccessUI", "resetBg", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void O6(boolean z16) {
        if (z16) {
            this.E = r3.g(this, getString(R.string.ggc), true, 0, null);
            return;
        }
        r3 r3Var = this.E;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.E.dismiss();
        this.E = null;
    }

    public final void P6(String str) {
        int iD = a0.d(str);
        this.f89332e.setBackgroundColor(iD);
        setActionbarColor(iD);
        if (eo.h.c(16)) {
            this.f89339o.setBackground(a0.n(this, iD, getResources().getDimensionPixelSize(R.dimen.q_) / 2));
        } else {
            this.f89339o.setBackgroundDrawable(a0.n(this, iD, getResources().getDimensionPixelSize(R.dimen.q_) / 2));
        }
        this.f89332e.invalidate();
    }

    public final void Q6() throws Resources.NotFoundException {
        if (this.f89341q == null) {
            m2.e("MicroMsg.CardConsumeSuccessUI", "don't updateView() , mConsumedInfo is null", null);
            return;
        }
        View viewFindViewById = findViewById(R.id.m7i);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeSuccessUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(viewFindViewById, "com/tencent/mm/plugin/card/sharecard/ui/CardConsumeSuccessUI", "updateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (TextUtils.isEmpty(this.f89341q.f320870c) || TextUtils.isEmpty(this.f89341q.f320871d)) {
            this.f89340p.setVisibility(8);
            m2.e("MicroMsg.CardConsumeSuccessUI", "mConsumedInfo.subscribe_wording is empty or subscribe_app_username is empty!", null);
        } else {
            this.f89340p.setText(this.f89341q.f320870c);
            this.f89340p.setVisibility(0);
        }
        ArrayList arrayList2 = this.f89341q.f320868a;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            this.f89339o.setEnabled(false);
            m2.e("MicroMsg.CardConsumeSuccessUI", "mConsumedInfo.list is null!", null);
            return;
        }
        this.f89335h.setText(getString(R.string.as0, Integer.valueOf(this.f89341q.f320868a.size())));
        ds dsVar = ((o) this.f89341q.f320868a.get(0)).f320892a;
        if (dsVar == null) {
            m2.e("MicroMsg.CardConsumeSuccessUI", "cardTpInfo is null!", null);
            return;
        }
        P6(dsVar.f397571p);
        this.f89333f.setText(dsVar.f397568m);
        this.f89334g.setText(dsVar.f397569n);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qr);
        if (TextUtils.isEmpty(dsVar.f397562e)) {
            m2.e("MicroMsg.CardConsumeSuccessUI", "cardTpInfo.logo_url is empty!", null);
            this.f89338n.setImageResource(R.drawable.cbt);
        } else {
            f fVar = new f();
            fVar.f417286g = b.D();
            fVar.f417285f = q.m(dsVar.f397562e);
            fVar.f417281b = true;
            fVar.f417299t = true;
            fVar.f417280a = true;
            fVar.f417290k = dimensionPixelSize;
            fVar.f417289j = dimensionPixelSize;
            fVar.f417294o = R.drawable.cbt;
            vu0.a.b().h(dsVar.f397562e, this.f89338n, fVar.a());
        }
        if (TextUtils.isEmpty(dsVar.D)) {
            this.f89339o.setText(R.string.arx);
        } else {
            m2.e("MicroMsg.CardConsumeSuccessUI", "accept_wording is empty!", null);
            this.f89339o.setText(dsVar.D);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.p6;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        setBackBtn(new pm1.g(this));
        this.f89332e = getContentView();
        this.f89333f = (TextView) findViewById(R.id.b8b);
        this.f89334g = (TextView) findViewById(R.id.bb0);
        this.f89335h = (TextView) findViewById(R.id.nru);
        this.f89336i = (TextView) findViewById(R.id.nrt);
        this.f89337m = (TextView) findViewById(R.id.nrs);
        this.f89338n = (ImageView) findViewById(R.id.b_w);
        this.f89339o = (Button) findViewById(R.id.bp);
        this.f89340p = (CheckBox) findViewById(R.id.a6i);
        Button button = this.f89339o;
        View.OnClickListener onClickListener = this.F;
        button.setOnClickListener(onClickListener);
        this.f89340p.setOnClickListener(onClickListener);
        this.f89336i.setOnClickListener(onClickListener);
        if (this.f89341q != null) {
            Q6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1) {
            int intExtra = intent.getIntExtra("Ktag_range_index", 0);
            this.f89348x = intExtra;
            m2.j("MicroMsg.CardConsumeSuccessUI", "mPrivateSelelct : %d", Integer.valueOf(intExtra));
            if (this.f89348x < 2) {
                this.f89337m.setVisibility(8);
                return;
            }
            this.f89349y = intent.getStringExtra("Klabel_name_list");
            this.f89350z = intent.getStringExtra("Kother_user_name_list");
            if (TextUtils.isEmpty(this.f89349y) && TextUtils.isEmpty(this.f89350z)) {
                m2.e("MicroMsg.CardConsumeSuccessUI", "mLabelNameList and mPrivateTmpUsers by getIntent is empty", null);
                return;
            }
            List listAsList = Arrays.asList(this.f89349y.split(","));
            this.B = a0.h(listAsList);
            this.A = a0.i(listAsList);
            String str = this.f89350z;
            if (str != null && str.length() > 0) {
                this.A.addAll(Arrays.asList(this.f89350z.split(",")));
            }
            if (this.B != null) {
                m2.j("MicroMsg.CardConsumeSuccessUI", "mPrivateIdsList size is " + this.B.size(), null);
            }
            if (this.A != null) {
                m2.j("MicroMsg.CardConsumeSuccessUI", "mPrivateNamesList size is " + this.A.size(), null);
                Iterator it = this.A.iterator();
                while (it.hasNext()) {
                }
            }
            int i18 = this.f89348x;
            if (i18 == 2) {
                this.f89337m.setVisibility(0);
                this.f89337m.setText(getString(R.string.av8, K6()));
            } else if (i18 != 3) {
                this.f89337m.setVisibility(8);
            } else {
                this.f89337m.setVisibility(0);
                this.f89337m.setText(getString(R.string.av7, K6()));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        ds dsVar;
        super.onCreate(bundle);
        m2.j("MicroMsg.CardConsumeSuccessUI", "onCreate()", null);
        this.C = System.currentTimeMillis();
        String stringExtra = "";
        setMMTitle("");
        setResult(0);
        j1.n().f345592b.a(r0.CTRL_INDEX, this);
        j1.n().f345592b.a(e.CTRL_INDEX, this);
        int intExtra = getIntent().getIntExtra("key_from_scene", 0);
        this.f89346v = intExtra;
        if (intExtra == 1) {
            m2.j("MicroMsg.CardConsumeSuccessUI", "SCENE_FROM_JS", null);
            this.f89343s = getIntent().getStringExtra("key_consumed_card_id");
            this.f89345u = getIntent().getStringExtra("key_consumed_Code");
            if (TextUtils.isEmpty(this.f89343s)) {
                m2.e("MicroMsg.CardConsumeSuccessUI", "the mConsumdeCardId is empty!", null);
                M6(0);
                finish();
                return;
            } else {
                m2.j("MicroMsg.CardConsumeSuccessUI", "the mConsumdeCode is " + this.f89345u, null);
                O6(true);
                j1.n().f345592b.g(new om1.c("", 20, this.f89343s, this.f89345u));
                N6();
                this.f89347w = 7;
            }
        } else if (intExtra == 2) {
            m2.j("MicroMsg.CardConsumeSuccessUI", "SCENE_FROM_MSG_UI", null);
            String stringExtra2 = getIntent().getStringExtra("key_card_id");
            this.f89342r = stringExtra2;
            if (TextUtils.isEmpty(stringExtra2)) {
                m2.e("MicroMsg.CardConsumeSuccessUI", "the mCardId is empty!", null);
                M6(0);
                finish();
                return;
            } else {
                m2.j("MicroMsg.CardConsumeSuccessUI", "the mCardId is " + this.f89342r, null);
                O6(true);
                j1.n().f345592b.g(new om1.c(this.f89342r, 20, "", ""));
                N6();
                this.f89347w = 4;
            }
        } else {
            m2.j("MicroMsg.CardConsumeSuccessUI", "SCENE_FROM_CONSUMED_CODE", null);
            this.f89342r = getIntent().getStringExtra("KEY_CARD_ID");
            if (!L6(getIntent().getStringExtra("KEY_CARD_CONSUMED_JSON"))) {
                m2.e("MicroMsg.CardConsumeSuccessUI", "the mCardId is empty!", null);
                M6(0);
                finish();
                return;
            }
            g gVar = this.f89341q;
            if (gVar != null && !x8.L0(gVar.f320868a) && (dsVar = ((o) this.f89341q.f320868a.get(0)).f320892a) != null) {
                stringExtra = dsVar.f397571p;
            }
            if (x8.K0(stringExtra)) {
                stringExtra = getIntent().getStringExtra("KEY_CARD_COLOR");
            }
            this.f89347w = getIntent().getIntExtra("key_stastic_scene", 0);
        }
        g0.INSTANCE.c(11324, "CardConsumeSuccessUI", 0, "", "", 0, Integer.valueOf(this.f89347w), "", 0, "");
        initView();
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        P6(stringExtra);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        j1.n().f345592b.s(r0.CTRL_INDEX, this);
        j1.n().f345592b.s(e.CTRL_INDEX, this);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.C;
        if (TextUtils.isEmpty(this.f89342r)) {
            g0.INSTANCE.c(13219, "CardConsumeSuccessUI", Integer.valueOf(this.f89346v), this.f89344t, this.f89343s, Long.valueOf(jCurrentTimeMillis));
        } else {
            g0.INSTANCE.c(13219, "CardConsumeSuccessUI", Integer.valueOf(this.f89346v), this.f89344t, this.f89342r, Long.valueOf(jCurrentTimeMillis));
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            m2.e("MicroMsg.CardConsumeSuccessUI", "onKeyDown finishUI", null);
            M6(0);
            finish();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.CardConsumeSuccessUI", "onSceneEnd, errType = " + i16 + " errCode = " + i17 + " scene cmd is " + n1Var.getType(), null);
        O6(false);
        if (i16 != 0 || i17 != 0) {
            if (!(n1Var instanceof om1.c) || this.f89346v != 1) {
                r.c(this, str);
                return;
            } else {
                M6(0);
                finish();
                return;
            }
        }
        if (n1Var instanceof om1.e) {
            om1.e eVar = (om1.e) n1Var;
            if (eVar.f320864g != 0) {
                m2.e("MicroMsg.CardConsumeSuccessUI", "shareNetscene.getRetCode() is " + eVar.f320864g, null);
                r.c(this, eVar.f320865h);
                e1.S(this, getString(R.string.ar9));
                return;
            }
            e1.S(this, getString(R.string.arc));
            setResult(-1);
            this.f89339o.setEnabled(false);
            a0.K();
            m2.j("MicroMsg.CardConsumeSuccessUI", "finish UI!", null);
            M6(-1);
            String str2 = eVar.f320863f;
            ShareCardInfo shareCardInfo = new ShareCardInfo();
            t.q(shareCardInfo, str2);
            a0.E(shareCardInfo);
            t0.Ra().b();
            finish();
            return;
        }
        if (n1Var instanceof om1.c) {
            om1.c cVar = (om1.c) n1Var;
            if (!TextUtils.isEmpty(cVar.f320851f) && L6(cVar.f320851f)) {
                m2.j("MicroMsg.CardConsumeSuccessUI", "consumed return json is valid, update ui", null);
                this.D.post(new i(this));
                return;
            }
            m2.e("MicroMsg.CardConsumeSuccessUI", "consumed return json is empty, finish ui!", null);
            if (this.f89346v == 1) {
                M6(0);
                finish();
                return;
            }
            N6();
            String string = cVar.f320852g;
            if (TextUtils.isEmpty(string)) {
                string = getString(R.string.ara);
            }
            e1.F(this, string, "", false, new j(this));
            if (x8.K0(cVar.f320852g)) {
                e1.S(this, getString(R.string.ara));
            } else {
                e1.S(this, cVar.f320852g);
            }
        }
    }
}
