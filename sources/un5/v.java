package un5;

import vn5.q0;

/* loaded from: classes14.dex */
public final class v implements rn5.j {

    /* renamed from: a, reason: collision with root package name */
    public final rn5.q f374507a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f374508b;

    /* renamed from: c, reason: collision with root package name */
    public final int f374509c;

    public v(rn5.q qVar, boolean z16, int i16) {
        this.f374507a = qVar;
        this.f374508b = z16;
        this.f374509c = i16 <= 0 ? wn5.l.f394046e : i16;
    }

    @Override // tn5.e
    public Object call(Object obj) {
        rn5.r rVar = (rn5.r) obj;
        rn5.q qVar = this.f374507a;
        if ((qVar instanceof vn5.v) || (qVar instanceof q0)) {
            return rVar;
        }
        u uVar = new u(qVar, rVar, this.f374508b, this.f374509c);
        t tVar = new t(uVar);
        rn5.r rVar2 = uVar.f374496h;
        rVar2.h(tVar);
        rVar2.e(uVar.f374497i);
        rVar2.e(uVar);
        return uVar;
    }
}
