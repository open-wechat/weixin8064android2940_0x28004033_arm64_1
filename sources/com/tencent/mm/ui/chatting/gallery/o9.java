package com.tencent.mm.ui.chatting.gallery;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class o9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f189225d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f189226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w9 f189227f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d74.d f189228g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(w9 w9Var, d74.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f189227f = w9Var;
        this.f189228g = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o9 o9Var = new o9(this.f189227f, this.f189228g, continuation);
        o9Var.f189226e = obj;
        return o9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:16:0x0049, B:56:0x0192], limit reached: 71 */
    /* JADX WARN: Path cross not found for [B:33:0x00c4, B:55:0x0190], limit reached: 71 */
    /* JADX WARN: Path cross not found for [B:56:0x0192, B:16:0x0049], limit reached: 71 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0209  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0034 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 524
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.o9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
