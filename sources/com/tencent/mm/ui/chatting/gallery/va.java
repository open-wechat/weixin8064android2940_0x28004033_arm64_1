package com.tencent.mm.ui.chatting.gallery;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class va extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ h0 f189444d;

    /* renamed from: e */
    public final /* synthetic */ tt.b0 f189445e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(h0 h0Var, tt.b0 b0Var, Continuation continuation) {
        super(2, continuation);
        this.f189444d = h0Var;
        this.f189445e = b0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new va(this.f189444d, this.f189445e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((va) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Boolean bool;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        h0 h0Var = this.f189444d;
        tt.b0 result = this.f189445e;
        q qVar = (q) h0Var;
        qVar.getClass();
        kotlin.jvm.internal.o.g(result, "result");
        com.tencent.mm.sdk.platformtools.m2.j(qVar.f189263e, "[process] mediaId=" + qVar.f189261c + ", reportMediaType=" + qVar.f189262d + ", result=" + result, null);
        if (result.f366870a != 0) {
            return Boolean.FALSE;
        }
        synchronized (q.class) {
            long jL = com.tencent.mm.vfs.w6.l(result.f366872c);
            if (jL == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(qVar.f189263e, "[process] tmpFileLen is 0, mediaId=" + qVar.f189261c, null);
                bool = Boolean.FALSE;
            } else if (com.tencent.mm.vfs.w6.d(result.f366872c, qVar.f189260b, false) <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e(qVar.f189263e, "[process] copyFile error, tempPath=" + result.f366872c + ", fullPath=" + qVar.f189260b + ", mediaId = " + qVar.f189261c, null);
                bool = Boolean.FALSE;
            } else {
                String strV0 = qVar.f189259a.V0();
                kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
                ((rd5.t0) rd5.t0.f344539d).q(new yg1.k(strV0, qVar.f189259a.getCreateTime()), "RoamBackup.MediaPullObserver");
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.c(31328, Integer.valueOf(qVar.f189262d), 1, Integer.valueOf(result.f366871b), 0, Long.valueOf(jL));
                if (qVar.f189259a.C2()) {
                    com.tencent.mm.storage.i8 i8Var = qVar.f189259a;
                    i8Var.f253141J = 0;
                    i8Var.f253154r = true;
                    vl1.x.f384279a.o(i8Var.getMsgId());
                    ((com.tencent.mm.storage.k8) nt0.n8.b().v()).sb(qVar.f189259a.getMsgId(), qVar.f189259a);
                    fVar.c(31328, Integer.valueOf(qVar.f189262d), 2, Integer.valueOf(result.f366871b), 0, Long.valueOf(jL));
                    com.tencent.mm.sdk.platformtools.m2.j(qVar.f189263e, "[process] report31328 deviceType=" + result.f366871b + ", tmpFileLen=" + jL + ", mediaId=" + qVar.f189261c, null);
                    bool = Boolean.TRUE;
                } else {
                    bool = Boolean.FALSE;
                }
            }
        }
        return bool;
    }
}
