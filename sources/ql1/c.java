package ql1;

import com.tencent.mm.app.l7;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import oh5.f0;
import ql.a0;
import r53.e3;
import r53.i3;
import rg0.j1;
import s53.d0;

/* loaded from: classes9.dex */
public abstract class c implements e3 {
    public abstract void b(Object obj, int i16, i8 i8Var);

    @Override // r53.e3, r53.z3
    public void d0(i8 i8Var, p3 p3Var, boolean z16, d0 d0Var) {
    }

    public abstract void f(Object obj, i8 i8Var, d0 d0Var);

    @Override // r53.e3
    public void j(i8 i8Var, d0 notifyInfo, boolean[] isConsumed) {
        kotlin.jvm.internal.o.g(notifyInfo, "notifyInfo");
        kotlin.jvm.internal.o.g(isConsumed, "isConsumed");
        String str = notifyInfo.f351944a;
        if (str == null || !r(str)) {
            return;
        }
        f0 f0Var = null;
        if (i8Var != null) {
            i8 i8Var2 = (i8Var.getMsgId() > 0L ? 1 : (i8Var.getMsgId() == 0L ? 0 : -1)) != 0 ? i8Var : null;
            if (i8Var2 != null) {
                b bVarN = n(i8Var2);
                int i16 = kotlin.jvm.internal.o.b(notifyInfo.f351945b, "insert") ? notifyInfo.f351947d : 0;
                Object objL = l(str);
                f(objL, i8Var, notifyInfo);
                Object objS = s(objL, o(str), i8Var2, bVarN, i16, notifyInfo);
                if (objS != null) {
                    q(objS);
                    b(objS, i16, i8Var2);
                    f0Var = f0.f319900a;
                }
            }
        }
        if (f0Var == null) {
            p(str);
        }
        isConsumed[0] = true;
    }

    public abstract Object l(String str);

    public b n(i8 latestMsg) {
        kotlin.jvm.internal.o.g(latestMsg, "latestMsg");
        q3 q3VarGa = ((u1) ((i3) j1.s(i3.class))).ga();
        PString pString = new PString();
        PString pString2 = new PString();
        PInt pInt = new PInt();
        ((l7) q3VarGa.w()).getClass();
        a0.d(latestMsg, pString, pString2, pInt, false);
        return new b(pString, pString2);
    }

    public abstract Object o(String str);

    public abstract void p(String str);

    public abstract void q(Object obj);

    public abstract boolean r(String str);

    @Override // r53.e3, r53.z3
    public void r0(i8 i8Var, p3 p3Var, boolean z16, d0 d0Var) {
    }

    public abstract Object s(Object obj, Object obj2, i8 i8Var, b bVar, int i16, d0 d0Var);
}
