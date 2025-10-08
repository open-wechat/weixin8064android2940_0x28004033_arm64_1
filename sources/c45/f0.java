package c45;

import android.content.Intent;
import g10.i0;
import java.util.List;
import n10.o0;

/* loaded from: classes7.dex */
public final class f0 extends c {
    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        rz4.a aVar = new rz4.a();
        param.a(aVar);
        String stringExtra = intent.getStringExtra("Retr_File_Name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        aVar.s(stringExtra);
        String stringExtra2 = intent.getStringExtra("image_path");
        aVar.o(stringExtra2 != null ? stringExtra2 : "");
        aVar.r(intent.getIntExtra("Retr_length", 0));
        return aVar;
    }

    @Override // c45.b
    public Class e() {
        return i0.class;
    }

    @Override // c45.b
    public Class f() {
        return o0.class;
    }

    @Override // c45.b
    public int g() {
        return 43;
    }

    @Override // c45.b
    public Class h() {
        return rz4.a.class;
    }

    @Override // c45.b
    public List j() {
        return ph5.c0.i(1, 11);
    }
}
