package sr2;

import android.content.Context;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f358315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f358316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f358317f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f358318g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f358319h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, di5.l lVar, boolean z16, Context context, Continuation continuation) {
        super(2, continuation);
        this.f358316e = str;
        this.f358317f = lVar;
        this.f358318g = z16;
        this.f358319h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f358316e, this.f358317f, this.f358318g, this.f358319h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0130  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sr2.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
