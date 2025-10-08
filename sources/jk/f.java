package jk;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f280447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f280448e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f280449f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f280450g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i16, g gVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f280448e = i16;
        this.f280449f = gVar;
        this.f280450g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f280448e, this.f280449f, this.f280450g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
