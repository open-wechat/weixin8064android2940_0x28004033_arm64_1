package e2;

import android.graphics.Path;

/* loaded from: classes12.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f217777d = new c1();

    public c1() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g set = (g) obj;
        int i16 = ((a2.r0) obj2).f744a;
        kotlin.jvm.internal.o.g(set, "$this$set");
        a2.i iVar = (a2.i) set.f217837s;
        iVar.getClass();
        iVar.f721a.setFillType(i16 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
        set.c();
        return oh5.f0.f319900a;
    }
}
