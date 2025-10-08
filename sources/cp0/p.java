package cp0;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f204961d;

    /* renamed from: e, reason: collision with root package name */
    public Object f204962e;

    /* renamed from: f, reason: collision with root package name */
    public Object f204963f;

    /* renamed from: g, reason: collision with root package name */
    public int f204964g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i1 f204965h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f204966i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(i1 i1Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f204965h = i1Var;
        this.f204966i = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f204965h, this.f204966i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009d A[Catch: all -> 0x0107, TRY_LEAVE, TryCatch #2 {all -> 0x0107, blocks: (B:23:0x0092, B:26:0x009d, B:32:0x00b1, B:37:0x00be, B:36:0x00bc), top: B:71:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fd A[Catch: all -> 0x0027, TryCatch #3 {all -> 0x0027, blocks: (B:7:0x0022, B:43:0x00f1, B:45:0x00fd, B:46:0x0100), top: B:73:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0134  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cp0.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
