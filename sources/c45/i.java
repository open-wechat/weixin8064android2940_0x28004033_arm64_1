package c45;

import android.content.Intent;
import java.util.List;

/* loaded from: classes7.dex */
public final class i extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        bx4.a aVar = new bx4.a();
        param.a(aVar);
        String stringExtra = intent.getStringExtra("Retr_File_Name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        aVar.o(stringExtra);
        aVar.p(param.d());
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return e45.e.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.g.class;
    }

    @Override // c45.b
    public int g() {
        return 47;
    }

    @Override // c45.b
    public Class h() {
        return bx4.a.class;
    }

    @Override // c45.b
    public List j() {
        return ph5.b0.c(5);
    }
}
