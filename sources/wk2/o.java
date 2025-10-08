package wk2;

import wq4.pr0;
import wq4.sx1;

/* loaded from: classes3.dex */
public final class o implements rb2.q1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pr0 f393001a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f393002b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f393003c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd2.i0 f393004d;

    public o(pr0 pr0Var, int i16, p pVar, qd2.i0 i0Var) {
        this.f393001a = pr0Var;
        this.f393002b = i16;
        this.f393003c = pVar;
        this.f393004d = i0Var;
    }

    @Override // rb2.q1
    public void a(int i16, int i17, String str, sx1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new n(i16, i17, this.f393001a, this.f393002b, this.f393003c, this.f393004d));
    }
}
