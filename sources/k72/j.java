package k72;

import rb2.w1;
import wq4.f12;

/* loaded from: classes3.dex */
public final class j implements w1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qb2.p f286803a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f286804b;

    public j(qb2.p pVar, di5.l lVar) {
        this.f286803a = pVar;
        this.f286804b = lVar;
    }

    @Override // rb2.w1
    public void a(int i16, int i17, String str, f12 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        ah0.v.V(new i(this.f286803a, resp, this.f286804b));
    }
}
