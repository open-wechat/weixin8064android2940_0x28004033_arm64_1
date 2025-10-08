package lj5;

import java.util.HashMap;
import java.util.List;
import ti5.x1;

/* loaded from: classes14.dex */
public final class s extends r {

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f298472b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f298473c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti5.g f298474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sj5.b f298475e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f298476f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x1 f298477g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, ti5.g gVar, sj5.b bVar, List list, x1 x1Var) {
        super(tVar);
        this.f298473c = tVar;
        this.f298474d = gVar;
        this.f298475e = bVar;
        this.f298476f = list;
        this.f298477g = x1Var;
        this.f298472b = new HashMap();
    }

    @Override // lj5.m0
    public void a() {
        HashMap arguments = this.f298472b;
        t tVar = this.f298473c;
        tVar.getClass();
        sj5.b annotationClassId = this.f298475e;
        kotlin.jvm.internal.o.g(annotationClassId, "annotationClassId");
        kotlin.jvm.internal.o.g(arguments, "arguments");
        boolean zP = false;
        if (kotlin.jvm.internal.o.b(annotationClassId, pi5.a.f327721b)) {
            Object obj = arguments.get(sj5.g.k("value"));
            yj5.x xVar = obj instanceof yj5.x ? (yj5.x) obj : null;
            if (xVar != null) {
                Object obj2 = xVar.f437457a;
                yj5.v vVar = obj2 instanceof yj5.v ? (yj5.v) obj2 : null;
                if (vVar != null) {
                    zP = tVar.p(vVar.f437472a.f437455a);
                }
            }
        }
        if (zP || tVar.p(annotationClassId)) {
            return;
        }
        this.f298476f.add(new ui5.d(this.f298474d.k(), arguments, this.f298477g));
    }

    @Override // lj5.r
    public void g(sj5.g gVar, yj5.g value) {
        kotlin.jvm.internal.o.g(value, "value");
        if (gVar != null) {
            this.f298472b.put(gVar, value);
        }
    }
}
