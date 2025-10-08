package com.tencent.mm.plugin.ting.uic;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f164774d;

    /* renamed from: e */
    public Object f164775e;

    /* renamed from: f */
    public Object f164776f;

    /* renamed from: g */
    public Object f164777g;

    /* renamed from: h */
    public boolean f164778h;

    /* renamed from: i */
    public int f164779i;

    /* renamed from: m */
    public final /* synthetic */ e0 f164780m;

    /* renamed from: n */
    public final /* synthetic */ Continuation f164781n;

    /* renamed from: o */
    public final /* synthetic */ boolean f164782o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(e0 e0Var, Continuation continuation, boolean z16, Continuation continuation2) {
        super(2, continuation2);
        this.f164780m = e0Var;
        this.f164781n = continuation;
        this.f164782o = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f164780m, this.f164781n, this.f164782o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x006c -> B:39:0x0075). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ting.uic.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
