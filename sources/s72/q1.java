package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f353238d;

    /* renamed from: e, reason: collision with root package name */
    public Object f353239e;

    /* renamed from: f, reason: collision with root package name */
    public Object f353240f;

    /* renamed from: g, reason: collision with root package name */
    public Object f353241g;

    /* renamed from: h, reason: collision with root package name */
    public Object f353242h;

    /* renamed from: i, reason: collision with root package name */
    public Object f353243i;

    /* renamed from: m, reason: collision with root package name */
    public int f353244m;

    /* renamed from: n, reason: collision with root package name */
    public int f353245n;

    /* renamed from: o, reason: collision with root package name */
    public int f353246o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ r1 f353247p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var, Continuation continuation) {
        super(2, continuation);
        this.f353247p = r1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f353247p, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x027e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0299  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x027f -> B:92:0x0283). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.q1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
