package rq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f348341d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348342e;

    /* renamed from: f, reason: collision with root package name */
    public int f348343f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c5 f348344g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(c5 c5Var, Continuation continuation) {
        super(2, continuation);
        this.f348344g = c5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t1(this.f348344g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f A[LOOP:0: B:26:0x0079->B:28:0x007f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095 A[LOOP:1: B:30:0x008f->B:32:0x0095, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e8 A[Catch: all -> 0x017f, Exception -> 0x0181, TryCatch #0 {Exception -> 0x0181, blocks: (B:10:0x0028, B:11:0x002d, B:50:0x0151, B:52:0x015b, B:53:0x0162, B:12:0x0032, B:44:0x00f2, B:46:0x00fa, B:47:0x0108, B:13:0x0037, B:39:0x00d2, B:41:0x00e8, B:16:0x0044, B:36:0x00b4, B:33:0x009f), top: B:76:0x000a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa A[Catch: all -> 0x017f, Exception -> 0x0181, TryCatch #0 {Exception -> 0x0181, blocks: (B:10:0x0028, B:11:0x002d, B:50:0x0151, B:52:0x015b, B:53:0x0162, B:12:0x0032, B:44:0x00f2, B:46:0x00fa, B:47:0x0108, B:13:0x0037, B:39:0x00d2, B:41:0x00e8, B:16:0x0044, B:36:0x00b4, B:33:0x009f), top: B:76:0x000a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0150 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015b A[Catch: all -> 0x017f, Exception -> 0x0181, TryCatch #0 {Exception -> 0x0181, blocks: (B:10:0x0028, B:11:0x002d, B:50:0x0151, B:52:0x015b, B:53:0x0162, B:12:0x0032, B:44:0x00f2, B:46:0x00fa, B:47:0x0108, B:13:0x0037, B:39:0x00d2, B:41:0x00e8, B:16:0x0044, B:36:0x00b4, B:33:0x009f), top: B:76:0x000a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0174 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017e A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rq0.t1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
