package k72;

import wq4.u21;

/* loaded from: classes3.dex */
public final class c implements rb2.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f286749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f286750b;

    public c(f fVar, di5.l lVar) {
        this.f286749a = fVar;
        this.f286750b = lVar;
    }

    @Override // rb2.u
    public void a(int i16, int i17, String str, u21 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new b(i16, i17, this.f286749a, resp, this.f286750b, str));
    }
}
