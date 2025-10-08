package c94;

import android.app.ProgressDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.TingADErrorCode;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes13.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f21065d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f21066e;

    /* renamed from: f */
    public final /* synthetic */ c0 f21067f;

    public k(h0 h0Var, di5.l lVar, c0 c0Var) {
        this.f21065d = h0Var;
        this.f21066e = lVar;
        this.f21067f = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h0 h0Var = this.f21065d;
        ProgressDialog progressDialog = (ProgressDialog) h0Var.f292782d;
        boolean z16 = false;
        if (progressDialog != null && progressDialog.isShowing()) {
            z16 = true;
        }
        if (z16) {
            m2.s("MicroMsg.TingAdHelper", "openAD time expire cancel", null);
            l.d(h0Var);
            l.c(this.f21066e, this.f21067f, h0Var, TingADErrorCode.OPEN_FAIL);
            l.f21068a.a(13, null);
        }
    }
}
