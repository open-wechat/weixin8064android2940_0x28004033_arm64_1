package com.tencent.mm.plugin.soter.ui;

import android.app.ProgressDialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import g14.n;
import g14.o;
import gd5.r;
import i14.c0;
import i14.d0;
import java.lang.ref.WeakReference;
import k14.a;
import k14.c;
import ld5.b;
import q91.d;
import qd5.h;
import qd5.m;
import uc.f;

/* loaded from: classes15.dex */
public class SoterAuthenticationUI extends AppCompatActivity {

    /* renamed from: r, reason: collision with root package name */
    public static g0 f161852r;

    /* renamed from: s, reason: collision with root package name */
    public static c f161853s;

    /* renamed from: o, reason: collision with root package name */
    public ResultReceiver f161861o;

    /* renamed from: e, reason: collision with root package name */
    public o f161854e = null;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f161855f = null;

    /* renamed from: g, reason: collision with root package name */
    public int f161856g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f161857h = -1;

    /* renamed from: i, reason: collision with root package name */
    public boolean f161858i = false;

    /* renamed from: m, reason: collision with root package name */
    public r f161859m = null;

    /* renamed from: n, reason: collision with root package name */
    public String f161860n = null;

    /* renamed from: p, reason: collision with root package name */
    public final n f161862p = new a(this);

    /* renamed from: q, reason: collision with root package name */
    public final b f161863q = new k14.b(this);

    public final void F6(d0 d0Var) {
        int i16;
        if (d0Var != null && this.f161856g == 1) {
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
            ((d) ((com.tencent.mm.plugin.appbrand.profile.c) f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).c(13711, 0, this.f161860n, Integer.valueOf(i17), Integer.valueOf(i16));
        }
    }

    public final void G6(d0 d0Var) {
        this.f161861o.send(1, H6(d0Var));
        F6(d0Var);
        finish();
    }

    public final Bundle H6(d0 d0Var) {
        Bundle bundle = new Bundle();
        bundle.putInt("err_code", d0Var.f266243a);
        bundle.putString("err_msg", d0Var.f266244b);
        bundle.putByte("use_mode", d0Var.f266245c);
        bundle.putString("result_json", d0Var.f266246d);
        bundle.putString("result_json_signature", d0Var.f266247e);
        bundle.toString();
        return bundle;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return a3.f181964e;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        WeakReference weakReference;
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        this.f161861o = (ResultReceiver) getIntent().getParcelableExtra("Soter_Result_Receiver");
        c cVar = f161853s;
        if (cVar != null && (weakReference = cVar.f285606a) != null) {
            weakReference.clear();
        }
        f161853s = new c(this, null);
        c0 c0Var = new c0();
        d0 d0Var = new d0();
        String stringExtra = getIntent().getStringExtra("auth_mode");
        if (x8.K0(stringExtra)) {
            m2.e("MicroMsg.SoterAuthenticationUI", "hy: error authen mode : null", null);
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
                if (!dd5.a.l()) {
                    m2.e("MicroMsg.SoterAuthenticationUI", "hy: not support soter", null);
                    d0Var.f266243a = CodecError.FLUSH_CODECEXCEPTION;
                    d0Var.f266244b = "not support soter";
                } else if (c0Var.f266236a <= 0) {
                    m2.e("MicroMsg.SoterAuthenticationUI", "hy: param error: request mode illegal", null);
                    d0Var.f266243a = 90003;
                    d0Var.f266244b = "resp model error";
                } else if (x8.K0(c0Var.f266237b)) {
                    m2.e("MicroMsg.SoterAuthenticationUI", "hy: param error: challenge null", null);
                    d0Var.f266243a = 90004;
                    d0Var.f266244b = "challenge is null";
                } else if (c0Var.f266237b.length() >= 512) {
                    m2.e("MicroMsg.SoterAuthenticationUI", "hy: param error: challenge too long", null);
                    d0Var.f266243a = 90004;
                    d0Var.f266244b = "challenge is too long. 512 chars at most";
                } else if (x8.K0(c0Var.f266238c)) {
                    c0Var.f266238c = getString(R.string.jie);
                } else if (c0Var.f266238c.length() > 42) {
                    m2.e("MicroMsg.SoterAuthenticationUI", "hy: param error: content too long. use default", null);
                    c0Var.f266238c = getString(R.string.jie);
                }
            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                m2.e("MicroMsg.SoterAuthenticationUI", "hy: error authen mode format: %s", stringExtra);
                d0Var.f266243a = 90003;
                d0Var.f266244b = "authen mode is illegal: number format error. found: " + stringExtra;
            }
        }
        if (d0Var.f266243a != 0) {
            G6(d0Var);
            return;
        }
        this.f161856g = getIntent().getIntExtra("key_soter_fp_luggage_fromscene", 1);
        this.f161857h = getIntent().getIntExtra("key_soter_fp_luggage_scene", 2048);
        o oVarA = g14.a.IML.a(this, c0Var, d0Var, f161853s);
        this.f161854e = oVarA;
        if (oVarA == null) {
            m2.e("MicroMsg.SoterAuthenticationUI", "hy: no corresponding authen mode", null);
            d0Var.f266243a = 90003;
            d0Var.f266244b = "no corresponding mode";
            G6(d0Var);
            return;
        }
        oVarA.f235140g = null;
        oVarA.f235139f = null;
        oVarA.f235141h = this.f161857h;
        oVarA.f235142i = this.f161862p;
        boolean zD = md5.d.b().d();
        m2.j("MicroMsg.SoterAuthenticationUI", "hy: isInit:" + zD, null);
        if (!zD) {
            m2.j("MicroMsg.SoterAuthenticationUI", "hy: init scene:" + this.f161854e.f235141h, null);
            h hVar = new h(null);
            hVar.f335727b = new int[]{this.f161854e.f235141h};
            qd5.n.a().c(new jd5.a(getApplicationContext(), hVar, this.f161863q));
            this.f161858i = true;
        }
        this.f161860n = getIntent().getStringExtra("key_app_id");
        this.f161854e.d(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ProgressDialog progressDialog = this.f161855f;
        if (progressDialog != null && progressDialog.isShowing()) {
            m2.j("MicroMsg.SoterAuthenticationUI", "onDestroy mProgressDialog dismiss!", null);
            this.f161855f.dismiss();
        }
        g0 g0Var = f161852r;
        if (g0Var != null && g0Var.isShowing()) {
            m2.j("MicroMsg.SoterAuthenticationUI", "onDestroy mAuthenDialog dismiss!", null);
            f161852r.dismiss();
        }
        WeakReference weakReference = f161853s.f285606a;
        if (weakReference != null) {
            weakReference.clear();
        }
        if (this.f161858i) {
            m.c().b();
            md5.d dVarB = md5.d.b();
            dVarB.getClass();
            synchronized (md5.d.class) {
                dVarB.f304367a = false;
                dVarB.f304368b = false;
                dVarB.f304369c = new SparseArray(10);
                dVarB.f304370d = null;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        nd5.c cVar;
        super.onPause();
        o oVar = this.f161854e;
        if (oVar != null) {
            g14.m mVar = (g14.m) oVar;
            if (mVar.f235125j && (cVar = mVar.f235126k) != null) {
                gd5.h.e("Soter.SoterFingerprintCanceller", "soter: publishing cancellation. should publish: %b", Boolean.TRUE);
                if (cVar.f310509a.isCanceled()) {
                    gd5.h.c("Soter.SoterFingerprintCanceller", "soter: cancellation signal already expired.", new Object[0]);
                } else {
                    qd5.n.a().c(new nd5.a(cVar));
                    qd5.n.a().f335767b.postDelayed(new nd5.b(cVar), 350L);
                }
            }
            g0 g0Var = mVar.f235127l;
            if (g0Var == null || !g0Var.isShowing()) {
                return;
            }
            mVar.f235127l.dismiss();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i16, strArr, iArr);
        o oVar = this.f161854e;
        if (oVar != null) {
            oVar.f(i16, strArr, iArr);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        o oVar = this.f161854e;
        if (oVar != null) {
            g14.m mVar = (g14.m) oVar;
            if (mVar.f235125j) {
                mVar.j();
            }
        }
        overridePendingTransition(0, 0);
    }
}
