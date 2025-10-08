package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class rl extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108150d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f108151e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ul f108152f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z52.h f108153g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl(ul ulVar, z52.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f108152f = ulVar;
        this.f108153g = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        rl rlVar = new rl(this.f108152f, this.f108153g, continuation);
        rlVar.f108151e = obj;
        return rlVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((rl) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e6, code lost:
    
        return r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0022 A[SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.rl.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
