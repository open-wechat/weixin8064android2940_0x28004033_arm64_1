package ha4;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f260346d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f260347e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f260348f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(u uVar, Continuation continuation) {
        super(2, continuation);
        this.f260348f = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r rVar = new r(this.f260348f, continuation);
        rVar.f260347e = obj;
        return rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1 A[Catch: all -> 0x010b, TryCatch #0 {all -> 0x010b, blocks: (B:6:0x0016, B:15:0x0073, B:23:0x00b1, B:25:0x00b5, B:28:0x00c5, B:30:0x00c9, B:33:0x00cf, B:34:0x00d1, B:36:0x0106, B:35:0x00ec, B:18:0x009e, B:21:0x00a3, B:11:0x0029), top: B:44:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5 A[Catch: all -> 0x010b, TRY_ENTER, TryCatch #0 {all -> 0x010b, blocks: (B:6:0x0016, B:15:0x0073, B:23:0x00b1, B:25:0x00b5, B:28:0x00c5, B:30:0x00c9, B:33:0x00cf, B:34:0x00d1, B:36:0x0106, B:35:0x00ec, B:18:0x009e, B:21:0x00a3, B:11:0x0029), top: B:44:0x000e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ec A[Catch: all -> 0x010b, TryCatch #0 {all -> 0x010b, blocks: (B:6:0x0016, B:15:0x0073, B:23:0x00b1, B:25:0x00b5, B:28:0x00c5, B:30:0x00c9, B:33:0x00cf, B:34:0x00d1, B:36:0x0106, B:35:0x00ec, B:18:0x009e, B:21:0x00a3, B:11:0x0029), top: B:44:0x000e, inners: #1 }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ha4.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
