package y51;

import android.app.Activity;
import android.content.ComponentName;
import android.nfc.NfcAdapter;
import android.nfc.cardemulation.CardEmulation;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.a0;
import com.tencent.mm.ui.widget.dialog.d4;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes8.dex */
public class i {

    /* renamed from: l, reason: collision with root package name */
    public static final i f430018l = new i();

    /* renamed from: e, reason: collision with root package name */
    public e4 f430023e;

    /* renamed from: f, reason: collision with root package name */
    public ComponentName f430024f;

    /* renamed from: g, reason: collision with root package name */
    public Activity f430025g;

    /* renamed from: h, reason: collision with root package name */
    public ResultReceiver f430026h;

    /* renamed from: i, reason: collision with root package name */
    public d4 f430027i;

    /* renamed from: a, reason: collision with root package name */
    public int f430019a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f430020b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f430021c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f430022d = false;

    /* renamed from: j, reason: collision with root package name */
    public g0 f430028j = null;

    /* renamed from: k, reason: collision with root package name */
    public final Handler f430029k = new Handler(Looper.getMainLooper());

    public void a() {
        if (!this.f430021c) {
            c();
            return;
        }
        e4 e4Var = new e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new a(this), true);
        this.f430023e = e4Var;
        e4Var.c(0L, 300L);
        Activity activity = this.f430025g;
        if (activity != null) {
            this.f430027i = d4.d(activity, activity.getString(R.string.gor), false, null);
        } else {
            m2.e("MicroMsg.HCEActivityMgr", "showProgressDialog mHceActivity is null", null);
        }
    }

    public final void b(boolean z16) {
        Activity activity = this.f430025g;
        if (activity == null) {
            m2.e("MicroMsg.HCEActivityMgr", "checkDefaultNFCApplication mHceActivity is null", null);
            return;
        }
        CardEmulation cardEmulation = CardEmulation.getInstance(NfcAdapter.getDefaultAdapter(activity));
        m2.j("MicroMsg.HCEActivityMgr", "component name: " + this.f430024f, null);
        if (cardEmulation.isDefaultServiceForCategory(this.f430024f, "payment")) {
            m2.j("MicroMsg.HCEActivityMgr", "now is NFC Default Application", null);
            e(0, "NFC switch has opened and now is NFC default application");
            return;
        }
        m2.j("MicroMsg.HCEActivityMgr", "not NFC Default Application, isAutoSet: %b", Boolean.valueOf(z16));
        if (z16) {
            ComponentName componentName = this.f430024f;
            if (this.f430025g == null) {
                m2.e("MicroMsg.HCEActivityMgr", "reuquestSetDefaultNFCApplication mHceActivity is null", null);
                return;
            }
            m2.j("MicroMsg.HCEActivityMgr", "request set default NFC application, hasRequestSetDefault: %b", Boolean.valueOf(this.f430022d));
            if (!this.f430022d) {
                this.f430029k.postDelayed(new g(this, componentName), 200L);
            } else {
                m2.j("MicroMsg.HCEActivityMgr", "has request set default NFC application", null);
                f(13004, "not set default NFC application", this.f430025g.getString(R.string.f48286gp4));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y51.i.c():void");
    }

    public void d() {
        g0 g0Var = this.f430028j;
        if (g0Var != null && g0Var.isShowing()) {
            this.f430028j.dismiss();
            this.f430028j = null;
        }
        d4 d4Var = this.f430027i;
        if (d4Var != null) {
            d4Var.dismiss();
            this.f430027i = null;
        }
    }

    public final void e(int i16, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("errCode", i16);
        bundle.putString("errMsg", str);
        this.f430026h.send(10001, bundle);
    }

    public final void f(int i16, String str, String str2) {
        d();
        Activity activity = this.f430025g;
        if (activity == null) {
            m2.e("MicroMsg.HCEActivityMgr", "showErrorDialog mHceActivity is null", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = "";
        aVar.f198335s = str2;
        aVar.f198338v = this.f430025g.getString(R.string.goq);
        aVar.E = new h(this, i16, str);
        aVar.A = true;
        g0 g0Var = new g0(activity, R.style.f50314wd);
        g0Var.e(aVar);
        a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        this.f430028j = g0Var;
        g0Var.setCanceledOnTouchOutside(false);
        this.f430028j.show();
    }
}
