package c45;

import android.content.Intent;
import e45.p0;
import java.util.List;

/* loaded from: classes7.dex */
public final class y extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        lz4.a aVar = new lz4.a();
        param.a(aVar);
        if (param.d().length() > 0) {
            jn4.k kVar = new jn4.k();
            kVar.fromXml(param.d());
            aVar.m(kVar);
        }
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return p0.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.u.class;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }

    @Override // c45.b
    public Class h() {
        return lz4.a.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.b0.c(118);
    }
}
