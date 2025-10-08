package ox0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class l0 implements mx0.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f322911a;

    public l0(c1 c1Var) {
        this.f322911a = c1Var;
    }

    @Override // mx0.x
    public void a(int i16, Bundle bundle) {
        c1 c1Var = this.f322911a;
        m2.j("MicroMsg.OpenIMKefuConfirmController", "createOpenImKfConversation success cancelled: %s", Boolean.valueOf(c1Var.f322846k));
        c1Var.f322847l = false;
        if (c1Var.f322846k) {
            return;
        }
        c1Var.d();
        ((rd5.t0) rd5.t0.f344539d).B(new t0(c1Var));
    }

    @Override // mx0.x
    public void b(int i16, int i17, int i18, String str, Bundle bundle) {
        m2.e("MicroMsg.OpenIMKefuConfirmController", "createOpenImKfConversation failed errType: " + i17 + ", errCode: " + i18 + ", errMsg: " + str, null);
        c1 c1Var = this.f322911a;
        c1Var.f322847l = false;
        if (c1Var.f322846k) {
            return;
        }
        c1Var.d();
        w1.b(c1Var.k(), c1Var.l(), false, 4, "start conversation failed");
        xx0.s sVar = c1Var.f322837b;
        if (sVar != null) {
            sVar.d();
        }
        if (c1Var.i()) {
            return;
        }
        c1Var.n();
    }
}
