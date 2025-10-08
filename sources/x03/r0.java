package x03;

import com.tenpay.android.wechat.PayuSecureEncrypt;
import wq4.lj6;
import wq4.py4;

/* loaded from: classes13.dex */
public class r0 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f419267d;

    public r0(v0 v0Var) {
        this.f419267d = v0Var;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        py4 py4Var;
        if (!z16) {
            return false;
        }
        v0 v0Var = this.f419267d;
        if (v0Var.f419295z) {
            v0Var.f419295z = false;
            v0Var.B = System.currentTimeMillis();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, PayuSecureEncrypt.ENCRYPT_VERSION_DEFAULT, "", 0, Long.valueOf(v0Var.B - v0Var.A));
        }
        lj6 lj6Var = v0Var.f419284o;
        if (lj6Var == null || (py4Var = lj6Var.f404112e) == null) {
            return true;
        }
        py4Var.f407788d = f17;
        py4Var.f407789e = f16;
        return true;
    }
}
