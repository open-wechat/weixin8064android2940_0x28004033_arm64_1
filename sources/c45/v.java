package c45;

import android.content.Intent;
import java.util.List;

/* loaded from: classes7.dex */
public final class v extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        iy4.a aVar = new iy4.a();
        param.a(aVar);
        tn4.b bVar = new tn4.b();
        bVar.fromXml(param.d());
        aVar.m(bVar);
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return e45.s.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.s.class;
    }

    @Override // c45.b
    public int g() {
        return 48;
    }

    @Override // c45.b
    public Class h() {
        return iy4.a.class;
    }

    @Override // c45.b
    public List j() {
        return ph5.b0.c(9);
    }
}
