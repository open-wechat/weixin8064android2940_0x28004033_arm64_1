package c45;

import android.content.Intent;
import java.util.List;

/* loaded from: classes7.dex */
public final class r extends a {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        ux4.h hVar = new ux4.h();
        param.a(hVar);
        bn4.b bVar = new bn4.b();
        bVar.fromXml(param.d());
        hVar.m(bVar.toXml());
        return hVar;
    }

    @Override // c45.b
    public Class e() {
        return e45.o.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.p.class;
    }

    @Override // c45.b
    public Class h() {
        return ux4.h.class;
    }

    @Override // c45.b
    public List j() {
        return ph5.c0.i(21, 25);
    }
}
