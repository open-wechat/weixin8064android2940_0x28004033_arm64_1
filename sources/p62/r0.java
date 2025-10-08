package p62;

import wq4.bg1;

/* loaded from: classes3.dex */
public final class r0 implements rb2.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p1 f325094a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f325095b;

    public r0(p1 p1Var, di5.l lVar) {
        this.f325094a = p1Var;
        this.f325095b = lVar;
    }

    @Override // rb2.d0
    public void a(int i16, int i17, String str, bg1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new q0(i16, i17, this.f325094a, resp, this.f325095b));
    }
}
