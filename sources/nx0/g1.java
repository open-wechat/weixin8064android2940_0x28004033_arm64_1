package nx0;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import rg0.j1;
import wq4.k4;
import wq4.ta3;

/* loaded from: classes7.dex */
public final class g1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public static final g1 f315038d = new g1();

    /* renamed from: e */
    public static final rj.j f315039e = new mn0.i(200);

    /* renamed from: f */
    public static final HashSet f315040f = new HashSet();

    /* renamed from: g */
    public static final HashMap f315041g = new HashMap();

    /* renamed from: h */
    public static final ConcurrentHashMap f315042h = new ConcurrentHashMap();

    public static final void a(mx0.h0 h0Var, mx0.w wVar) {
        if (h0Var == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("getContact start username: ");
        String str = h0Var.f307443c;
        sb6.append(str);
        sb6.append(", needGetFromRemote: ");
        sb6.append(h0Var.f307444d);
        m2.j("MicroMsg.OpenIMKefuGetContactService", sb6.toString(), null);
        c1 c1Var = new c1(wVar);
        if (str == null || str.length() == 0) {
            c1Var.a(null);
            return;
        }
        g0 g0VarB = n0.b(str);
        if (g0VarB != null && g0VarB.f315037q1 != 0) {
            String str2 = g0VarB.field_nickname;
            if (!(str2 == null || str2.length() == 0)) {
                mx0.i0 i0Var = new mx0.i0();
                i0Var.f307452d = g0VarB;
                c1Var.a(i0Var);
                return;
            }
        }
        if (h0Var.f307444d) {
            b(h0Var, c1Var);
        } else {
            c1Var.a(null);
        }
    }

    public static final void b(mx0.h0 request, mx0.w wVar) {
        kotlin.jvm.internal.o.g(request, "request");
        d1 d1Var = new d1(request);
        String str = request.f307448h;
        if (!(str == null || str.length() == 0)) {
            ((rd5.t0) rd5.t0.f344539d).b(new b1(str, false, wVar, d1Var), "getOpenImKefuContact");
            return;
        }
        m2.e("MicroMsg.OpenIMKefuGetContactService", "checkAddGetContactTask username invalid", null);
        if (wVar != null) {
            wVar.a(null);
        }
    }

    public static final int c(String str) {
        g0 g0VarB;
        n0 n0Var = n0.f315064a;
        if (!d3.g4(str) || (g0VarB = n0.b(str)) == null) {
            return 0;
        }
        return g0VarB.field_kefuType;
    }

    public final void d(boolean z16, int i16, int i17, String str, n1 n1Var) {
        String str2;
        mx0.x xVar;
        mx0.x xVar2;
        Bundle bundle = new Bundle();
        if (n1Var instanceof ox0.p) {
            ox0.p pVar = (ox0.p) n1Var;
            str2 = pVar.f322938e;
            if (z16) {
                bundle.putInt("key_op_contact_result_source", pVar.f322937d);
            }
        } else {
            str2 = n1Var instanceof ox0.s ? ((ox0.s) n1Var).f322956d : "";
        }
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(z16);
        objArr[1] = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        objArr[2] = str2;
        m2.j("MicroMsg.OpenIMKefuGetContactService", "onOpContactEnd success: %s, type: %s, key: %s", objArr);
        mx0.j0 j0Var = (mx0.j0) f315042h.remove(str2);
        if (z16) {
            if (j0Var == null || (xVar2 = j0Var.f307459d) == null) {
                return;
            }
            xVar2.a(j0Var.f307457b, bundle);
            return;
        }
        if (j0Var == null || (xVar = j0Var.f307459d) == null) {
            return;
        }
        xVar.b(j0Var.f307457b, i16, i17, str, null);
    }

    public final void e(mx0.j0 j0Var) {
        String str = j0Var.f307456a;
        ConcurrentHashMap concurrentHashMap = f315042h;
        if (concurrentHashMap.containsKey(str)) {
            m2.j("MicroMsg.OpenIMKefuGetContactService", "opContact is already running key: " + str, null);
            return;
        }
        m2.j("MicroMsg.OpenIMKefuGetContactService", "opContact username: " + str + ", opType: " + j0Var.f307457b, null);
        concurrentHashMap.put(str, j0Var);
        int i16 = j0Var.f307457b;
        if (i16 != 1) {
            if (i16 == 2) {
                j1.d().g(new ox0.s(j0Var.f307456a));
                return;
            }
            return;
        }
        k4 k4Var = new k4();
        Bundle bundle = j0Var.f307458c;
        byte[] byteArray = bundle != null ? bundle.getByteArray("key_add_contact_context") : null;
        if (byteArray != null) {
            try {
                if (true ^ (byteArray.length == 0)) {
                    k4Var.parseFrom(byteArray);
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.OpenIMKefuGetContactService", e16, "opContact exception", new Object[0]);
            }
        }
        j1.d().g(new ox0.p(j0Var, k4Var));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        StringBuilder sb6 = new StringBuilder("onSceneEnd errType: ");
        sb6.append(i16);
        sb6.append(", errCode: ");
        sb6.append(i17);
        sb6.append(", errMsg: ");
        sb6.append(str);
        sb6.append(", type: ");
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
        m2.j("MicroMsg.OpenIMKefuGetContactService", sb6.toString(), null);
        if (!(n1Var instanceof ox0.y)) {
            if ((n1Var instanceof ox0.p) || (n1Var instanceof ox0.s)) {
                if (i16 == 0 && i17 == 0) {
                    d(true, i16, i17, str, n1Var);
                    return;
                } else {
                    d(false, i16, i17, str, n1Var);
                    return;
                }
            }
            return;
        }
        if (i16 != 0 || i17 != 0) {
            String str2 = ((ox0.y) n1Var).f322993h.f307448h;
            kotlin.jvm.internal.o.f(str2, "key(...)");
            ((rd5.t0) rd5.t0.f344539d).b(new f1(str2, i16, i17, str, null, null), "getOpenImKefuContact");
        } else {
            ox0.y yVar = (ox0.y) n1Var;
            g0 g0Var = yVar.f322989d;
            ta3 ta3Var = yVar.f322990e;
            String str3 = yVar.f322993h.f307448h;
            kotlin.jvm.internal.o.f(str3, "key(...)");
            ((rd5.t0) rd5.t0.f344539d).b(new f1(str3, i16, i17, str, g0Var, ta3Var), "getOpenImKefuContact");
        }
    }
}
