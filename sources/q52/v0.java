package q52;

import com.tencent.mm.plugin.finder.assist.m9;
import com.tencent.mm.plugin.finder.assist.r8;

/* loaded from: classes2.dex */
public final class v0 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final r8 f333302a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f333303b;

    public v0(r8 r8Var, com.tencent.mm.protobuf.g gVar) {
        this.f333302a = r8Var;
        this.f333303b = gVar;
    }

    @Override // q52.o
    public void e(int i16, boolean z16, boolean z17) {
        super.e(i16, z16, z17);
        m9 m9Var = new m9(z16, z17, this.f333303b);
        r8 r8Var = this.f333302a;
        if (r8Var != null) {
            r8Var.c(m9Var);
        }
    }

    @Override // q52.o
    public void i() {
        r8 r8Var = this.f333302a;
        if (r8Var != null) {
            r8Var.b();
        }
    }
}
