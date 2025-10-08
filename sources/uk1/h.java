package uk1;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.l96;

/* loaded from: classes6.dex */
public final class h extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f373577d;

    /* renamed from: e, reason: collision with root package name */
    public int f373578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l96 f373579f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f373580g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f373581h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l96 l96Var, int i16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f373579f = l96Var;
        this.f373580g = i16;
        this.f373581h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f373579f, this.f373580g, this.f373581h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0205  */
    /* JADX WARN: Type inference failed for: r1v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1829
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk1.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
