package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n30 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f112577d;

    /* renamed from: e, reason: collision with root package name */
    public int f112578e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v30 f112579f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f112580g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n30(v30 v30Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f112579f = v30Var;
        this.f112580g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n30(this.f112579f, this.f112580g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n30) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:11:0x0044, B:28:0x014f], limit reached: 40 */
    /* JADX WARN: Path cross not found for [B:28:0x014f, B:11:0x0044], limit reached: 40 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01dc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x01d5 -> B:38:0x01d7). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.n30.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
