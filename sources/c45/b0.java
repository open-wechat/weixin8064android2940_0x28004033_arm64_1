package c45;

import android.content.Intent;
import java.util.List;
import n10.l0;

/* loaded from: classes7.dex */
public final class b0 extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        vy4.a aVar = new vy4.a();
        param.a(aVar);
        qn4.c cVar = new qn4.c();
        cVar.fromXml(param.d());
        aVar.p(cVar);
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return g10.v.class;
    }

    @Override // c45.b
    public Class f() {
        return l0.class;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }

    @Override // c45.b
    public Class h() {
        return vy4.a.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.b0.c(19);
    }

    @Override // c45.b
    public List j() {
        return ph5.b0.c(10);
    }
}
