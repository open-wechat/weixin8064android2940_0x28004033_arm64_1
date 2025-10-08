package h64;

import android.util.Base64;
import com.tencent.mm.plugin.appbrand.service.z4;
import e64.x1;
import h21.m3;

/* loaded from: classes8.dex */
public final class e implements c {

    /* renamed from: a */
    public static final e f259421a = new e();

    @Override // h64.c
    public void a(e64.j0 reqInfo, di5.a callback) {
        kotlin.jvm.internal.o.g(reqInfo, "reqInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        byte[] bArrDecode = Base64.decode(reqInfo.f219192g, 0);
        x1 x1Var = new x1();
        x1Var.parseFrom(bArrDecode);
        String str = x1Var.f219382f;
        ((m3) ((z4) bv4.n0.c(z4.class))).ma(str, new d(str, x1Var, reqInfo, callback));
    }
}
