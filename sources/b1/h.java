package b1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0.d2 f10686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f10687e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0.d f10688f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(z0.d2 d2Var, c cVar, z0.d dVar) {
        super(2);
        this.f10686d = d2Var;
        this.f10687e = cVar;
        this.f10688f = dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i3.f fVar = (i3.f) obj;
        long j16 = ((i3.c) obj2).f266494a;
        kotlin.jvm.internal.o.g(fVar, "$this$null");
        if (!(i3.c.h(j16) != Integer.MAX_VALUE)) {
            throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.".toString());
        }
        i3.s sVar = i3.s.Ltr;
        z0.d2 d2Var = this.f10686d;
        int iH = i3.c.h(j16) - fVar.J(z0.a2.d(d2Var, sVar) + z0.a2.c(d2Var, sVar));
        int iJ = fVar.J(this.f10688f.a());
        b bVar = (b) this.f10687e;
        bVar.getClass();
        int i16 = bVar.f10594a;
        int i17 = iH - (iJ * (i16 - 1));
        int i18 = i17 / i16;
        int i19 = i17 % i16;
        ArrayList arrayList = new ArrayList(i16);
        int i26 = 0;
        while (i26 < i16) {
            arrayList.add(Integer.valueOf((i26 < i19 ? 1 : 0) + i18));
            i26++;
        }
        List listT0 = ph5.n0.T0(arrayList);
        ArrayList arrayList2 = (ArrayList) listT0;
        int size = arrayList2.size();
        for (int i27 = 1; i27 < size; i27++) {
            arrayList2.set(i27, Integer.valueOf(((Number) arrayList2.get(i27)).intValue() + ((Number) arrayList2.get(i27 - 1)).intValue()));
        }
        return listT0;
    }
}
