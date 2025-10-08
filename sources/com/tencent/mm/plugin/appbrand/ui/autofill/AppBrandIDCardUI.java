package com.tencent.mm.plugin.appbrand.ui.autofill;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.appbrand.phonenumber.PhoneItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.LinkedList;
import lb1.o0;
import nc1.e0;
import nc1.f0;
import nc1.g0;
import nc1.j;
import nc1.m0;
import oq4.l;
import org.json.JSONArray;
import org.json.JSONException;
import rd5.t0;
import tw4.a;
import tw4.e1;
import wd1.c0;
import wq4.nb;
import wq4.xs5;
import wq4.ys5;
import z30.i;
import z31.p;

@a(3)
/* loaded from: classes8.dex */
public class AppBrandIDCardUI extends MMActivity {
    public static final /* synthetic */ int D = 0;
    public r3 A;
    public PhoneItem B;

    /* renamed from: e */
    public MMFragment f84305e;

    /* renamed from: f */
    public String f84306f;

    /* renamed from: g */
    public String f84307g;

    /* renamed from: h */
    public String f84308h;

    /* renamed from: i */
    public String f84309i;

    /* renamed from: m */
    public int f84310m;

    /* renamed from: n */
    public String f84311n;

    /* renamed from: o */
    public String f84312o;

    /* renamed from: p */
    public ys5 f84313p;

    /* renamed from: q */
    public nb f84314q;

    /* renamed from: r */
    public LinkedList f84315r;

    /* renamed from: s */
    public int f84316s;

    /* renamed from: t */
    public String f84317t;

    /* renamed from: u */
    public String f84318u;

    /* renamed from: v */
    public String f84319v;

    /* renamed from: w */
    public int f84320w;

    /* renamed from: y */
    public c0 f84322y;

    /* renamed from: z */
    public p f84323z;

    /* renamed from: x */
    public boolean f84321x = false;
    public final m0 C = new nc1.c0(this);

    public static void K6(AppBrandIDCardUI appBrandIDCardUI, String str) {
        appBrandIDCardUI.getClass();
        if (x8.K0(str)) {
            m2.e("MicroMsg.AppBrandIDCardUI", "url is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("forceHideShare", true);
        l.j(appBrandIDCardUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public final void L6() {
        c0 c0Var;
        if ((this.f84305e instanceof AppBrandIDCardVerifyPwdFrag) && this.f84320w == 0) {
            m2.j("MicroMsg.AppBrandIDCardUI", "switchToShowFragment", null);
            ((t0) t0.f344539d).B(new g0(this));
            return;
        }
        int i16 = this.f84320w;
        if ((i16 == 1 || i16 == 2) && (c0Var = this.f84322y) != null && c0Var.e()) {
            return;
        }
        finish();
    }

    public final void M6(int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21655, Integer.valueOf(this.f84310m), this.f84311n, Integer.valueOf(i16), this.f84312o);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        p pVar;
        r3 r3Var = this.A;
        if (r3Var != null && r3Var.isShowing()) {
            this.A.dismiss();
        }
        c0 c0Var = this.f84322y;
        if (c0Var != null && (pVar = this.f84323z) != null) {
            c0Var.c(pVar);
        }
        super.finish();
        int i16 = this.f84320w;
        if (i16 == 1 || i16 == 2) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public boolean noActionBar() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.AppBrandIDCardUI", "onActivityResult, requestcode: %d", Integer.valueOf(i16));
        if (i16 == 10000 || i16 == 10001) {
            p pVar = this.f84323z;
            if (pVar != null) {
                pVar.e((ArrayList) o0.f297233a.b());
            } else {
                m2.e("MicroMsg.AppBrandIDCardUI", "onActivityResult, AuthDialog is null", null);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        L6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        int identifier;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f84320w = extras.getInt("id_ui_theme", 0);
        }
        int i16 = this.f84320w;
        if (i16 == 1 || i16 == 2) {
            setTheme(R.style.m2);
        }
        super.onCreate(bundle);
        if (extras == null) {
            m2.e("MicroMsg.AppBrandIDCardUI", "bundle is null, return", null);
            finish();
            return;
        }
        this.f84306f = extras.getString("intent_appid", "");
        this.f84307g = extras.getString("wecoin_protocol_url", "");
        this.f84308h = extras.getString("wecoin_apply_info", "");
        this.f84309i = extras.getString("wecoin_apply_wording", "");
        this.f84310m = extras.getInt("wecoin_kv_scene_id", 1);
        this.f84311n = extras.getString("wecoin_kv_session_id", "");
        this.f84312o = extras.getString("wecoin_kv_cgi_session_id", "");
        this.f84319v = extras.getString("intent_app_name", "");
        if (x8.K0(this.f84306f)) {
            m2.e("MicroMsg.AppBrandIDCardUI", "appId is null, return", null);
            finish();
            return;
        }
        LinkedList linkedList = new LinkedList();
        try {
            String string = extras.getString("intent_category_id");
            m2.j("MicroMsg.AppBrandIDCardUI", "[processCategoryId] categoryIdStr:%s", string);
            JSONArray jSONArray = new JSONArray(string);
            for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                linkedList.add(Integer.valueOf(jSONArray.optInt(i17)));
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.AppBrandIDCardUI", e16, "", new Object[0]);
            linkedList = null;
        }
        this.f84315r = linkedList;
        if (x8.L0(linkedList) || this.f84315r.size() <= 0) {
            m2.e("MicroMsg.AppBrandIDCardUI", "categoryId is null, return", null);
            Intent intent = new Intent();
            intent.putExtra("intent_err_code", 40003);
            intent.putExtra("intent_err_msg", "category_id is null");
            setResult(1, intent);
            finish();
            return;
        }
        this.f84316s = extras.getInt("intent_auth_type", 1);
        getContentView().setBackgroundColor(getResources().getColor(R.color.a07));
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setId(R.id.xj);
        ((ViewGroup) getContentView()).addView(frameLayout, layoutParams);
        setBackBtn(new e0(this));
        r3 r3VarP = e1.P(this, getString(R.string.yv), getString(R.string.ggc), true, true, new f0(this));
        this.A = r3VarP;
        r3VarP.show();
        int i18 = this.f84320w;
        if (i18 == 1 || i18 == 2) {
            oj.h0(getWindow());
            getContentView().setBackgroundColor(0);
            getContentView().findViewById(R.id.xj).setBackgroundColor(0);
            this.f84322y = new c0(getContext(), null);
            ViewGroup viewGroup = (ViewGroup) getWindow().getDecorView();
            View childAt = viewGroup.getChildAt(0);
            if ((childAt instanceof ViewGroup) && this.f84321x) {
                if (!(childAt instanceof FrameLayout)) {
                    FrameLayout frameLayout2 = new FrameLayout(childAt.getContext());
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    AppCompatActivity context = getContext();
                    int iL = oj.l(context);
                    layoutParams2.bottomMargin = (!(iL > 0 && iL != oj.p(context)) || (identifier = Resources.getSystem().getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID)) <= 0) ? 0 : Resources.getSystem().getDimensionPixelSize(identifier);
                    viewGroup.addView(frameLayout2, layoutParams2);
                    childAt = frameLayout2;
                }
                m2.j("MicroMsg.AppBrandIDCardUI", "find sub viewgroup in decorview", null);
                childAt.setFitsSystemWindows(false);
                try {
                    ((ViewGroup) childAt).addView(this.f84322y);
                } catch (Exception e17) {
                    m2.s("MicroMsg.AppBrandIDCardUI", "add view to decorSubView error", e17);
                    ((ViewGroup) getContentView()).addView(this.f84322y);
                }
            } else {
                m2.j("MicroMsg.AppBrandIDCardUI", "can't find sub viewgroup in decorview, request overlay: %b", Boolean.valueOf(this.f84321x));
                ((ViewGroup) getContentView()).addView(this.f84322y);
            }
        }
        nc1.c0 c0Var = (nc1.c0) this.C;
        c0Var.getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xs5();
        lVar.f66575b = new ys5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/userdata/showauthorizeuserid";
        lVar.f66577d = 1774;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        xs5 xs5Var = (xs5) oVarA.f66620a.f66594a;
        AppBrandIDCardUI appBrandIDCardUI = c0Var.f309813a;
        xs5Var.f414617d = appBrandIDCardUI.f84306f;
        xs5Var.f414618e = appBrandIDCardUI.f84315r;
        xs5Var.f414619f = appBrandIDCardUI.f84316s;
        ((i) ((x) n0.c(x.class))).da(oVarA, new j(c0Var), appBrandIDCardUI.theCreate());
        if (isSupportNavigationSwipeBack()) {
            getSwipeBackLayout().setEnableGesture(false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        int i16 = this.f84320w;
        if (i16 == 1 || i16 == 2) {
            setTheme(R.style.m2);
        }
        try {
            getWindow().requestFeature(10);
            this.f84321x = true;
        } catch (Throwable th6) {
            m2.s("MicroMsg.AppBrandIDCardUI", "request overlay failed", th6);
            this.f84321x = false;
        }
        getWindow().getDecorView().setFitsSystemWindows(true);
        supportRequestWindowFeature(10);
        supportRequestWindowFeature(1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        L6();
    }
}
