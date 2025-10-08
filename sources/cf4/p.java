package cf4;

import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.ui.widget.dialog.v1;
import wq4.si3;

/* loaded from: classes10.dex */
public final class p implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f23459a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f23460b;

    public p(u uVar, long j16) {
        this.f23459a = uVar;
        this.f23460b = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        kotlin.jvm.internal.o.d(fVar);
        boolean zG = ff4.h.g(fVar);
        u uVar = this.f23459a;
        if (zG) {
            uVar.d(new ge4.a(ge4.j.f237845d));
        } else {
            com.tencent.mm.protobuf.f resp = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp, "resp");
            ah0.v.J(null, new ff4.g((si3) resp, uVar.f23469a.f237853a));
            uVar.e();
            FragmentActivity fragmentActivity = uVar.f23469a.f237854b;
            long j16 = this.f23460b;
            com.tencent.mm.protobuf.f resp2 = fVar.f66523d;
            kotlin.jvm.internal.o.f(resp2, "resp");
            ef4.c0 c0Var = new ef4.c0(fragmentActivity, new ef4.d0(uVar.f23469a, j16, (si3) resp2, new h(uVar), new i(uVar), new j(uVar), new l(uVar)));
            uVar.f23471c = c0Var;
            v1 v1Var = c0Var.f220909c;
            v1Var.f198629t = new o(uVar);
            v1Var.q();
        }
        return oh5.f0.f319900a;
    }
}
