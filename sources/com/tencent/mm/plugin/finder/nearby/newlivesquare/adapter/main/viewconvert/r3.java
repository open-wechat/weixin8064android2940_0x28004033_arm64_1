package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f114970d;

    /* renamed from: e */
    public final /* synthetic */ t3 f114971e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f114972f;

    /* renamed from: g */
    public final /* synthetic */ ug2.g0 f114973g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(t3 t3Var, c75.s0 s0Var, ug2.g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f114971e = t3Var;
        this.f114972f = s0Var;
        this.f114973g = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r3(this.f114971e, this.f114972f, this.f114973g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ba A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0147 -> B:57:0x0024). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.r3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
