package com.tencent.mm.plugin.fingerprint.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.wallet_core.a;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;
import dq2.o;
import fq2.b;
import fq2.d;
import gq2.c0;
import gq2.t;
import gq2.u;
import gq2.v;
import gq2.w;
import gq2.z;
import i14.n;
import jf4.e0;
import qd5.m;
import rg0.j1;
import tw4.e1;

/* loaded from: classes10.dex */
public class FingerPrintAuthUI extends WalletBaseUI implements b {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f128811p = 0;

    /* renamed from: e, reason: collision with root package name */
    public TextView f128812e;

    /* renamed from: h, reason: collision with root package name */
    public Animation f128815h;

    /* renamed from: f, reason: collision with root package name */
    public Dialog f128813f = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f128814g = false;

    /* renamed from: i, reason: collision with root package name */
    public int f128816i = 0;

    /* renamed from: m, reason: collision with root package name */
    public d f128817m = null;

    /* renamed from: n, reason: collision with root package name */
    public boolean f128818n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f128819o = false;

    public final void L6(String str, int i16) {
        this.f128814g = false;
        x3.h(new z(this, str, i16));
    }

    @Override // fq2.b
    public void e(int i16, String str) {
        if (i16 == 0) {
            m2.j("MicroMsg.FingerPrintAuthUI", "open fingerprintpay success", null);
            doSceneProgress(new e0(null, 19), false);
        } else {
            x3.h(new v(this, false));
            m2.e("MicroMsg.FingerPrintAuthUI", "open fingerprintpay failed", null);
            e1.s(this, getString(R.string.f_k), "", new c0(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.baf;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(getString(R.string.hef));
        this.f128812e = (TextView) findViewById(R.id.hdu);
        o oVar = (o) j1.s(o.class);
        d dVarL0 = oVar.L0();
        this.f128817m = dVarL0;
        if (dVarL0 == null) {
            L6(getString(R.string.f_k), -1);
            return;
        }
        setBackBtn(new t(this));
        Bundle bundleE = a.e(this);
        if (bundleE == null) {
            m2.e("MicroMsg.FingerPrintAuthUI", "contextdata is null,for that reason program can't get user pwd", null);
            L6(getString(R.string.f_k), -1);
            n.g(1000, -1000223, -1, "contextdata is null,for that reason program can't get user pwd");
            return;
        }
        String string = bundleE.getString("pwd");
        if (TextUtils.isEmpty(string)) {
            m2.e("MicroMsg.FingerPrintAuthUI", "get user pwd error", null);
            L6(getString(R.string.f_k), -1);
            n.g(1000, -1000223, -1, "get user pwd error");
        } else {
            if (!oVar.T4()) {
                L6(getString(R.string.kut), -1);
                return;
            }
            if (oVar.H7()) {
                x3.h(new v(this, true));
                m.c().b();
                this.f128817m.b(this, new u(this), string);
            } else {
                m2.e("MicroMsg.FingerPrintAuthUI", "device is not support FingerPrintAuth", null);
            }
            this.f128818n = bundleE.getBoolean("key_show_succ_toast");
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.FingerPrintAuthUI", "hy: fingerprint auth ui on destroy", null);
        Animation animation = this.f128815h;
        if (animation != null) {
            animation.cancel();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f128819o = true;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) getContext().getSystemService("power")).newWakeLock(536870913, "PostLocationService");
        if (wakeLockNewWakeLock != null) {
            ie0.a.c(wakeLockNewWakeLock, "com/tencent/mm/plugin/fingerprint/ui/FingerPrintAuthUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            wakeLockNewWakeLock.acquire();
            ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/plugin/fingerprint/ui/FingerPrintAuthUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        }
        m2.j("MicroMsg.FingerPrintAuthUI", "hy: user cancelled", null);
        ((fq2.a) j1.s(fq2.a.class)).userCancel();
        if (wakeLockNewWakeLock != null) {
            ie0.a.c(wakeLockNewWakeLock, "com/tencent/mm/plugin/fingerprint/ui/FingerPrintAuthUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLockNewWakeLock.release();
            ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/plugin/fingerprint/ui/FingerPrintAuthUI", "onPause", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f128819o = false;
        if (this.f128814g) {
            m2.j("MicroMsg.FingerPrintAuthUI", "request Identify2", null);
            this.f128817m.a(getContext(), new w(this));
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (this.f128817m.onSceneEnd(i16, i17, str, n1Var)) {
            return true;
        }
        if (!(n1Var instanceof e0)) {
            return false;
        }
        x3.h(new v(this, false));
        Bundle bundle = new Bundle();
        bundle.putInt("key_process_result_code", -1);
        a.c(this, bundle, 0);
        if (this.f128818n) {
            co.a.makeText(this, R.string.f_l, 0).show();
        }
        return true;
    }
}
