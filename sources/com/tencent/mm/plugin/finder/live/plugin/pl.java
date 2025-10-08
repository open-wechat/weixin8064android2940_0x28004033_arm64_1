package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class pl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f107861d;

    /* renamed from: e, reason: collision with root package name */
    public int f107862e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ul f107863f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z52.h f107864g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f107865h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f107866i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f107867m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl(ul ulVar, z52.h hVar, boolean z16, kotlin.jvm.internal.h0 h0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f107863f = ulVar;
        this.f107864g = hVar;
        this.f107865h = z16;
        this.f107866i = h0Var;
        this.f107867m = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new pl(this.f107863f, this.f107864g, this.f107865h, this.f107866i, this.f107867m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((pl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0323 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0342 A[PHI: r2 r4 r17 r20
  0x0342: PHI (r2v59 boolean) = (r2v3 boolean), (r2v72 boolean) binds: [B:141:0x033b, B:139:0x0338] A[DONT_GENERATE, DONT_INLINE]
  0x0342: PHI (r4v22 boolean) = (r4v8 boolean), (r4v23 boolean) binds: [B:141:0x033b, B:139:0x0338] A[DONT_GENERATE, DONT_INLINE]
  0x0342: PHI (r17v2 ??) = (r17v0 ??), (r17v3 ??) binds: [B:141:0x033b, B:139:0x0338] A[DONT_GENERATE, DONT_INLINE]
  0x0342: PHI (r20v10 java.lang.String) = (r20v0 java.lang.String), (r20v11 java.lang.String) binds: [B:141:0x033b, B:139:0x0338] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e4  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Object] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 1076
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.pl.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
