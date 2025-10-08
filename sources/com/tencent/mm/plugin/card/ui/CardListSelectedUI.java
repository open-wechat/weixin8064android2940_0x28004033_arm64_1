package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelbiz.ChooseCardFromWXCardPackage;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class CardListSelectedUI extends MMActivity implements com.tencent.mm.modelbase.u0, fm1.a0 {
    public static final /* synthetic */ int L = 0;
    public int A;
    public String B;
    public String C;
    public String D;
    public int E;
    public String F;
    public String H;
    public gm1.a K;

    /* renamed from: f, reason: collision with root package name */
    public ListView f89498f;

    /* renamed from: g, reason: collision with root package name */
    public View f89499g;

    /* renamed from: h, reason: collision with root package name */
    public RelativeLayout f89500h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f89501i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f89502m;

    /* renamed from: n, reason: collision with root package name */
    public BaseAdapter f89503n;

    /* renamed from: u, reason: collision with root package name */
    public boolean f89510u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f89511v;

    /* renamed from: w, reason: collision with root package name */
    public String f89512w;

    /* renamed from: x, reason: collision with root package name */
    public int f89513x;

    /* renamed from: y, reason: collision with root package name */
    public String f89514y;

    /* renamed from: z, reason: collision with root package name */
    public String f89515z;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f89497e = null;

    /* renamed from: o, reason: collision with root package name */
    public boolean f89504o = false;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f89505p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f89506q = new HashMap();

    /* renamed from: r, reason: collision with root package name */
    public boolean f89507r = true;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f89508s = null;

    /* renamed from: t, reason: collision with root package name */
    public boolean f89509t = false;
    public String G = "";
    public boolean I = false;

    /* renamed from: J, reason: collision with root package name */
    public int f89496J = 0;

    public final void K6() {
        if (this.f89509t) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardListSelectedUI", "doNetSceneGetShareCardsLayout, isDoingGetData is true", null);
            return;
        }
        if (this.f89508s == null) {
            this.f89510u = false;
            this.f89511v = false;
        }
        rg0.j1.n().f345592b.a(e41.n.CTRL_INDEX, this);
        rg0.j1.n().f345592b.g(new gm1.q0(this.f89512w, this.f89513x, this.f89514y, this.f89515z, this.A, this.B, this.C, this.D, this.f89508s));
        L6(true);
        this.f89509t = true;
        if (this.E == 1) {
            this.f89504o = true;
        }
    }

    public void L6(boolean z16) {
        if (z16) {
            this.f89497e = com.tencent.mm.ui.widget.dialog.r3.g(this, getString(R.string.ggc), false, 0, null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f89497e;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.f89497e.dismiss();
        this.f89497e = null;
    }

    public final void M6(int i16, String str) {
        if (this.f89496J != 8) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardListSelectedUI", "setResultToSDK need MM_CARD_ITEM_FROM_SCENE_OPENAPI scene, the fromscene is " + this.f89496J, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_wxapi_choose_card_from_wx_card_list", str);
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str2 = this.f89512w;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str2);
        ChooseCardFromWXCardPackage.Resp resp = new ChooseCardFromWXCardPackage.Resp(bundle);
        if (mVarG != null) {
            resp.openId = mVarG.field_openId;
        }
        String str3 = this.H;
        resp.transaction = str3;
        Object[] objArr = new Object[4];
        objArr[0] = this.f89512w;
        objArr[1] = mVarG == null ? "null appinfo" : mVarG.field_appName;
        objArr[2] = mVarG != null ? mVarG.field_openId : "null appinfo";
        objArr[3] = str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "setResultToSDK, appid : %s, appname : %s, openid : %s, transcation : %s", objArr);
        resp.toBundle(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "setResultToSDK result:" + i16, null);
        if (i16 == -1) {
            resp.errCode = 0;
        } else {
            resp.errCode = -2;
        }
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = this.G;
        args.bundle = bundle;
        args.flags = 268435456;
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
        MMessageActV2.send(com.tencent.mm.sdk.platformtools.a3.f181960a, args);
    }

    @Override // fm1.a0
    public void N2(String str, fm1.b0 b0Var, String str2) {
        L6(false);
        if (!TextUtils.isEmpty(str) && !str.equals(this.K.f254369j)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardListSelectedUI", "onMarkFail(), the mark card id is diff from current id!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "onMarkFail()", null);
        if (TextUtils.isEmpty(str2)) {
            str2 = getString(R.string.atz);
        }
        um1.r.c(this, str2);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44440ql;
    }

    @Override // fm1.a0
    public void i4(String str, fm1.b0 b0Var) {
        HashMap map;
        int i16 = 0;
        L6(false);
        if (!TextUtils.isEmpty(str) && !str.equals(this.K.f254369j)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardListSelectedUI", "onMarkSuccess(), the mark card id is diff from current id!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "onMarkSuccess()", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "markSucc:" + b0Var.f231646b + " markCardId: " + b0Var.f231647c, null);
        if (b0Var.f231646b != 1) {
            um1.r.c(this, getString(R.string.f46778au0));
            return;
        }
        if (TextUtils.isEmpty(b0Var.f231647c) || str.equals(b0Var.f231647c)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "markCardId is same as now id!", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "markCardId is diff as now id!", null);
            int i17 = 0;
            while (true) {
                LinkedList linkedList = this.f89505p;
                if (i17 >= linkedList.size()) {
                    break;
                }
                if (((gm1.a) linkedList.get(i17)).f254369j == b0Var.f231647c) {
                    while (true) {
                        int size = linkedList.size();
                        map = this.f89506q;
                        if (i16 >= size) {
                            break;
                        }
                        map.put(Integer.valueOf(i16), Boolean.FALSE);
                        i16++;
                    }
                    map.put(Integer.valueOf(i17), Boolean.TRUE);
                } else {
                    i17++;
                }
            }
        }
        x();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        if (this.I) {
            setMMTitle(R.string.atu);
            setMMSubTitle(R.string.ats);
        } else {
            setMMTitle(R.string.att);
        }
        setBackBtn(new u2(this));
        if (!this.I) {
            addTextOptionMenu(0, getString(R.string.f46412v5), new v2(this));
            enableOptionMenu(false);
        }
        this.f89498f = (ListView) findViewById(R.id.bae);
        if (this.I) {
            this.f89503n = new b3(this);
        } else {
            this.f89503n = new a3(this);
        }
        this.f89498f.setAdapter((ListAdapter) this.f89503n);
        this.f89498f.setOnItemClickListener(new w2(this));
        this.f89498f.setOnScrollListener(new x2(this));
        this.f89499g = findViewById(R.id.cho);
        TextView textView = (TextView) findViewById(R.id.kby);
        if (this.I) {
            textView.setText(getString(R.string.aur));
        }
        this.f89500h = (RelativeLayout) findViewById(R.id.hfi);
        this.f89501i = (TextView) findViewById(R.id.hfz);
        this.f89502m = (TextView) findViewById(R.id.hfu);
        if (!this.I) {
            this.f89500h.setVisibility(8);
            return;
        }
        this.f89500h.setVisibility(0);
        this.f89501i.setOnClickListener(new y2(this));
        this.f89502m.setOnClickListener(new z2(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        fm1.c0 c0VarSa = gm1.t0.sa();
        if (c0VarSa.f231655d == null) {
            c0VarSa.f231655d = new ArrayList();
        }
        ((ArrayList) c0VarSa.f231655d).add(new WeakReference(this));
        Intent intent = getIntent();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "initData()", null);
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardListSelectedUI", "doGetCardList()  intent == null", null);
            setResult(1);
            M6(1, "");
            finish();
        } else {
            this.f89496J = intent.getIntExtra("key_from_scene", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "mFromScene:" + this.f89496J, null);
            this.f89512w = intent.getStringExtra(ConstantsKinda.INTENT_LITEAPP_APPID);
            this.f89513x = intent.getIntExtra("shop_id", 0);
            this.f89514y = intent.getStringExtra("sign_type");
            this.f89515z = intent.getStringExtra("card_sign");
            this.A = intent.getIntExtra("time_stamp", 0);
            this.B = intent.getStringExtra("nonce_str");
            this.C = intent.getStringExtra("card_tp_id");
            this.D = intent.getStringExtra("card_type");
            this.E = intent.getIntExtra("can_multi_select", 0);
            this.G = intent.getStringExtra("key_package_name");
            this.H = intent.getStringExtra("key_transaction");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "app_id:" + this.f89512w + " shop_id:" + this.f89513x + " sign_type:" + this.f89514y + " time_stamp:" + this.A, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardListSelectedUI", "nonce_str:" + this.B + " card_tp_id:" + this.C + " card_type:" + this.D + " canMultiSelect:" + this.E + " packateName:" + this.G, null);
            if ("INVOICE".equalsIgnoreCase(this.D)) {
                this.I = true;
            }
            if (TextUtils.isEmpty(this.f89512w)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardListSelectedUI", "doGetCardList()  app_id is nulls", null);
                setResult(1);
                M6(1, "app_id  or card_sign is empty!");
                finish();
            }
        }
        K6();
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        gm1.t0.sa().f(this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            setResult(0);
            M6(0, "");
            finish();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r10, int r11, java.lang.String r12, com.tencent.mm.modelbase.n1 r13) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.card.ui.CardListSelectedUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // fm1.a0
    public void q3(String str, fm1.b0 b0Var) {
    }

    public final void x() {
        Intent intent = new Intent();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            LinkedList linkedList = this.f89505p;
            if (i16 >= linkedList.size()) {
                break;
            }
            Boolean bool = (Boolean) this.f89506q.get(Integer.valueOf(i16));
            if (bool != null && bool.booleanValue()) {
                arrayList.add((gm1.a) linkedList.get(i16));
            }
            i16++;
        }
        StringBuilder sb6 = new StringBuilder("[");
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            if (i17 != 0) {
                sb6.append(",");
            }
            gm1.a aVar = (gm1.a) arrayList.get(i17);
            sb6.append("{\"card_id\":");
            sb6.append("\"" + aVar.f254360a + "\"");
            sb6.append(",\"encrypt_code\":");
            sb6.append("\"" + aVar.f254366g + "\"");
            if (this.I) {
                sb6.append(",\"app_id\":");
                sb6.append("\"" + aVar.f254368i + "\"");
            }
            sb6.append("}");
        }
        sb6.append("]");
        String string = sb6.toString();
        if (this.I) {
            intent.putExtra("choose_invoice_info", string);
        } else {
            intent.putExtra("choose_card_info", string);
        }
        setResult(-1, intent);
        M6(-1, string);
        finish();
    }
}
