package d1;

import di5.l;
import ki5.v;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import u2.l0;
import u2.o0;

/* loaded from: classes12.dex */
public final class h extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2.h f207410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2.a f207411e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f207412f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f207413g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(u2.h hVar, v2.a aVar, boolean z16, di5.a aVar2) {
        super(1);
        this.f207410d = hVar;
        this.f207411e = aVar;
        this.f207412f = z16;
        this.f207413g = aVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o0 semantics = (o0) obj;
        o.g(semantics, "$this$semantics");
        u2.h hVar = this.f207410d;
        if (hVar != null) {
            l0.f(semantics, hVar.f369020a);
        }
        v[] vVarArr = l0.f369072a;
        v2.a aVar = this.f207411e;
        o.g(aVar, "<set-?>");
        l0.f369083l.a(semantics, l0.f369072a[15], aVar);
        l0.b(semantics, null, new g(this.f207413g));
        if (!this.f207412f) {
            l0.a(semantics);
        }
        return f0.f319900a;
    }
}
