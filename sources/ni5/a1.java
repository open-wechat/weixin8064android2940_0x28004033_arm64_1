package ni5;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k1 f311619d;

    /* renamed from: e */
    public final /* synthetic */ f1 f311620e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(k1 k1Var, f1 f1Var) {
        super(0);
        this.f311619d = k1Var;
        this.f311620e = f1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String strH;
        k1 k1Var = this.f311619d;
        if (k1Var.f311700e.isAnonymousClass()) {
            return null;
        }
        sj5.b bVarV = k1Var.v();
        if (bVarV.f356866c) {
            this.f311620e.getClass();
            Class cls = k1Var.f311700e;
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                strH = wk5.n0.i0(simpleName, enclosingMethod.getName() + '$', simpleName);
            } else {
                Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
                if (enclosingConstructor != null) {
                    strH = wk5.n0.i0(simpleName, enclosingConstructor.getName() + '$', simpleName);
                } else {
                    strH = wk5.n0.j0(simpleName, '$', null, 2, null);
                }
            }
        } else {
            strH = bVarV.j().h();
            kotlin.jvm.internal.o.f(strH, "asString(...)");
        }
        return strH;
    }
}
