package u62;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import r62.v;

/* loaded from: classes3.dex */
public final class d implements v {
    @Override // r62.v
    public boolean a(r62.c cgiResp) {
        int i16;
        o.g(cgiResp, "cgiResp");
        int i17 = cgiResp.f342818b;
        if ((i17 == 4 && cgiResp.f342817a == -100020) || (i16 = cgiResp.f342817a) == -200001) {
            return false;
        }
        if (i17 == 0 && i16 == 0) {
            return true;
        }
        m2.j("LiveMsgRespErrCodeInterceptor", "doGetLiveMsg errCode:" + cgiResp.f342817a, null);
        return false;
    }
}
