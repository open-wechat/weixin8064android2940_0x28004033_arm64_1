package c45;

import android.content.Intent;
import e45.r0;
import java.util.List;

/* loaded from: classes7.dex */
public final class e0 extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        oz4.a aVar = new oz4.a();
        param.a(aVar);
        qn4.c cVar = new qn4.c();
        cVar.fromXml(param.d());
        aVar.o(cVar);
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return r0.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.x.class;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }

    @Override // c45.b
    public Class h() {
        return oz4.a.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.c0.i(5, 15, 25, 97, 4, 7, 101);
    }
}
