package com.tencent.mm.plugin.fingerprint.ui;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.lite.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.dialog.h2;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import com.tencent.mm.wallet_core.ui.b2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import cq2.m0;
import dq2.o;
import fq2.b;
import fq2.c;
import fq2.d;
import gq2.e;
import gq2.f;
import gq2.i;
import gq2.j;
import gq2.k;
import gq2.l;
import gq2.m;
import gq2.q;
import gq2.r;
import gq2.s;
import i14.n;
import i40.g0;
import jf4.e0;
import mq4.p;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rf4.x1;
import rg0.j1;
import tw4.a;
import tw4.e1;

@a(7)
/* loaded from: classes10.dex */
public class FingerPrintAuthTransparentUI extends WalletBaseUI implements b {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f128798t = 0;

    /* renamed from: g, reason: collision with root package name */
    public Dialog f128801g;

    /* renamed from: m, reason: collision with root package name */
    public Animation f128804m;

    /* renamed from: e, reason: collision with root package name */
    public View f128799e = null;

    /* renamed from: f, reason: collision with root package name */
    public h2 f128800f = null;

    /* renamed from: h, reason: collision with root package name */
    public d f128802h = null;

    /* renamed from: i, reason: collision with root package name */
    public int f128803i = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f128805n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f128806o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f128807p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f128808q = false;

    /* renamed from: r, reason: collision with root package name */
    public String f128809r = "verifyFail";

    /* renamed from: s, reason: collision with root package name */
    public final c f128810s = new k(this);

    public static void L6(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) throws Resources.NotFoundException {
        fingerPrintAuthTransparentUI.getClass();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        if (iCurrentTimeMillis - fingerPrintAuthTransparentUI.f128805n > 1) {
            fingerPrintAuthTransparentUI.f128805n = iCurrentTimeMillis;
            ((TextView) fingerPrintAuthTransparentUI.f128799e.findViewById(R.id.o_w)).setVisibility(8);
            TextView textView = (TextView) fingerPrintAuthTransparentUI.f128799e.findViewById(R.id.dho);
            textView.setVisibility(4);
            if (fingerPrintAuthTransparentUI.f128804m == null) {
                fingerPrintAuthTransparentUI.f128804m = AnimationUtils.loadAnimation(fingerPrintAuthTransparentUI.getContext(), R.anim.f34638bk);
            }
            textView.startAnimation(fingerPrintAuthTransparentUI.f128804m);
            x3.i(new m(fingerPrintAuthTransparentUI, textView), fingerPrintAuthTransparentUI.f128804m.getDuration());
        }
    }

    public static void M6(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI, boolean z16) {
        n.i(2, fingerPrintAuthTransparentUI.f128806o);
        if (z16) {
            n.g(10, -1000223, -1, "user permanent cancelled");
            m2.j("MicroMsg.FingerPrintAuthTransparentUI", "hy: user cancelled and checked as not show anymore", null);
            j1.i();
            j1.u().d().x(y2.USERINFO_FINGER_PRINT_SHOW_OPEN_GUIDE_IN_TRANSPARENT_NEW_BOOLEAN_SYNC, Boolean.TRUE);
        } else {
            m2.j("MicroMsg.FingerPrintAuthTransparentUI", "hy: user cancelled but will show again", null);
            n.g(1, -1000223, -1, "user cancelled");
        }
        fingerPrintAuthTransparentUI.finish();
    }

    public static void N6(FingerPrintAuthTransparentUI fingerPrintAuthTransparentUI) {
        fingerPrintAuthTransparentUI.getClass();
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "showIdentifyUI!", null);
        View viewInflate = LayoutInflater.from(fingerPrintAuthTransparentUI).inflate(R.layout.bae, (ViewGroup) null);
        fingerPrintAuthTransparentUI.f128799e = viewInflate;
        ViewParent parent = viewInflate.getParent();
        ViewGroup viewGroup = parent != null ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ((ImageView) fingerPrintAuthTransparentUI.f128799e.findViewById(R.id.g5r)).setOnClickListener(new gq2.c(fingerPrintAuthTransparentUI));
        h2 h2Var = fingerPrintAuthTransparentUI.f128800f;
        if (h2Var != null && h2Var.isShowing()) {
            fingerPrintAuthTransparentUI.f128800f.dismiss();
            fingerPrintAuthTransparentUI.f128800f = null;
        }
        h2 h2Var2 = new h2(fingerPrintAuthTransparentUI, R.style.f50317wg);
        fingerPrintAuthTransparentUI.f128800f = h2Var2;
        h2Var2.setContentView(fingerPrintAuthTransparentUI.f128799e);
        fingerPrintAuthTransparentUI.f128800f.setCanceledOnTouchOutside(false);
        fingerPrintAuthTransparentUI.f128800f.setCancelable(true);
        fingerPrintAuthTransparentUI.f128800f.show();
        fingerPrintAuthTransparentUI.f128800f.setOnCancelListener(new gq2.d(fingerPrintAuthTransparentUI));
        e1.a(fingerPrintAuthTransparentUI, fingerPrintAuthTransparentUI.f128800f);
    }

    public final void O6() {
        n.i(3, this.f128806o);
        Intent intent = getIntent();
        this.f128802h.b(this, new s(this), intent != null ? intent.getStringExtra("key_pwd1") : "");
        R6(true);
        h2 h2Var = this.f128800f;
        if (h2Var == null || !h2Var.isShowing()) {
            return;
        }
        this.f128800f.dismiss();
    }

    public final void P6() {
        this.f128809r = "cgiFail";
        this.f128802h.c(this, "" + this.f128803i, 2);
    }

    public final void Q6() {
        this.f128802h.a(getContext(), new l(this));
    }

    public void R6(boolean z16) {
        if (z16) {
            this.f128801g = b2.h(this, false, null);
            return;
        }
        Dialog dialog = this.f128801g;
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        this.f128801g.dismiss();
        this.f128801g = null;
    }

    public final void S6(int i16, String str) {
        if (TextUtils.isEmpty(str)) {
            str = getString(i16);
        }
        e1.D(this, str, "", getString(R.string.kmf), false, new f(this));
    }

    public final void T6() {
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "hy: user cancelled", null);
        ((fq2.a) j1.s(fq2.a.class)).userCancel();
    }

    @Override // fq2.b
    public void e(int i16, String str) throws JSONException {
        R6(false);
        if (i16 != 0) {
            if (i16 != -2) {
                S6(-1, str);
                return;
            }
            m2.e("MicroMsg.FingerPrintAuthTransparentUI", "open fingerprintpay failed", null);
            if (TextUtils.isEmpty(str)) {
                str = getString(R.string.f_k);
            }
            e1.B(this, str, "", getString(R.string.f_n), getString(R.string.f46319sg), false, new i(this), new j(this));
            return;
        }
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "open fingerprintpay success", null);
        doSceneProgress(new e0(null, 19), false);
        if (!this.f128808q) {
            m2.j("MicroMsg.FingerPrintAuthTransparentUI", "use old successpage", null);
            e1.D(this, getString(R.string.f_m), getString(R.string.f_j), getString(R.string.kuq), false, new e(this));
            return;
        }
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "useLiteApp successpage", null);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event_name", "openFingerprintPaySuccess");
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
            w.k("wxalite2264f3d3bd4efb9d089e6893879d404f@pay", "pay.notifyAll", jSONObject);
            this.f128809r = "";
            finish();
        } catch (JSONException e16) {
            throw new RuntimeException(e16);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        d dVar = this.f128802h;
        if (dVar != null) {
            dVar.clear();
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "launch FingerPrintAuthTransparentUI", null);
        o oVar = (o) j1.s(o.class);
        this.f128808q = pg.a.i("clicfg_android_pay_liteapp_success_page", false) || ((p) n0.c(p.class)).isKindaLitePaying();
        if (!oVar.H7()) {
            m2.e("MicroMsg.FingerPrintAuthTransparentUI", "device is not support FingerPrintAuth or load fingerpringauth so failed, finish UI!", null);
            finish();
            return;
        }
        if (w1.J()) {
            m2.e("MicroMsg.FingerPrintAuthTransparentUI", "now account is isPayUPay, finish UI!", null);
            finish();
            return;
        }
        if (m0.a()) {
            m2.e("MicroMsg.FingerPrintAuthTransparentUI", "getIsOpenFPFromLocal is true, finish UI!", null);
            finish();
            return;
        }
        if (!oVar.T4()) {
            m2.e("MicroMsg.FingerPrintAuthTransparentUI", "isWxHasFingerPrint is false, finish UI!", null);
            finish();
            return;
        }
        x1 x1VarMa = ((a3) n0.c(a3.class)).Ma();
        this.f128802h = oVar.L0();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FINGER_PRINT_LAST_IS_SEVERE_ERROR_BOOLEAN_SYNC;
        this.f128807p = r2VarD.o(y2Var, false);
        if (!x1VarMa.w() || m0.a()) {
            m2.j("MicroMsg.FingerPrintAuthTransparentUI", "isReg?:" + x1VarMa.w() + ";isOpenTouch:" + m0.a(), null);
            m2.e("MicroMsg.FingerPrintAuthTransparentUI", "finish FingerPrintAuthTransparentUI, not show the open guide!", null);
            finish();
            return;
        }
        m2.e("MicroMsg.FingerPrintAuthTransparentUI", "show fingerprint auth open guide!", null);
        qd5.m.c().b();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12924, 1);
        n.f266260a = 0;
        if (!getIntent().getBooleanExtra("key_show_guide", true)) {
            if (!getIntent().getBooleanExtra("isFromKinda", false)) {
                O6();
                return;
            }
            n.i(3, this.f128806o);
            String stringExtra = getIntent().getStringExtra("kindaPayPwd");
            if (stringExtra != null) {
                this.f128802h.b(this, new r(this), stringExtra);
                R6(true);
            }
            this.mController.H0(getResources().getColor(R.color.aaw));
            return;
        }
        r2 r2VarD2 = j1.u().d();
        y2 y2Var2 = y2.USERINFO_FINGER_PRINT_IS_FIRST_SHOWN_BOOLEAN_SYNC;
        if (r2VarD2.o(y2Var2, true)) {
            m2.j("MicroMsg.FingerPrintAuthTransparentUI", "hy: first show. no check box", null);
            r2 r2VarD3 = j1.u().d();
            Boolean bool = Boolean.FALSE;
            r2VarD3.x(y2Var2, bool);
            j1.u().d().x(y2Var, bool);
            e1.B(this, getString(this.f128807p ? R.string.ftl : R.string.ftk), "", getString(R.string.apd), getString(R.string.f46319sg), false, new gq2.n(this), new gq2.o(this));
            j1.u().d().x(y2.USERINFO_FINGER_PRINT_SHOW_OPEN_GUIDE_COUNT_INT_SYNC, 1);
            this.f128806o = 1;
            n.i(1, 1);
            return;
        }
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "hy: already shown before. show dialog with check box", null);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.bah, (ViewGroup) null);
        CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.f41493g63);
        r2 r2VarD4 = j1.u().d();
        y2 y2Var3 = y2.USERINFO_FINGER_PRINT_SHOW_OPEN_GUIDE_COUNT_INT_SYNC;
        this.f128806o = ((Integer) r2VarD4.m(y2Var3, null)).intValue() + 1;
        j1.u().d().x(y2Var3, Integer.valueOf(this.f128806o));
        n.i(1, this.f128806o);
        e1.H(this, false, null, viewInflate, getString(R.string.apd), getString(R.string.f46319sg), new gq2.p(this), new q(this, checkBox));
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        h2 h2Var = this.f128800f;
        if (h2Var != null && h2Var.isShowing()) {
            this.f128800f.dismiss();
            this.f128800f = null;
        }
        Animation animation = this.f128804m;
        if (animation != null) {
            animation.cancel();
        }
        if (this.f128808q && !this.f128809r.isEmpty()) {
            m2.j("MicroMsg.FingerPrintAuthTransparentUI", "useLiteApp successpage", null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("event_name", "openFingerprintPayFail");
                jSONObject.put(StateEvent.Name.ERROR_CODE, this.f128809r);
            } catch (JSONException e16) {
                m2.j("MicroMsg.FingerPrintAuthTransparentUI", "JSONException %s", e16.toString());
            }
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
            w.k("wxalite2264f3d3bd4efb9d089e6893879d404f@pay", "pay.notifyAll", jSONObject);
        }
        R6(false);
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.FingerPrintAuthTransparentUI", "onPause", null);
        try {
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getContext().getSystemService("power")).newWakeLock(536870913, "PostLocationService");
            if (wakeLockNewWakeLock != null) {
                ie0.a.c(wakeLockNewWakeLock, "com/tencent/mm/plugin/fingerprint/ui/FingerPrintAuthTransparentUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                wakeLockNewWakeLock.acquire();
                ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/plugin/fingerprint/ui/FingerPrintAuthTransparentUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            }
            T6();
            if (wakeLockNewWakeLock != null) {
                ie0.a.c(wakeLockNewWakeLock, "com/tencent/mm/plugin/fingerprint/ui/FingerPrintAuthTransparentUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLockNewWakeLock.release();
                ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/plugin/fingerprint/ui/FingerPrintAuthTransparentUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FingerPrintAuthTransparentUI", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return this.f128802h.onSceneEnd(i16, i17, str, n1Var);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        finish();
    }
}
