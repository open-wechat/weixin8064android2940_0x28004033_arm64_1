package h64;

import android.util.Base64;
import dz0.w6;
import pp2.f5;

/* loaded from: classes9.dex */
public final class b implements c {

    /* renamed from: a */
    public static final b f259411a = new b();

    @Override // h64.c
    public void a(e64.j0 reqInfo, di5.a callback) {
        kotlin.jvm.internal.o.g(reqInfo, "reqInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        byte[] bArrDecode = Base64.decode(reqInfo.f219192g, 0);
        e64.s1 s1Var = new e64.s1();
        s1Var.parseFrom(bArrDecode);
        long j16 = s1Var.f219336d;
        String str = s1Var.f219337e;
        ((w6) ((f5) bv4.n0.c(f5.class))).Yg(j16, str, 106, true, false, "", new a(j16, str, callback, reqInfo));
    }
}
