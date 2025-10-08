package c45;

import android.content.Intent;
import java.util.List;

/* loaded from: classes7.dex */
public final class m extends a {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        ux4.i iVar = new ux4.i();
        param.a(iVar);
        qn4.c cVar = new qn4.c();
        cVar.fromXml(param.d());
        iVar.m(cVar);
        return iVar;
    }

    @Override // c45.b
    public Class e() {
        return e45.j.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.k.class;
    }

    @Override // c45.b
    public Class h() {
        return ux4.i.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.c0.i(51, 129, 106);
    }

    @Override // c45.b
    public List j() {
        return ph5.c0.i(42, 18, 36);
    }
}
