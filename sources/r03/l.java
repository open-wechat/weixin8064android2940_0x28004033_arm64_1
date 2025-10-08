package r03;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class l implements com.tencent.websocket.a {
    @Override // com.tencent.websocket.a
    public void a(String str, int i16, byte[] bArr, boolean z16) throws JSONException {
        m2.j("LiteAppTestService", "recv from " + str + '(' + i16 + "), isText:" + z16, null);
        if (z16) {
            if (bArr == null) {
                return;
            }
            n.a(n.f341303a, bArr);
        }
    }

    @Override // com.tencent.websocket.a
    public void b(String str, int i16, String[] strArr, String[] strArr2) {
        m2.j("LiteAppTestService", "onHandShake, " + str + '(' + i16 + ')', null);
    }

    @Override // com.tencent.websocket.a
    public void c(String str, int i16, boolean z16, String[] strArr, String[] strArr2, int i17, String str2, String[] strArr3, String[] strArr4) throws JSONException {
        m2.j("LiteAppTestService", "onOpen, " + str + '(' + i16 + "), isSuc:" + z16 + ", code:" + i17 + ", msg:" + str2, null);
        if (!z16 || str == null) {
            return;
        }
        n nVar = n.f341303a;
        n.f341304b = new oh5.l(str, Integer.valueOf(i16));
        n.b(n.f341303a);
    }

    @Override // com.tencent.websocket.a
    public void d(String str, int i16, int i17, String str2) {
        m2.j("LiteAppTestService", "socket close, " + str + '(' + i16 + ')', null);
        oh5.l lVar = n.f341304b;
        if (lVar != null) {
            kotlin.jvm.internal.o.d(lVar);
            if (((Number) lVar.f319908e).intValue() == i16) {
                n.f341304b = null;
            }
        }
    }

    @Override // com.tencent.websocket.a
    public int doCertificateVerify(String str, byte[][] bArr) {
        return 0;
    }
}
