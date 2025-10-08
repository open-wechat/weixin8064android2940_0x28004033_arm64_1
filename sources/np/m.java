package np;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.g6;
import gf5.x5;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public interface m extends bv4.m {
    static /* synthetic */ void J4(m mVar, a aVar, String str, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: open");
        }
        if ((i16 & 4) != 0) {
            lVar = null;
        }
        ((hy.e) mVar).da(aVar, str, lVar);
    }

    static void Ja(m mVar, a context, String jumpInfoBase64Str, g6 g6Var, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preload");
        }
        if ((i16 & 4) != 0) {
            g6Var = null;
        }
        if ((i16 & 8) != 0) {
            lVar = null;
        }
        hy.e eVar = (hy.e) mVar;
        eVar.getClass();
        o.g(context, "context");
        o.g(jumpInfoBase64Str, "jumpInfoBase64Str");
        try {
            byte[] bArrDecode = Base64.decode(jumpInfoBase64Str, 0);
            o.f(bArrDecode, "decode(...)");
            eVar.ma(context, bArrDecode, g6Var, lVar);
        } catch (IllegalArgumentException e16) {
            m2.n("ECS_O.service", e16, "hy: invalid base64", new Object[0]);
        }
    }

    static /* synthetic */ void Zg(m mVar, a aVar, x5 x5Var, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: open");
        }
        if ((i16 & 4) != 0) {
            lVar = null;
        }
        ((hy.e) mVar).aa(aVar, x5Var, lVar);
    }

    static /* synthetic */ void n3(m mVar, a aVar, byte[] bArr, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: open");
        }
        if ((i16 & 4) != 0) {
            lVar = null;
        }
        ((hy.e) mVar).fa(aVar, bArr, lVar);
    }
}
