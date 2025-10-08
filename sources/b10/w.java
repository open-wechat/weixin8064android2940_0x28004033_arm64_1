package b10;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import wq4.vu2;
import wq4.wu2;

/* loaded from: classes4.dex */
public final class w implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final w f10894a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static final u2 f10895b = new u2(100);

    @Override // b10.a0
    public com.tencent.mm.protobuf.f c(byte[] bArr, String engineId) {
        kotlin.jvm.internal.o.g(engineId, "engineId");
        vu2 vu2Var = new vu2();
        if (bArr != null) {
            try {
                vu2Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        wu2 wu2Var = new wu2();
        String key = vu2Var.f412859d;
        kotlin.jvm.internal.o.f(key, "key");
        String str = (String) f10895b.get(key);
        m2.j("MicroMsg.FlutterFuncCallService", "get: " + str + " for " + key, null);
        wu2Var.f413723d = str;
        return wu2Var;
    }
}
