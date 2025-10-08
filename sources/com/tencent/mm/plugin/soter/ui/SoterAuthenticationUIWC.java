package com.tencent.mm.plugin.soter.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import f14.h;
import f14.i;
import g14.m;
import g14.o;
import i14.c0;
import i14.d0;
import i14.f0;
import java.lang.ref.WeakReference;
import k14.e;
import nd5.b;
import nd5.c;
import qd5.n;
import tw4.a;

@a(7)
/* loaded from: classes15.dex */
public class SoterAuthenticationUIWC extends MMActivity {

    /* renamed from: i, reason: collision with root package name */
    public static g0 f161864i;

    /* renamed from: m, reason: collision with root package name */
    public static e f161865m;

    /* renamed from: e, reason: collision with root package name */
    public o f161866e = null;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f161867f = null;

    /* renamed from: g, reason: collision with root package name */
    public int f161868g = -1;

    /* renamed from: h, reason: collision with root package name */
    public String f161869h = null;

    public final void K6(d0 d0Var) {
        int i16;
        if (d0Var != null && this.f161868g == 0) {
            int i17 = d0Var.f266243a;
            if (i17 != 0) {
                switch (i17) {
                    default:
                        switch (i17) {
                            case 90006:
                            case 90007:
                            case 90011:
                                break;
                            case 90008:
                            case 90009:
                            case 90010:
                                i16 = 3;
                                break;
                            default:
                                i16 = -1;
                                break;
                        }
                    case CodecError.FLUSH_CODECEXCEPTION /* 90001 */:
                    case 90002:
                    case 90003:
                    case 90004:
                        i16 = 2;
                        break;
                }
            } else {
                i16 = 0;
            }
            f0.INSTANCE.a("requireSoterBiometricAuthentication", this.f161869h, i16, i17);
        }
    }

    public final Intent L6(d0 d0Var) {
        Bundle bundle = new Bundle();
        bundle.putInt("err_code", d0Var.f266243a);
        bundle.putString("err_msg", d0Var.f266244b);
        bundle.putByte("use_mode", d0Var.f266245c);
        bundle.putString("result_json", d0Var.f266246d);
        bundle.putString("result_json_signature", d0Var.f266247e);
        bundle.toString();
        Intent intent = new Intent();
        intent.putExtras(bundle);
        return intent;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        WeakReference weakReference;
        super.onCreate(bundle);
        if (26 != Build.VERSION.SDK_INT) {
            setRequestedOrientation(1);
        }
        getWindow().setStatusBarColor(0);
        e eVar = f161865m;
        if (eVar != null && (weakReference = eVar.f285607a) != null) {
            weakReference.clear();
        }
        f161865m = new e(this, null);
        c0 c0Var = new c0();
        d0 d0Var = new d0();
        String stringExtra = getIntent().getStringExtra("auth_mode");
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: error authen mode : null", null);
            d0Var.f266243a = 90003;
            d0Var.f266244b = "authen mode is null";
        } else {
            try {
                String strSubstring = stringExtra.substring(2);
                if (strSubstring == null) {
                    strSubstring = "00";
                }
                c0Var.f266236a = Byte.parseByte(strSubstring, 16);
                c0Var.f266237b = getIntent().getStringExtra("challenge");
                c0Var.f266238c = getIntent().getStringExtra("auth_content");
                if (!i14.g0.c()) {
                    m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: not support soter", null);
                    d0Var.f266243a = CodecError.FLUSH_CODECEXCEPTION;
                    d0Var.f266244b = "not support soter";
                } else if (c0Var.f266236a <= 0) {
                    m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: param error: request mode illegal", null);
                    d0Var.f266243a = 90003;
                    d0Var.f266244b = "resp model error";
                } else if (x8.K0(c0Var.f266237b)) {
                    m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: param error: challenge null", null);
                    d0Var.f266243a = 90004;
                    d0Var.f266244b = "challenge is null";
                } else if (c0Var.f266237b.length() >= 512) {
                    m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: param error: challenge too long", null);
                    d0Var.f266243a = 90004;
                    d0Var.f266244b = "challenge is too long. 512 chars at most";
                } else if (x8.K0(c0Var.f266238c)) {
                    c0Var.f266238c = getString(R.string.jie);
                } else if (c0Var.f266238c.length() > 42) {
                    m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: param error: content too long. use default", null);
                    c0Var.f266238c = getString(R.string.jie);
                }
            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: error authen mode format: %s", stringExtra);
                d0Var.f266243a = 90003;
                d0Var.f266244b = "authen mode is illegal: number format error. found: " + stringExtra;
            }
        }
        if (d0Var.f266243a != 0) {
            setResult(1, L6(d0Var));
            K6(d0Var);
            finish();
            return;
        }
        this.f161868g = getIntent().getIntExtra("key_soter_fp_mp_scene", 0);
        o oVarA = g14.a.IML.a(this, c0Var, d0Var, f161865m);
        this.f161866e = oVarA;
        if (oVarA != null) {
            oVarA.f235140g = new i();
            this.f161866e.f235139f = new h();
            this.f161866e.f235141h = 2;
            this.f161869h = getIntent().getStringExtra("key_app_id");
            this.f161866e.d(bundle);
            return;
        }
        m2.e("MicroMsg.SoterAuthenticationUIWC", "hy: no corresponding authen mode", null);
        d0Var.f266243a = 90003;
        d0Var.f266244b = "no corresponding mode";
        setResult(1, L6(d0Var));
        K6(d0Var);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ProgressDialog progressDialog = this.f161867f;
        if (progressDialog != null && progressDialog.isShowing()) {
            m2.j("MicroMsg.SoterAuthenticationUIWC", "onDestroy mProgressDialog dismiss!", null);
            this.f161867f.dismiss();
        }
        g0 g0Var = f161864i;
        if (g0Var != null && g0Var.isShowing()) {
            m2.j("MicroMsg.SoterAuthenticationUIWC", "onDestroy mAuthenDialog dismiss!", null);
            f161864i.dismiss();
        }
        WeakReference weakReference = f161865m.f285607a;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        c cVar;
        super.onPause();
        o oVar = this.f161866e;
        if (oVar != null) {
            m mVar = (m) oVar;
            if (mVar.f235125j && (cVar = mVar.f235126k) != null) {
                gd5.h.e("Soter.SoterFingerprintCanceller", "soter: publishing cancellation. should publish: %b", Boolean.TRUE);
                if (cVar.f310509a.isCanceled()) {
                    gd5.h.c("Soter.SoterFingerprintCanceller", "soter: cancellation signal already expired.", new Object[0]);
                } else {
                    n.a().c(new nd5.a(cVar));
                    n.a().f335767b.postDelayed(new b(cVar), 350L);
                }
            }
            g0 g0Var = mVar.f235127l;
            if (g0Var == null || !g0Var.isShowing()) {
                return;
            }
            mVar.f235127l.dismiss();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
        o oVar = this.f161866e;
        if (oVar != null) {
            oVar.f(i16, strArr, iArr);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        o oVar = this.f161866e;
        if (oVar != null) {
            m mVar = (m) oVar;
            if (mVar.f235125j) {
                mVar.j();
            }
        }
    }
}
