package o73;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f317127d;

    /* renamed from: e, reason: collision with root package name */
    public Object f317128e;

    /* renamed from: f, reason: collision with root package name */
    public Object f317129f;

    /* renamed from: g, reason: collision with root package name */
    public Object f317130g;

    /* renamed from: h, reason: collision with root package name */
    public Object f317131h;

    /* renamed from: i, reason: collision with root package name */
    public Object f317132i;

    /* renamed from: m, reason: collision with root package name */
    public int f317133m;

    /* renamed from: n, reason: collision with root package name */
    public int f317134n;

    /* renamed from: o, reason: collision with root package name */
    public int f317135o;

    /* renamed from: p, reason: collision with root package name */
    public /* synthetic */ Object f317136p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.p f317137q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f317138r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ float[] f317139s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(di5.p pVar, String str, float[] fArr, Continuation continuation) {
        super(2, continuation);
        this.f317137q = pVar;
        this.f317138r = str;
        this.f317139s = fArr;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f317137q, this.f317138r, this.f317139s, continuation);
        eVar.f317136p = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x025f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o73.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
