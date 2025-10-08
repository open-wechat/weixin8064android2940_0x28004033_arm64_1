package w2;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f388538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(0);
        this.f388538d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj;
        o oVar;
        ArrayList arrayList = (ArrayList) this.f388538d.f388549e;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = arrayList.get(0);
            float fB = ((n) obj2).f388581a.b();
            int iH = ph5.c0.h(arrayList);
            int i16 = 1;
            if (1 <= iH) {
                while (true) {
                    Object obj3 = arrayList.get(i16);
                    float fB2 = ((n) obj3).f388581a.b();
                    if (Float.compare(fB, fB2) < 0) {
                        obj2 = obj3;
                        fB = fB2;
                    }
                    if (i16 == iH) {
                        break;
                    }
                    i16++;
                }
            }
            obj = obj2;
        }
        n nVar = (n) obj;
        return Float.valueOf((nVar == null || (oVar = nVar.f388581a) == null) ? 0.0f : oVar.b());
    }
}
