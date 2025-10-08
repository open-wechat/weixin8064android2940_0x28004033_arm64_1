package ox0;

import android.app.Activity;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class p0 implements mx0.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f322941a;

    public p0(c1 c1Var) {
        this.f322941a = c1Var;
    }

    @Override // mx0.w
    public void a(mx0.i0 getContactResult) {
        mx0.u uVar = getContactResult != null ? getContactResult.f307452d : null;
        StringBuilder sb6 = new StringBuilder("fetchConfirmInfo onFinish isValid: ");
        sb6.append(uVar != null ? Boolean.valueOf(((nx0.g0) uVar).f315036p1) : null);
        sb6.append(", cancelled: ");
        c1 c1Var = this.f322941a;
        sb6.append(c1Var.f322846k);
        sb6.append(", confirmType: ");
        sb6.append(getContactResult != null ? Integer.valueOf(getContactResult.f307453e) : null);
        sb6.append(", confirmPageType: ");
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequest = c1Var.f322838c;
        sb6.append(openIMKefuStartConversationRequest != null ? Integer.valueOf(openIMKefuStartConversationRequest.f68089h) : null);
        sb6.append(", ");
        sb6.append(uVar != null ? ((nx0.g0) uVar).y0() : null);
        m2.j("MicroMsg.OpenIMKefuConfirmController", sb6.toString(), null);
        c1Var.f322839d = uVar;
        c1Var.f322840e = getContactResult != null ? getContactResult.f307453e : 3;
        if (c1Var.f322846k) {
            c1Var.d();
            xx0.s sVar = c1Var.f322837b;
            if (sVar != null) {
                sVar.release();
            }
            c1Var.f322837b = null;
            return;
        }
        boolean z16 = uVar != null && ((nx0.g0) uVar).f315036p1;
        q0 q0Var = c1Var.f322848m;
        if (!z16) {
            int i16 = getContactResult != null ? getContactResult.f307449a : -1;
            int i17 = getContactResult != null ? getContactResult.f307450b : -1;
            String str = getContactResult != null ? getContactResult.f307451c : null;
            if (str == null) {
                str = "";
            }
            q0Var.a(i16, i17, str);
            return;
        }
        q0Var.getClass();
        kotlin.jvm.internal.o.g(getContactResult, "getContactResult");
        c1 c1Var2 = q0Var.f322948a;
        w1.c(c1Var2.k(), c1Var2.l(), true, 0, "");
        if (c1Var2.f322837b == null || !mx0.g0.a(c1Var2.f322840e)) {
            int iJ = c1Var2.j();
            int i18 = c1Var2.f322840e;
            Activity context = c1Var2.f322836a;
            kotlin.jvm.internal.o.g(context, "context");
            xx0.s bVar = !mx0.g0.a(i18) ? new xx0.b(context) : iJ == 1 ? new xx0.m(context) : iJ == 2 ? new xx0.q(context) : new xx0.q(context);
            c1Var2.f322837b = bVar;
            bVar.f(c1Var2);
        }
        if (mx0.g0.a(c1Var2.f322840e)) {
            c1Var2.d();
            ResultReceiver resultReceiverK = c1Var2.k();
            c1Var2.l();
            if (resultReceiverK != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("result_key_action", 5);
                resultReceiverK.send(0, bundle);
            }
        }
        xx0.s sVar2 = c1Var2.f322837b;
        if (sVar2 != null) {
            sVar2.c(c1Var2.f322840e, c1Var2.j(), getContactResult);
        }
    }

    @Override // mx0.w
    public void b(String str) {
        m2.j("MicroMsg.OpenIMKefuConfirmController", "onTryFetch username: %s", str);
    }
}
