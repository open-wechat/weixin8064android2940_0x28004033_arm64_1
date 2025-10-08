package l2;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import q2.c1;

/* loaded from: classes12.dex */
public final class j extends k {

    /* renamed from: b */
    public final y f295190b;

    /* renamed from: c */
    public final k1.i f295191c;

    /* renamed from: d */
    public final Map f295192d;

    /* renamed from: e */
    public o2.z f295193e;

    /* renamed from: f */
    public l f295194f;

    /* renamed from: g */
    public boolean f295195g;

    /* renamed from: h */
    public boolean f295196h;

    /* renamed from: i */
    public boolean f295197i;

    public j(y pointerInputFilter) {
        kotlin.jvm.internal.o.g(pointerInputFilter, "pointerInputFilter");
        this.f295190b = pointerInputFilter;
        this.f295191c = new k1.i(new r[16], 0);
        this.f295192d = new LinkedHashMap();
        this.f295196h = true;
        this.f295197i = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0210 A[EDGE_INSN: B:223:0x0210->B:224:0x0211 BREAK  A[LOOP:4: B:217:0x01f2->B:221:0x020b]] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0216  */
    @Override // l2.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(java.util.Map r35, o2.z r36, l2.g r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.j.a(java.util.Map, o2.z, l2.g, boolean):boolean");
    }

    @Override // l2.k
    public void b(g internalPointerEvent) {
        kotlin.jvm.internal.o.g(internalPointerEvent, "internalPointerEvent");
        super.b(internalPointerEvent);
        l lVar = this.f295194f;
        if (lVar == null) {
            return;
        }
        this.f295195g = this.f295196h;
        List list = lVar.f295200a;
        int size = list.size();
        int i16 = 0;
        while (true) {
            boolean z16 = true;
            if (i16 >= size) {
                break;
            }
            s sVar = (s) list.get(i16);
            boolean z17 = sVar.f295240d;
            long j16 = sVar.f295237a;
            if (z17 || (internalPointerEvent.a(j16) && this.f295196h)) {
                z16 = false;
            }
            if (z16) {
                this.f295191c.k(new r(j16));
            }
            i16++;
        }
        this.f295196h = false;
        this.f295197i = lVar.f295202c == 5;
    }

    public void d() {
        k1.i iVar = this.f295198a;
        int i16 = iVar.f285542f;
        if (i16 > 0) {
            Object[] objArr = iVar.f285540d;
            int i17 = 0;
            do {
                ((j) objArr[i17]).d();
                i17++;
            } while (i17 < i16);
        }
        this.f295190b.b();
    }

    public boolean e(g internalPointerEvent) {
        k1.i iVar;
        int i16;
        kotlin.jvm.internal.o.g(internalPointerEvent, "internalPointerEvent");
        Map map = this.f295192d;
        boolean z16 = false;
        int i17 = 0;
        z16 = false;
        if (!map.isEmpty()) {
            y yVar = this.f295190b;
            if (yVar.f295284e) {
                l lVar = this.f295194f;
                kotlin.jvm.internal.o.d(lVar);
                o2.z zVar = this.f295193e;
                kotlin.jvm.internal.o.d(zVar);
                yVar.c(lVar, n.Final, ((c1) zVar).f316014f);
                if (yVar.f295284e && (i16 = (iVar = this.f295198a).f285542f) > 0) {
                    Object[] objArr = iVar.f285540d;
                    do {
                        ((j) objArr[i17]).e(internalPointerEvent);
                        i17++;
                    } while (i17 < i16);
                }
                z16 = true;
            }
        }
        b(internalPointerEvent);
        ((LinkedHashMap) map).clear();
        this.f295193e = null;
        return z16;
    }

    public boolean f(Map changes, o2.z parentCoordinates, g internalPointerEvent, boolean z16) {
        k1.i iVar;
        int i16;
        kotlin.jvm.internal.o.g(changes, "changes");
        kotlin.jvm.internal.o.g(parentCoordinates, "parentCoordinates");
        kotlin.jvm.internal.o.g(internalPointerEvent, "internalPointerEvent");
        Map map = this.f295192d;
        int i17 = 0;
        if (map.isEmpty()) {
            return false;
        }
        y yVar = this.f295190b;
        if (!yVar.f295284e) {
            return false;
        }
        l lVar = this.f295194f;
        kotlin.jvm.internal.o.d(lVar);
        o2.z zVar = this.f295193e;
        kotlin.jvm.internal.o.d(zVar);
        long j16 = ((c1) zVar).f316014f;
        yVar.c(lVar, n.Initial, j16);
        if (yVar.f295284e && (i16 = (iVar = this.f295198a).f285542f) > 0) {
            Object[] objArr = iVar.f285540d;
            do {
                j jVar = (j) objArr[i17];
                o2.z zVar2 = this.f295193e;
                kotlin.jvm.internal.o.d(zVar2);
                jVar.f(map, zVar2, internalPointerEvent, z16);
                i17++;
            } while (i17 < i16);
        }
        if (yVar.f295284e) {
            yVar.c(lVar, n.Main, j16);
        }
        return true;
    }

    public String toString() {
        return "Node(pointerInputFilter=" + this.f295190b + ", children=" + this.f295198a + ", pointerIds=" + this.f295191c + ')';
    }
}
