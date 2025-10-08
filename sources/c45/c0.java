package c45;

import android.content.Intent;
import java.util.List;
import n10.n0;

/* loaded from: classes7.dex */
public final class c0 extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        kz4.a aVar = new kz4.a();
        param.a(aVar);
        aVar.m(param.d());
        intent.getStringExtra("weAppSourceUserName");
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return g10.c0.class;
    }

    @Override // c45.b
    public Class f() {
        return n0.class;
    }

    @Override // c45.b
    public int g() {
        return 1;
    }

    @Override // c45.b
    public Class h() {
        return kz4.a.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.c0.i(53, 57, 1);
    }

    @Override // c45.b
    public List j() {
        return ph5.b0.c(4);
    }
}
