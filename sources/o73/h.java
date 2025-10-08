package o73;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f317144d;

    /* renamed from: e, reason: collision with root package name */
    public Object f317145e;

    /* renamed from: f, reason: collision with root package name */
    public Object f317146f;

    /* renamed from: g, reason: collision with root package name */
    public Object f317147g;

    /* renamed from: h, reason: collision with root package name */
    public int f317148h;

    /* renamed from: i, reason: collision with root package name */
    public int f317149i;

    /* renamed from: m, reason: collision with root package name */
    public int f317150m;

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f317151n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f317152o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ s50.e f317153p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, s50.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f317152o = str;
        this.f317153p = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f317152o, this.f317153p, continuation);
        hVar.f317151n = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0153  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o73.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
