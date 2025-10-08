package c45;

import android.content.Context;
import android.content.Intent;
import d05.j0;
import e45.n0;
import e45.o0;
import java.util.List;

/* loaded from: classes7.dex */
public final class a0 extends c {
    @Override // c45.b
    public Intent c(Context context, int i16, String content, Intent retransmitIntent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(retransmitIntent, "retransmitIntent");
        Intent intentC = super.c(context, i16, content, retransmitIntent);
        j0.a(intentC, n0.class);
        return intentC;
    }

    @Override // c45.b
    public cn.a d(Intent intent, j10.i param) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(param, "param");
        sx4.c cVar = new sx4.c();
        param.a(cVar);
        cVar.o(intent.getLongExtra("select_fav_local_id", 0L));
        qn4.c cVar2 = new qn4.c();
        cVar2.fromXml(param.d());
        cVar.p(cVar2);
        cVar.r(intent.getIntExtra("scene_from", 0));
        return cVar;
    }

    @Override // c45.b
    public Class e() {
        return o0.class;
    }

    @Override // c45.b
    public Class f() {
        return f45.t.class;
    }

    @Override // c45.b
    public int g() {
        return 49;
    }

    @Override // c45.b
    public Class h() {
        return sx4.c.class;
    }

    @Override // c45.b
    public List i() {
        return ph5.b0.c(24);
    }
}
