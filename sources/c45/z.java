package c45;

import android.content.Intent;
import java.util.List;

/* loaded from: classes7.dex */
public final class z extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        lz4.c cVar = new lz4.c();
        param.a(cVar);
        if (param.d().length() > 0) {
            qn4.c cVar2 = new qn4.c();
            cVar2.fromXml(param.d());
            cVar.o(cVar2);
        }
        return cVar;
    }

    @Override // c45.b
    public Class e() {
        return e45.y.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.w.class;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }

    @Override // c45.b
    public Class h() {
        return lz4.c.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.c0.i(3, 76, 92);
    }
}
