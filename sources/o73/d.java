package o73;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f317117d;

    /* renamed from: e, reason: collision with root package name */
    public Object f317118e;

    /* renamed from: f, reason: collision with root package name */
    public Object f317119f;

    /* renamed from: g, reason: collision with root package name */
    public Object f317120g;

    /* renamed from: h, reason: collision with root package name */
    public int f317121h;

    /* renamed from: i, reason: collision with root package name */
    public int f317122i;

    /* renamed from: m, reason: collision with root package name */
    public int f317123m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f317124n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.l f317125o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f317126p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(di5.l lVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f317125o = lVar;
        this.f317126p = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f317125o, this.f317126p, continuation);
        dVar.f317124n = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0249  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o73.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
