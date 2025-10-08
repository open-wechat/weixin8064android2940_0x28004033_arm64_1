package f1;

import java.util.List;

/* loaded from: classes12.dex */
public final class k3 {

    /* renamed from: a */
    public final w2.d f225143a;

    /* renamed from: b */
    public final w2.o1 f225144b;

    /* renamed from: c */
    public final int f225145c;

    /* renamed from: d */
    public final boolean f225146d;

    /* renamed from: e */
    public final int f225147e;

    /* renamed from: f */
    public final i3.f f225148f;

    /* renamed from: g */
    public final b3.g f225149g;

    /* renamed from: h */
    public final List f225150h;

    /* renamed from: i */
    public w2.j f225151i;

    /* renamed from: j */
    public i3.s f225152j;

    public k3(w2.d dVar, w2.o1 o1Var, int i16, boolean z16, int i17, i3.f fVar, b3.g gVar, List list, kotlin.jvm.internal.i iVar) {
        this.f225143a = dVar;
        this.f225144b = o1Var;
        this.f225145c = i16;
        this.f225146d = z16;
        this.f225147e = i17;
        this.f225148f = fVar;
        this.f225149g = gVar;
        this.f225150h = list;
        if (!(i16 > 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final w2.k1 a(long r31, i3.s r33, w2.k1 r34) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.k3.a(long, i3.s, w2.k1):w2.k1");
    }

    public final void b(i3.s layoutDirection) {
        kotlin.jvm.internal.o.g(layoutDirection, "layoutDirection");
        w2.j jVar = this.f225151i;
        if (jVar == null || layoutDirection != this.f225152j || jVar.a()) {
            this.f225152j = layoutDirection;
            jVar = new w2.j(this.f225143a, w2.p1.a(this.f225144b, layoutDirection), this.f225150h, this.f225148f, this.f225149g);
        }
        this.f225151i = jVar;
    }

    public /* synthetic */ k3(w2.d dVar, w2.o1 o1Var, int i16, boolean z16, int i17, i3.f fVar, b3.g gVar, List list, int i18, kotlin.jvm.internal.i iVar) {
        this(dVar, o1Var, (i18 & 4) != 0 ? Integer.MAX_VALUE : i16, (i18 & 8) != 0 ? true : z16, (i18 & 16) != 0 ? 1 : i17, fVar, gVar, (i18 & 128) != 0 ? ph5.p0.f327427d : list, null);
    }
}
