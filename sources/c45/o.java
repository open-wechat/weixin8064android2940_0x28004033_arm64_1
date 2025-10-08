package c45;

import android.content.Intent;
import java.util.List;

/* loaded from: classes7.dex */
public final class o extends a {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        ux4.e eVar = new ux4.e();
        param.a(eVar);
        eVar.m(param.d());
        return eVar;
    }

    @Override // c45.b
    public Class e() {
        return e45.l.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.m.class;
    }

    @Override // c45.b
    public Class h() {
        return ux4.e.class;
    }

    @Override // c45.b
    public List j() {
        return ph5.b0.c(20);
    }
}
