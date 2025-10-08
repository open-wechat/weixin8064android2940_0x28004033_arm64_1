package c45;

import android.content.Intent;
import java.util.List;

/* loaded from: classes7.dex */
public final class t extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        ey4.a aVar = new ey4.a();
        param.a(aVar);
        String stringExtra = intent.getStringExtra("Retr_File_Name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        aVar.s(stringExtra);
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return g10.s.class;
    }

    @Override // c45.b
    public Class f() {
        return n10.h.class;
    }

    @Override // c45.b
    public int g() {
        return 3;
    }

    @Override // c45.b
    public Class h() {
        return ey4.a.class;
    }

    @Override // c45.b
    public List j() {
        return ph5.c0.i(0, 16);
    }
}
