package j;

import com.tencent.mm.storage.d3;
import com.tencent.wechat.mm.brand_service.l1;
import et1.d;
import et1.f;
import kotlin.jvm.internal.o;
import nt0.b2;
import urgen.ur_E2DE.UR_C62C;
import wk5.n0;

/* loaded from: classes15.dex */
public final class b {

    /* renamed from: a */
    public static final b f275242a = new b();

    public final String a(String userName) {
        String strUR_A5D3;
        o.g(userName, "userName");
        int iL = n0.L(userName, '@', 0, false, 6, null);
        String str = "";
        l1 l1Var = l1.EcsShareUserNameDecryptFail;
        boolean z16 = true;
        if (iL == -1) {
            d dVarA = f.B.a();
            strUR_A5D3 = dVarA != null ? UR_C62C.UR_A5D3(((f) dVarA).getCppPointer(), userName) : null;
            if (strUR_A5D3 != null && strUR_A5D3.length() != 0) {
                z16 = false;
            }
            if (z16) {
                com.tencent.wechat.aff.brand_service.a.f202667b.d(l1Var, 0, "genEncryptUserName empty, userName=".concat(userName));
            } else {
                str = strUR_A5D3;
            }
            return str;
        }
        StringBuilder sb6 = new StringBuilder();
        String strSubstring = userName.substring(0, iL);
        o.f(strSubstring, "substring(...)");
        d dVarA2 = f.B.a();
        strUR_A5D3 = dVarA2 != null ? UR_C62C.UR_A5D3(((f) dVarA2).getCppPointer(), strSubstring) : null;
        if (strUR_A5D3 != null && strUR_A5D3.length() != 0) {
            z16 = false;
        }
        if (z16) {
            com.tencent.wechat.aff.brand_service.a.f202667b.d(l1Var, 0, "genEncryptUserName empty, userName=".concat(strSubstring));
        } else {
            str = strUR_A5D3;
        }
        sb6.append(str);
        String strSubstring2 = userName.substring(iL);
        o.f(strSubstring2, "substring(...)");
        sb6.append(strSubstring2);
        return sb6.toString();
    }

    public final int b(String talkerName) {
        o.g(talkerName, "talkerName");
        if (d3.h4(talkerName) || b2.C(talkerName)) {
            return 4;
        }
        if (d3.A4(talkerName)) {
            return 3;
        }
        if (d3.d4(talkerName)) {
            return 2;
        }
        return d3.g4(talkerName) ? 5 : 1;
    }
}
