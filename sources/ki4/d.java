package ki4;

import java.util.List;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fi4.f f290361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f290362e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(fi4.f fVar, List list) {
        super(1);
        this.f290361d = fVar;
        this.f290362e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        k it = (k) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (kotlin.jvm.internal.o.b(it.f290411e, ((k) this.f290361d).f290411e)) {
            this.f290362e.add(it);
            z16 = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
