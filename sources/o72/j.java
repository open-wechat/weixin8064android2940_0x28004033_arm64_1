package o72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f317082d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f317083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f317084f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f317085g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(q qVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f317084f = qVar;
        this.f317085g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j jVar = new j(this.f317084f, this.f317085g, continuation);
        jVar.f317083e = obj;
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o72.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
