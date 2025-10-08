package w2;

import android.graphics.Canvas;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class g {

    /* renamed from: a */
    public final j f388511a;

    /* renamed from: b */
    public final int f388512b;

    /* renamed from: c */
    public final boolean f388513c;

    /* renamed from: d */
    public final float f388514d;

    /* renamed from: e */
    public final float f388515e;

    /* renamed from: f */
    public final int f388516f;

    /* renamed from: g */
    public final List f388517g;

    /* renamed from: h */
    public final List f388518h;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.List] */
    public g(j jVar, long j16, int i16, boolean z16, kotlin.jvm.internal.i iVar) {
        boolean z17;
        int i17;
        int iG;
        int i18;
        this.f388511a = jVar;
        this.f388512b = i16;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) jVar.f388549e;
        int size = arrayList2.size();
        float f16 = 0.0f;
        int i19 = 0;
        int i26 = 0;
        while (i19 < size) {
            n nVar = (n) arrayList2.get(i19);
            o paragraphIntrinsics = nVar.f388581a;
            int iH = i3.c.h(j16);
            if (i3.c.c(j16)) {
                i17 = i19;
                iG = i3.c.g(j16) - ((int) Math.ceil(f16));
            } else {
                i17 = i19;
                iG = i3.c.g(j16);
            }
            long jB = i3.d.b(0, iH, 0, iG, 5, null);
            int i27 = this.f388512b - i26;
            kotlin.jvm.internal.o.g(paragraphIntrinsics, "paragraphIntrinsics");
            e3.c cVar = new e3.c((e3.e) paragraphIntrinsics, i27, z16, jB, null);
            float fB = cVar.b() + f16;
            x2.t tVar = cVar.f218082d;
            int i28 = i26 + tVar.f419514c;
            arrayList.add(new m(cVar, nVar.f388582b, nVar.f388583c, i26, i28, f16, fB));
            if (!tVar.f419512a) {
                if (i28 == this.f388512b) {
                    i18 = i17;
                    if (i18 != ph5.c0.h(this.f388511a.f388549e)) {
                    }
                } else {
                    i18 = i17;
                }
                f16 = fB;
                i26 = i28;
                i19 = i18 + 1;
            }
            z17 = true;
            f16 = fB;
            i26 = i28;
            break;
        }
        z17 = false;
        this.f388515e = f16;
        this.f388516f = i26;
        this.f388513c = z17;
        this.f388518h = arrayList;
        this.f388514d = i3.c.h(j16);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i29 = 0; i29 < size2; i29++) {
            m mVar = (m) arrayList.get(i29);
            List list = ((e3.c) mVar.f388570a).f218083e;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i36 = 0; i36 < size3; i36++) {
                z1.g gVar = (z1.g) list.get(i36);
                arrayList4.add(gVar != null ? mVar.a(gVar) : null);
            }
            ph5.h0.u(arrayList3, arrayList4);
        }
        int size4 = arrayList3.size();
        ArrayList arrayListR0 = arrayList3;
        if (size4 < this.f388511a.f388546b.size()) {
            int size5 = this.f388511a.f388546b.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size5);
            for (int i37 = 0; i37 < size5; i37++) {
                arrayList5.add(null);
            }
            arrayListR0 = ph5.n0.r0(arrayList3, arrayList5);
        }
        this.f388517g = arrayListR0;
    }

    public final void a(a2.u canvas, a2.r brush, a2.z0 z0Var, h3.g gVar) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        kotlin.jvm.internal.o.g(brush, "brush");
        canvas.c();
        ArrayList arrayList = (ArrayList) this.f388518h;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            m mVar = (m) arrayList.get(i16);
            e3.c cVar = (e3.c) mVar.f388570a;
            cVar.getClass();
            e3.f fVar = cVar.f218079a.f218088c;
            long j16 = cVar.f218081c;
            fVar.a(brush, z1.l.a(i3.c.h(j16), cVar.b()));
            fVar.c(z0Var);
            fVar.d(gVar);
            Canvas canvas2 = a2.c.f688a;
            Canvas canvas3 = ((a2.b) canvas).f684a;
            x2.t tVar = cVar.f218082d;
            if (tVar.f419512a) {
                canvas3.save();
                canvas3.clipRect(0.0f, 0.0f, i3.c.h(j16), cVar.b());
            }
            tVar.f(canvas3);
            if (tVar.f419512a) {
                canvas3.restore();
            }
            canvas.g(0.0f, ((e3.c) mVar.f388570a).b());
        }
        canvas.b();
    }

    public final void b(a2.u canvas, long j16, a2.z0 z0Var, h3.g gVar) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        canvas.c();
        ArrayList arrayList = (ArrayList) this.f388518h;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            m mVar = (m) arrayList.get(i16);
            e3.c cVar = (e3.c) mVar.f388570a;
            cVar.getClass();
            e3.f fVar = cVar.f218079a.f218088c;
            fVar.b(j16);
            fVar.c(z0Var);
            fVar.d(gVar);
            Canvas canvas2 = a2.c.f688a;
            Canvas canvas3 = ((a2.b) canvas).f684a;
            x2.t tVar = cVar.f218082d;
            if (tVar.f419512a) {
                canvas3.save();
                canvas3.clipRect(0.0f, 0.0f, i3.c.h(cVar.f218081c), cVar.b());
            }
            tVar.f(canvas3);
            if (tVar.f419512a) {
                canvas3.restore();
            }
            canvas.g(0.0f, ((e3.c) mVar.f388570a).b());
        }
        canvas.b();
    }

    public final void c(int i16) {
        j jVar = this.f388511a;
        boolean z16 = false;
        if (i16 >= 0 && i16 <= jVar.f388545a.f388478d.length()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        throw new IllegalArgumentException(("offset(" + i16 + ") is out of bounds [0, " + jVar.f388545a.length() + ']').toString());
    }

    public final void d(int i16) {
        boolean z16 = false;
        if (i16 >= 0 && i16 < this.f388516f) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        throw new IllegalArgumentException(("lineIndex(" + i16 + ") is out of bounds [0, " + i16 + ')').toString());
    }
}
