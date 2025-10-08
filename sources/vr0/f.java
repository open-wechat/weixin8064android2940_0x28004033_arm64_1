package vr0;

import di5.p;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wr0.o;

/* loaded from: classes6.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f385595d;

    /* renamed from: e, reason: collision with root package name */
    public Object f385596e;

    /* renamed from: f, reason: collision with root package name */
    public Object f385597f;

    /* renamed from: g, reason: collision with root package name */
    public Object f385598g;

    /* renamed from: h, reason: collision with root package name */
    public int f385599h;

    /* renamed from: i, reason: collision with root package name */
    public int f385600i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f385601m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ List f385602n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ wr0.p f385603o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Map f385604p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ o f385605q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(List list, wr0.p pVar, Map map, o oVar, Continuation continuation) {
        super(2, continuation);
        this.f385602n = list;
        this.f385603o = pVar;
        this.f385604p = map;
        this.f385605q = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f385602n, this.f385603o, this.f385604p, this.f385605q, continuation);
        fVar.f385601m = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0218  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x01d9 -> B:41:0x01dc). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 634
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vr0.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
