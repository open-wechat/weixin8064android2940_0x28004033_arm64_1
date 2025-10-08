package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f348449e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f348450f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f348451g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(c5 c5Var, boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f348449e = c5Var;
        this.f348450f = z16;
        this.f348451g = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w4(this.f348449e, this.f348450f, this.f348451g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ee A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010c A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:69:0x0102, B:71:0x010c, B:73:0x011a, B:75:0x0127, B:74:0x0122, B:76:0x0138, B:78:0x0140, B:79:0x0148, B:82:0x014d, B:86:0x0155, B:89:0x015a, B:92:0x0163, B:95:0x0166, B:96:0x0167, B:85:0x0154, B:98:0x0169, B:99:0x016a, B:100:0x016b, B:87:0x0156, B:91:0x015c, B:80:0x0149, B:84:0x014f), top: B:112:0x0102, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0140 A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:69:0x0102, B:71:0x010c, B:73:0x011a, B:75:0x0127, B:74:0x0122, B:76:0x0138, B:78:0x0140, B:79:0x0148, B:82:0x014d, B:86:0x0155, B:89:0x015a, B:92:0x0163, B:95:0x0166, B:96:0x0167, B:85:0x0154, B:98:0x0169, B:99:0x016a, B:100:0x016b, B:87:0x0156, B:91:0x015c, B:80:0x0149, B:84:0x014f), top: B:112:0x0102, inners: #1, #2 }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.w4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
