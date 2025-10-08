package com.tencent.mm.plugin.topstory.ui.home;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelbiz.WXOpenBusinessView;
import com.tencent.mm.plugin.sns.ui.SnsEditText;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.xa;
import com.tencent.mm.ui.y9;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import wq4.kd;
import wq4.m20;
import wq4.oh5;

/* loaded from: classes9.dex */
public class TopStoryUploadUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final wu0.g E;
    public long A = 0;
    public boolean B = false;
    public r3 C = null;
    public final com.tencent.mm.pluginsdk.ui.span.x D = new i2(this);

    /* renamed from: e, reason: collision with root package name */
    public int f164934e;

    /* renamed from: f, reason: collision with root package name */
    public String f164935f;

    /* renamed from: g, reason: collision with root package name */
    public String f164936g;

    /* renamed from: h, reason: collision with root package name */
    public String f164937h;

    /* renamed from: i, reason: collision with root package name */
    public String f164938i;

    /* renamed from: m, reason: collision with root package name */
    public String f164939m;

    /* renamed from: n, reason: collision with root package name */
    public String f164940n;

    /* renamed from: o, reason: collision with root package name */
    public String f164941o;

    /* renamed from: p, reason: collision with root package name */
    public View f164942p;

    /* renamed from: q, reason: collision with root package name */
    public View f164943q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f164944r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f164945s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f164946t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f164947u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f164948v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f164949w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f164950x;

    /* renamed from: y, reason: collision with root package name */
    public SnsEditText f164951y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f164952z;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417282c = true;
        fVar.f417299t = false;
        fVar.f417294o = R.color.f36049t7;
        E = fVar.a();
    }

    public static void K6(TopStoryUploadUI topStoryUploadUI) {
        WeImageView weImageView;
        y9 y9Var = topStoryUploadUI.mController;
        if (y9Var != null) {
            String string = topStoryUploadUI.getResources().getString(R.string.f45784ce);
            if (y9Var.F == null || (weImageView = y9Var.f199222J) == null) {
                return;
            }
            weImageView.setContentDescription(string);
        }
    }

    public final void L6() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17080, 3, 2, this.f164936g);
        if (this.f164951y.getText().toString().length() > 0) {
            tw4.e1.l(this, R.string.f49144k15, 0, R.string.f46580zu, R.string.f46474wx, true, new k2(this), new a2(this), R.color.f35572fp);
        } else {
            M6(false);
        }
    }

    public final void M6(boolean z16) {
        if (z16) {
            rg0.j1.u().d().x(y2.USERINFO_TOP_STORY_LAST_ENTER_TAB_REC_INT, 110);
            rg0.j1.u().d().x(y2.USERINFO_TOP_STORY_HAS_HAOKAN_RESULT_INT, 1);
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            String str = this.f164936g;
            ((cs.c) i0Var).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
            WXOpenBusinessView.Resp resp = new WXOpenBusinessView.Resp();
            resp.extMsg = "";
            resp.errStr = "";
            resp.openId = mVarG.field_openId;
            resp.errCode = 0;
            resp.businessType = this.f164935f;
            Bundle bundle = new Bundle();
            resp.toBundle(bundle);
            bundle.putString("_openbusinessview_app_name", mVarG.field_appName);
            bundle.putString("_openbusinessview_package_name", mVarG.field_packageName);
            wu0.g gVar = o94.u.f317452a;
            o94.u.u(this, 54, bundle, "", new HashMap());
        } else {
            ((cs.s0) ((ds.r0) bv4.n0.c(ds.r0.class))).da(this.f164935f, "", this.f164936g, 0, "");
        }
        finish();
        this.B = true;
    }

    public final void N6() {
        int length = this.f164951y.getText().toString().length();
        if (length <= 0) {
            this.f164951y.setHint(R.string.f49143k14);
        } else {
            this.f164951y.setHint("");
        }
        if (length < 180) {
            this.f164947u.setVisibility(8);
            this.f164948v.setVisibility(8);
            return;
        }
        this.f164947u.setVisibility(0);
        this.f164948v.setVisibility(0);
        int color = length <= 200 ? getResources().getColor(R.color.a9a) : getResources().getColor(R.color.a2y);
        this.f164947u.setText("" + length);
        this.f164947u.setTextColor(color);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        L6();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d29;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("micromsg.topstory.TopStoryUploadUI", "onCreate", null);
        super.onCreate(bundle);
        setMMTitle(R.string.k19);
        addTextOptionMenu(0, getString(R.string.f46523ya), new j2(this), null, xa.YELLOW);
        setBackBtn(new b2(this));
        rg0.j1.d().a(2534, this);
        this.f164934e = getIntent().getIntExtra("KEY_TYPE", 0);
        this.f164935f = getIntent().getStringExtra("KEY_BIZTYPE");
        this.f164936g = getIntent().getStringExtra("KEY_APPID");
        this.f164939m = getIntent().getStringExtra("KEY_EXTINFO");
        this.f164937h = getIntent().getStringExtra("KEY_TITLE");
        getIntent().getStringExtra("KEY_DESC");
        this.f164938i = getIntent().getStringExtra("KEY_THUMBURL");
        this.f164940n = getIntent().getStringExtra("KEY_APPVERSION");
        this.f164941o = getIntent().getStringExtra("KEY_MEDIANAME");
        getIntent().getStringExtra("KEY_MEDIAHEADURL");
        com.tencent.mm.sdk.platformtools.m2.j("micromsg.topstory.TopStoryUploadUI", "onCreate, thumbUrl:%s", this.f164938i);
        this.f164942p = findViewById(R.id.ozb);
        this.f164945s = (TextView) findViewById(R.id.p0t);
        this.f164946t = (TextView) findViewById(R.id.oyj);
        this.f164951y = (SnsEditText) findViewById(R.id.c86);
        this.f164952z = (TextView) findViewById(R.id.hzs);
        this.f164947u = (TextView) findViewById(R.id.pnx);
        this.f164948v = (TextView) findViewById(R.id.f43871po0);
        this.f164943q = findViewById(R.id.a1l);
        this.f164944r = (ImageView) findViewById(R.id.a1k);
        this.f164949w = (TextView) findViewById(R.id.a1n);
        this.f164950x = (TextView) findViewById(R.id.a1i);
        com.tencent.mm.sdk.platformtools.m2.j("micromsg.topstory.TopStoryUploadUI", "onProcessBitmap type = " + this.f164934e + "\uff0c isfile exist = " + w6.k(this.f164938i), null);
        int i16 = this.f164934e;
        wu0.g gVar = E;
        if (i16 == 1) {
            View view = this.f164942p;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryUploadUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/topstory/ui/home/TopStoryUploadUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f164943q;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryUploadUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/topstory/ui/home/TopStoryUploadUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f164945s.setText(this.f164937h);
            this.f164946t.setText(this.f164941o);
            vu0.a.b().i(this.f164938i, this.f164944r, gVar, new d2(this));
        } else {
            View view3 = this.f164942p;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryUploadUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/topstory/ui/home/TopStoryUploadUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f164943q;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/topstory/ui/home/TopStoryUploadUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/topstory/ui/home/TopStoryUploadUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f164949w.setText(this.f164937h);
            this.f164950x.setText(this.f164941o);
            vu0.a.b().h(this.f164938i, this.f164944r, gVar);
        }
        this.f164952z.setText(String.format("<a href='%s'>%s</a>", "https://" + w9.a(R.string.fyi) + "/cgi-bin/recweb/clientjump?tag=colikefirstsight#wechat_redirect", getString(R.string.k17)));
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(this.f164952z, 1);
        ((w90.e) ((x90.u) bv4.n0.c(x90.u.class))).aa(this.D);
        N6();
        this.f164951y.addTextChangedListener(new e2(this));
        this.f164951y.setOnFocusChangeListener(new g2(this));
        this.mController.F.j().postDelayed(new h2(this), 150L);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17080, 6, 1, this.f164936g);
        if (r4.H(a3.e()).getBoolean("tophitory_show_init_dialog", false)) {
            return;
        }
        xa0.g0 g0Var = (xa0.g0) bv4.n0.c(xa0.g0.class);
        c2 c2Var = new c2(this);
        boolean zDa = ((wa0.h0) g0Var).da();
        ti4.j0 j0Var = ti4.k0.f364830a;
        if (!zDa) {
            j0Var.d(this, c2Var, getResources().getString(R.string.k1e));
        } else {
            j0Var.b(this, c2Var, getResources().getString(R.string.oau), getResources().getString(R.string.oat), true, "tophitory_show_init_dialog");
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("micromsg.topstory.TopStoryUploadUI", "onDestroy", null);
        super.onDestroy();
        r3 r3Var = this.C;
        if (r3Var != null) {
            r3Var.dismiss();
            this.C = null;
        }
        ((w90.e) ((x90.u) bv4.n0.c(x90.u.class))).ma(this.D);
        rg0.j1.d().s(2534, this);
        if (this.B) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17080, 3, 2, this.f164936g);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        r3 r3Var = this.C;
        if (r3Var != null) {
            r3Var.dismiss();
            this.C = null;
        }
        if (i16 == 0 && i17 == 0) {
            if (n1Var instanceof k94.g) {
                kd kdVar = ((m20) ((k94.g) n1Var).f287856e.f66621b.f66604a).BaseResponse;
                if (kdVar.f403044d == 0) {
                    M6(true);
                    return;
                }
                oh5 oh5Var = kdVar.f403045e;
                if (oh5Var == null || x8.K0(oh5Var.f406577d)) {
                    tw4.e1.r(this, getString(R.string.k18), getString(R.string.k16));
                } else {
                    tw4.e1.r(this, kdVar.f403045e.f406577d, getString(R.string.k16));
                }
            }
        } else if (x8.K0(str)) {
            tw4.e1.r(this, getString(R.string.k0_), getString(R.string.k16));
        } else {
            tw4.e1.r(this, str, getString(R.string.k16));
        }
        ql3.f.INSTANCE.idkeyStat(1032L, 2L, 1L, false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(q02.q.class);
    }
}
