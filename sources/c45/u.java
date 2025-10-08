package c45;

import android.content.Intent;
import java.util.List;

/* loaded from: classes7.dex */
public final class u extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        gy4.a aVar = new gy4.a();
        param.a(aVar);
        qn4.c cVar = new qn4.c();
        cVar.fromXml(param.d());
        aVar.m(cVar);
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return e45.q.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.r.class;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }

    @Override // c45.b
    public Class h() {
        return gy4.a.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.b0.c(68);
    }
}
