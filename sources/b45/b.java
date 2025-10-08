package b45;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f11975d;

    /* renamed from: e */
    public Object f11976e;

    /* renamed from: f */
    public Object f11977f;

    /* renamed from: g */
    public int f11978g;

    /* renamed from: h */
    public /* synthetic */ Object f11979h;

    /* renamed from: i */
    public final /* synthetic */ List f11980i;

    /* renamed from: m */
    public final /* synthetic */ String f11981m;

    /* renamed from: n */
    public final /* synthetic */ c f11982n;

    /* renamed from: o */
    public final /* synthetic */ di5.l f11983o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(List list, String str, c cVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f11980i = list;
        this.f11981m = str;
        this.f11982n = cVar;
        this.f11983o = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(this.f11980i, this.f11981m, this.f11982n, this.f11983o, continuation);
        bVar.f11979h = obj;
        return bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02dc  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b45.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
