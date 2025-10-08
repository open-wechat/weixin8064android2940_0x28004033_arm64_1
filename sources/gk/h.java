package gk;

import qe0.b1;

/* loaded from: classes13.dex */
public class h implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f247780a;

    public h(u uVar) {
        this.f247780a = uVar;
    }

    @Override // qe0.b1
    public void a(float f16) {
        u uVar = this.f247780a;
        int i16 = (int) (r1.f237900h * f16);
        uVar.B.f237899g = i16;
        gf0.c.f237893s.setAlpha(i16);
        uVar.q();
    }
}
