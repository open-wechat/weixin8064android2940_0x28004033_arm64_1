package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.kw1;

/* loaded from: classes3.dex */
public final class oj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f112714d;

    /* renamed from: e, reason: collision with root package name */
    public Object f112715e;

    /* renamed from: f, reason: collision with root package name */
    public Object f112716f;

    /* renamed from: g, reason: collision with root package name */
    public int f112717g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f112718h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ uj f112719i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f112720m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ kw1 f112721n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ j82.a f112722o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj(uj ujVar, boolean z16, kw1 kw1Var, j82.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f112719i = ujVar;
        this.f112720m = z16;
        this.f112721n = kw1Var;
        this.f112722o = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        oj ojVar = new oj(this.f112719i, this.f112720m, this.f112721n, this.f112722o, continuation);
        ojVar.f112718h = obj;
        return ojVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((oj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b2, code lost:
    
        if ((r21 == null || r21.isEmpty()) == false) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x025f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028c A[Catch: CancellationException -> 0x0345, TryCatch #0 {CancellationException -> 0x0345, blocks: (B:18:0x0059, B:105:0x0264, B:111:0x0286, B:113:0x028c, B:115:0x02a4, B:117:0x02aa, B:119:0x02b5, B:121:0x02db, B:114:0x0294, B:108:0x026d, B:110:0x0275, B:21:0x0070, B:24:0x0085, B:26:0x009b, B:27:0x00a0, B:30:0x00c7, B:34:0x00d3, B:40:0x00f8, B:42:0x0120, B:44:0x012b, B:47:0x013a, B:49:0x0140, B:51:0x014a, B:56:0x0159, B:60:0x0162, B:64:0x0171, B:68:0x017e, B:70:0x0188, B:75:0x0192, B:79:0x01a8, B:85:0x01b4, B:87:0x01c7, B:89:0x01df, B:93:0x01fe, B:99:0x0229, B:35:0x00e0, B:39:0x00ec), top: B:144:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0294 A[Catch: CancellationException -> 0x0345, TryCatch #0 {CancellationException -> 0x0345, blocks: (B:18:0x0059, B:105:0x0264, B:111:0x0286, B:113:0x028c, B:115:0x02a4, B:117:0x02aa, B:119:0x02b5, B:121:0x02db, B:114:0x0294, B:108:0x026d, B:110:0x0275, B:21:0x0070, B:24:0x0085, B:26:0x009b, B:27:0x00a0, B:30:0x00c7, B:34:0x00d3, B:40:0x00f8, B:42:0x0120, B:44:0x012b, B:47:0x013a, B:49:0x0140, B:51:0x014a, B:56:0x0159, B:60:0x0162, B:64:0x0171, B:68:0x017e, B:70:0x0188, B:75:0x0192, B:79:0x01a8, B:85:0x01b4, B:87:0x01c7, B:89:0x01df, B:93:0x01fe, B:99:0x0229, B:35:0x00e0, B:39:0x00ec), top: B:144:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02aa A[Catch: CancellationException -> 0x0345, TryCatch #0 {CancellationException -> 0x0345, blocks: (B:18:0x0059, B:105:0x0264, B:111:0x0286, B:113:0x028c, B:115:0x02a4, B:117:0x02aa, B:119:0x02b5, B:121:0x02db, B:114:0x0294, B:108:0x026d, B:110:0x0275, B:21:0x0070, B:24:0x0085, B:26:0x009b, B:27:0x00a0, B:30:0x00c7, B:34:0x00d3, B:40:0x00f8, B:42:0x0120, B:44:0x012b, B:47:0x013a, B:49:0x0140, B:51:0x014a, B:56:0x0159, B:60:0x0162, B:64:0x0171, B:68:0x017e, B:70:0x0188, B:75:0x0192, B:79:0x01a8, B:85:0x01b4, B:87:0x01c7, B:89:0x01df, B:93:0x01fe, B:99:0x0229, B:35:0x00e0, B:39:0x00ec), top: B:144:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02db A[Catch: CancellationException -> 0x0345, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0345, blocks: (B:18:0x0059, B:105:0x0264, B:111:0x0286, B:113:0x028c, B:115:0x02a4, B:117:0x02aa, B:119:0x02b5, B:121:0x02db, B:114:0x0294, B:108:0x026d, B:110:0x0275, B:21:0x0070, B:24:0x0085, B:26:0x009b, B:27:0x00a0, B:30:0x00c7, B:34:0x00d3, B:40:0x00f8, B:42:0x0120, B:44:0x012b, B:47:0x013a, B:49:0x0140, B:51:0x014a, B:56:0x0159, B:60:0x0162, B:64:0x0171, B:68:0x017e, B:70:0x0188, B:75:0x0192, B:79:0x01a8, B:85:0x01b4, B:87:0x01c7, B:89:0x01df, B:93:0x01fe, B:99:0x0229, B:35:0x00e0, B:39:0x00ec), top: B:144:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0322 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x033a A[Catch: CancellationException -> 0x0346, TryCatch #2 {CancellationException -> 0x0346, blocks: (B:9:0x0025, B:130:0x0323, B:132:0x033a, B:135:0x0341, B:127:0x02f8, B:101:0x0242), top: B:144:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0341 A[Catch: CancellationException -> 0x0346, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0346, blocks: (B:9:0x0025, B:130:0x0323, B:132:0x033a, B:135:0x0341, B:127:0x02f8, B:101:0x0242), top: B:144:0x0017 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.internal.h0] */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r7v0, types: [int] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) {
        /*
            Method dump skipped, instructions count: 859
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.oj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
