package com.tencent.mm.plugin.collect.reward.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.mm.wallet_core.ui.WcPayBannerView;
import hu0.x1;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import nt0.w1;
import pb0.p3;
import q51.t1;
import rg0.j1;
import vr.b2;
import wq4.fl4;

/* loaded from: classes10.dex */
public class QrRewardMainUI extends QrRewardBaseUI implements i7 {
    public static final /* synthetic */ int K = 0;
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public String f90813J;

    /* renamed from: f */
    public RelativeLayout f90815f;

    /* renamed from: g */
    public Button f90816g;

    /* renamed from: h */
    public ViewGroup f90817h;

    /* renamed from: i */
    public ViewGroup f90818i;

    /* renamed from: m */
    public RelativeLayout f90819m;

    /* renamed from: n */
    public CdnImageView f90820n;

    /* renamed from: o */
    public ImageView f90821o;

    /* renamed from: p */
    public ImageView f90822p;

    /* renamed from: q */
    public MMEditText f90823q;

    /* renamed from: r */
    public TextView f90824r;

    /* renamed from: s */
    public TextView f90825s;

    /* renamed from: t */
    public TextView f90826t;

    /* renamed from: u */
    public TextView f90827u;

    /* renamed from: v */
    public ScrollView f90828v;

    /* renamed from: w */
    public WcPayBannerView f90829w;

    /* renamed from: x */
    public fl4 f90830x;

    /* renamed from: z */
    public String f90832z;

    /* renamed from: e */
    public final int f90814e = is4.a.b(getContext(), 200);

    /* renamed from: y */
    public boolean f90831y = false;

    public static void L6(QrRewardMainUI qrRewardMainUI, boolean z16) throws ClassNotFoundException {
        qrRewardMainUI.getClass();
        m2.j("MicroMsg.QrRewardMainUI", "goto set money", null);
        Intent intent = new Intent(qrRewardMainUI.getContext(), (Class<?>) QrRewardSetMoneyUI.class);
        intent.putExtra("key_first_flag", z16);
        if (!x8.K0(qrRewardMainUI.C)) {
            intent.putExtra("key_desc_word", qrRewardMainUI.C);
        }
        fl4 fl4Var = qrRewardMainUI.f90830x;
        if (fl4Var != null) {
            try {
                intent.putExtra("key_notice_item", Base64.encodeToString(fl4Var.toByteArray(), 2));
            } catch (IOException e16) {
                m2.n("MicroMsg.QrRewardMainUI", e16, "", new Object[0]);
            }
        }
        qrRewardMainUI.startActivityForResult(intent, 1);
    }

    public final boolean M6() {
        return x8.K0(this.B);
    }

    public final void N6(String str, String str2, boolean z16) {
        String str3 = this.f90832z;
        boolean z17 = str3 != null && str3.equals(str);
        boolean zD = gp1.c.c().d();
        m2.j("MicroMsg.QrRewardMainUI", "do download photo: %s, same url: %s, pic exist: %s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(zD));
        if (!z16 && z17 && zD) {
            return;
        }
        gp1.c cVarC = gp1.c.c();
        p pVar = new p(this);
        cVarC.getClass();
        m2.j("MicroMsg.QrRewardCdnDownloadHelper", "downloadImage. imageId:%s", str);
        z7 z7VarA = z7.a(gp1.c.b());
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_QrRewardCdnDownloadHelper";
        lVar.f214948e = false;
        lVar.f214949f = cVarC;
        lVar.field_fullpath = gp1.c.b() + cVarC.a();
        boolean z18 = x8.f182599a;
        String strB = x1.b("QrRewardImg", System.currentTimeMillis(), w1.h().h1(), "");
        lVar.field_mediaId = strB != null ? strB : "";
        lVar.field_fileId = str;
        lVar.field_aesKey = str2;
        lVar.field_fileType = 5;
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 0;
        lVar.field_bzScene = 0;
        if (cVarC.f255136d == null) {
            cVarC.f255136d = new HashMap();
        }
        ((HashMap) cVarC.f255136d).put(lVar.field_mediaId, pVar);
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(lVar)) {
            return;
        }
        m2.e("MicroMsg.QrRewardCdnDownloadHelper", "ljd: cdntra addSendTask failed. imageId:%s", str);
    }

    public final void O6() {
        m2.j("MicroMsg.QrRewardMainUI", "do set photo word", null);
        fp1.j jVar = new fp1.j(this.B);
        jVar.f232562g = new WeakReference(this);
        doSceneProgress(jVar, true);
    }

    public final void P6() {
        int iRound = Math.round(this.f90814e * ((this.G * 1.0f) / this.F));
        if (iRound <= 0) {
            iRound = 248;
        }
        ViewGroup.LayoutParams layoutParams = this.f90822p.getLayoutParams();
        layoutParams.width = iRound;
        layoutParams.height = iRound;
        this.f90822p.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.f90821o.getLayoutParams();
        layoutParams2.width = iRound;
        layoutParams2.height = iRound;
        this.f90821o.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.f90823q.getLayoutParams();
        int i16 = iRound - 30;
        layoutParams3.width = i16;
        layoutParams3.height = i16;
        this.f90823q.setLayoutParams(layoutParams3);
        this.f90823q.setTextSize(0, (iRound * 2) / 3);
        this.f90818i.requestLayout();
        if (x8.K0(this.C)) {
            this.f90824r.setText("");
        } else {
            TextView textView = this.f90824r;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String string = getString(R.string.hpj, this.C);
            float textSize = this.f90824r.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, string, textSize));
        }
        R6(M6());
    }

    public final void Q6() {
        if (M6()) {
            return;
        }
        MMEditText mMEditText = this.f90823q;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = getContext();
        String str = this.B;
        float textSize = this.f90823q.getTextSize();
        ((w90.e) xVar).getClass();
        mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        this.f90823q.setSelection(this.B.length());
    }

    public final void R6(boolean z16) {
        m2.j("MicroMsg.QrRewardMainUI", "switch mode: %s", Boolean.valueOf(z16));
        if (!z16) {
            this.f90821o.setVisibility(4);
            this.f90823q.setVisibility(0);
            return;
        }
        this.f90821o.setVisibility(0);
        this.f90823q.setVisibility(4);
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        ImageView imageView = this.f90821o;
        String str = this.f90813J;
        ((com.tencent.mm.feature.avatar.w) zVar).getClass();
        com.tencent.mm.pluginsdk.ui.u.b(imageView, str, 0.03f, true);
    }

    public final void S6() {
        if (x8.K0(this.D)) {
            this.f90826t.setVisibility(8);
            return;
        }
        this.f90826t.setClickable(true);
        this.f90826t.setOnTouchListener(new w0(this));
        d7 d7Var = new d7(2, new q(this));
        SpannableString spannableString = new SpannableString(this.D);
        spannableString.setSpan(d7Var, 0, spannableString.length(), 18);
        this.f90826t.setText(spannableString);
        this.f90826t.setVisibility(0);
    }

    public final void T6() throws Throwable {
        boolean zK0 = x8.K0(this.A);
        int i16 = this.f90814e;
        if (!zK0) {
            this.f90820n.b(this.A, i16, i16, -1);
            this.f90819m.setVisibility(0);
            return;
        }
        if (!gp1.c.c().d()) {
            this.f90819m.setVisibility(4);
            return;
        }
        CdnImageView cdnImageView = this.f90820n;
        gp1.c cVarC = gp1.c.c();
        cVarC.getClass();
        cdnImageView.b(gp1.c.b() + cVarC.a(), i16, i16, -1);
        this.f90819m.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cbl;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Throwable {
        this.f90815f = (RelativeLayout) findViewById(R.id.m7q);
        this.f90816g = (Button) findViewById(R.id.lg6);
        this.f90817h = (ViewGroup) findViewById(R.id.lg5);
        this.f90818i = (ViewGroup) findViewById(R.id.lg4);
        this.f90820n = (CdnImageView) findViewById(R.id.lfz);
        this.f90824r = (TextView) findViewById(R.id.lg3);
        this.f90821o = (ImageView) findViewById(R.id.lfy);
        this.f90822p = (ImageView) findViewById(R.id.lfx);
        this.f90819m = (RelativeLayout) findViewById(R.id.lg0);
        this.f90823q = (MMEditText) findViewById(R.id.lg1);
        this.f90825s = (TextView) findViewById(R.id.lg8);
        this.f90827u = (TextView) findViewById(R.id.lga);
        this.f90826t = (TextView) findViewById(R.id.lfw);
        WcPayBannerView wcPayBannerView = (WcPayBannerView) findViewById(R.id.pga);
        this.f90829w = wcPayBannerView;
        wcPayBannerView.a();
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        ImageView imageView = this.f90821o;
        String str = this.f90813J;
        ((com.tencent.mm.feature.avatar.w) zVar).getClass();
        com.tencent.mm.pluginsdk.ui.u.b(imageView, str, 0.03f, true);
        try {
            MMEditText mMEditText = this.f90823q;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = getContext();
            String str2 = this.B;
            float textSize = this.f90823q.getTextSize();
            ((w90.e) xVar).getClass();
            mMEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize));
            this.f90823q.setSelection(this.B.length());
        } catch (Exception e16) {
            m2.n("MicroMsg.QrRewardMainUI", e16, "", new Object[0]);
        }
        this.f90823q.addTextChangedListener(new u(this));
        this.f90823q.setOnEditorActionListener(new v(this));
        this.f90822p.setContentDescription(getString(R.string.hov));
        this.f90822p.setOnClickListener(new w(this));
        this.f90825s.setClickable(true);
        this.f90825s.setOnTouchListener(new w0(this));
        d7 d7Var = new d7(2, new z(this));
        SpannableString spannableString = new SpannableString(getString(R.string.hp8));
        spannableString.setSpan(d7Var, 0, spannableString.length(), 18);
        this.f90825s.setText(spannableString);
        this.f90827u.setClickable(true);
        this.f90827u.setOnTouchListener(new w0(this));
        d7 d7Var2 = new d7(2, new a0(this));
        SpannableString spannableString2 = new SpannableString(getString(R.string.hph));
        spannableString2.setSpan(d7Var2, 0, spannableString2.length(), 18);
        this.f90827u.setText(spannableString2);
        T6();
        P6();
        Q6();
        S6();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needExecuteBackListener() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws Throwable {
        if (i16 != 1) {
            super.onActivityResult(i16, i17, intent);
            return;
        }
        if (i17 == -1) {
            this.C = intent.getStringExtra("key_desc");
            this.F = intent.getIntExtra("key_photo_width", 900);
            this.G = intent.getIntExtra("key_icon_width", t1.CTRL_INDEX);
            boolean booleanExtra = intent.getBooleanExtra("key_return_from_first", true);
            m2.j("MicroMsg.QrRewardMainUI", "return from first: %s", Boolean.valueOf(booleanExtra));
            if (booleanExtra) {
                this.f90818i.setVisibility(0);
                this.f90817h.setVisibility(8);
            }
            this.I = true;
            P6();
            String stringExtra = intent.getStringExtra("key_photo_url");
            String stringExtra2 = intent.getStringExtra("key_photo_aeskey");
            String stringExtra3 = intent.getStringExtra("key_photo_url_v2");
            this.A = stringExtra3;
            if (x8.K0(stringExtra3)) {
                N6(stringExtra, stringExtra2, true);
            } else {
                T6();
            }
            this.f90832z = stringExtra;
        }
    }

    @Override // com.tencent.mm.plugin.collect.reward.ui.QrRewardBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        if (attributes.screenBrightness < 0.85f) {
            attributes.screenBrightness = 0.85f;
            getWindow().setAttributes(attributes);
        }
        addSceneEndListener(1323);
        addSceneEndListener(1649);
        this.F = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_PHOTO_WIDTH_INT_SYNC, 900)).intValue();
        this.G = ((Integer) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_ICON_WIDTH_INT_SYNC, Integer.valueOf(t1.CTRL_INDEX))).intValue();
        this.C = (String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_DESC_STRING_SYNC, "");
        this.B = (String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_WORD_STRING_SYNC, "");
        this.D = (String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_BOTTOM_STR_STRING_SYNC, "");
        this.E = (String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_BOTTOM_URL_STRING_SYNC, "");
        this.f90832z = (String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_LAST_PHOTO_URL_STRING_SYNC, "");
        this.A = (String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_LAST_PHOTO_URL_V2_STRING_SYNC, "");
        if (!x8.K0((String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_AMT_LIST_STRING_SYNC, ""))) {
            this.I = true;
        }
        this.f90813J = w1.s();
        setMMTitle(R.string.hp3);
        initView();
        boolean z16 = gp1.c.c().d() && this.I;
        m2.j("MicroMsg.QrRewardMainUI", "do get code: %s", Boolean.valueOf(z16));
        fp1.d dVar = new fp1.d(z16);
        dVar.f232562g = new WeakReference(this);
        if (z16) {
            doSceneProgress(dVar, false);
        } else {
            doSceneProgress(dVar, true);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        removeSceneEndListener(1323);
        removeSceneEndListener(1649);
        gp1.c cVarC = gp1.c.c();
        Map map = cVarC.f255136d;
        if (map != null) {
            m2.j("MicroMsg.QrRewardCdnDownloadHelper", "callback size: %s", Integer.valueOf(((HashMap) map).size()));
            ((HashMap) cVarC.f255136d).clear();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onKeyboardStateChanged() {
        super.onKeyboardStateChanged();
        m2.j("MicroMsg.QrRewardMainUI", "key board changed: %s", Integer.valueOf(keyboardState()));
        if (keyboardState() == 2) {
            this.B = this.f90823q.getText().toString();
            O6();
            if (x8.K0(this.B)) {
                R6(true);
            }
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        ((a15.c0) ((b2) bv4.n0.c(b2.class))).fa(getContext(), this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((a15.c0) ((b2) bv4.n0.c(b2.class))).aa(getContext(), this);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) throws ClassNotFoundException {
        if (n1Var instanceof fp1.d) {
            fp1.d dVar = (fp1.d) n1Var;
            dVar.N(new d0(this, dVar));
            dVar.M(new c0(this, dVar));
            if (dVar.f232563h) {
                m2.e("MicroMsg.QrRewardMainUI", "net error: %s", dVar);
                if (!dVar.f232568p) {
                    L6(this, false);
                }
            }
            return true;
        }
        if (n1Var instanceof fp1.j) {
            fp1.j jVar = (fp1.j) n1Var;
            jVar.N(new l(this, jVar));
            jVar.M(new k(this, jVar));
            if (jVar.f232563h) {
                m2.e("MicroMsg.QrRewardMainUI", "net error: %s", jVar);
                this.B = (String) j1.u().d().m(y2.USERINFO_WALLET_QR_REWARD_WORD_STRING_SYNC, "");
                R6(M6());
                this.f90823q.setText("");
                Q6();
            }
            this.f90823q.clearFocus();
            this.f90823q.setCursorVisible(false);
        }
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        m2.j("MicroMsg.QrRewardMainUI", "onScreenShot", null);
        ((p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).aa("client_qr_reward_page", null, 0);
    }
}
