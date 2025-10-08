package l2;

import java.util.Map;

/* loaded from: classes12.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final k1.i f295198a = new k1.i(new j[16], 0);

    public boolean a(Map changes, o2.z parentCoordinates, g internalPointerEvent, boolean z16) {
        kotlin.jvm.internal.o.g(changes, "changes");
        kotlin.jvm.internal.o.g(parentCoordinates, "parentCoordinates");
        kotlin.jvm.internal.o.g(internalPointerEvent, "internalPointerEvent");
        k1.i iVar = this.f295198a;
        int i16 = iVar.f285542f;
        if (i16 <= 0) {
            return false;
        }
        Object[] objArr = iVar.f285540d;
        int i17 = 0;
        boolean z17 = false;
        do {
            z17 = ((j) objArr[i17]).a(changes, parentCoordinates, internalPointerEvent, z16) || z17;
            i17++;
        } while (i17 < i16);
        return z17;
    }

    public void b(g internalPointerEvent) {
        kotlin.jvm.internal.o.g(internalPointerEvent, "internalPointerEvent");
        k1.i iVar = this.f295198a;
        int i16 = iVar.f285542f;
        while (true) {
            i16--;
            if (-1 >= i16) {
                return;
            }
            if (((j) iVar.f285540d[i16]).f295191c.i()) {
                iVar.m(i16);
            }
        }
    }

    public final void c() {
        int i16 = 0;
        while (true) {
            k1.i iVar = this.f295198a;
            if (i16 >= iVar.f285542f) {
                return;
            }
            j jVar = (j) iVar.f285540d[i16];
            if (jVar.f295190b.f295284e) {
                i16++;
                jVar.c();
            } else {
                iVar.m(i16);
                jVar.d();
            }
        }
    }
}
