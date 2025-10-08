package c45;

import android.content.Intent;
import e45.q0;
import java.util.List;

/* loaded from: classes7.dex */
public final class d0 extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        lz4.b bVar = new lz4.b();
        param.a(bVar);
        if (param.d().length() > 0) {
            qn4.c cVar = new qn4.c();
            cVar.fromXml(param.d());
            bVar.o(cVar);
        }
        return bVar;
    }

    @Override // c45.b
    public Class e() {
        return q0.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.v.class;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }

    @Override // c45.b
    public Class h() {
        return lz4.b.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.b0.c(93);
    }
}
