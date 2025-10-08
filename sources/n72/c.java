package n72;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f309206d;

    /* renamed from: e */
    public boolean f309207e;

    /* renamed from: f */
    public boolean f309208f;

    /* renamed from: g */
    public int f309209g;

    /* renamed from: h */
    public /* synthetic */ Object f309210h;

    /* renamed from: i */
    public final /* synthetic */ p f309211i;

    /* renamed from: m */
    public final /* synthetic */ h0 f309212m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(p pVar, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f309211i = pVar;
        this.f309212m = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f309211i, this.f309212m, continuation);
        cVar.f309210h = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0150 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x004b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x014e -> B:77:0x0045). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n72.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
