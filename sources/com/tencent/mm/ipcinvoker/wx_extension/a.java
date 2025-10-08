package com.tencent.mm.ipcinvoker.wx_extension;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.yf5;

/* loaded from: classes8.dex */
public final class a implements v {

    /* renamed from: a */
    public final /* synthetic */ c f64414a;

    /* renamed from: b */
    public final /* synthetic */ kotlinx.coroutines.q f64415b;

    /* renamed from: c */
    public final /* synthetic */ c65.c f64416c;

    public a(c cVar, kotlinx.coroutines.q qVar, c65.c cVar2) {
        this.f64414a = cVar;
        this.f64415b = qVar;
        this.f64416c = cVar2;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        String msg = "runCgi onTerminate, errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str;
        c cVar = this.f64414a;
        cVar.getClass();
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j(cVar.b() + "[Cgi][" + cVar.hashCode() + ']', msg, null);
        com.tencent.mm.modelbase.n nVar = oVar.f66621b;
        cVar.f64422c = nVar != null ? nVar.getProfile() : null;
        kotlinx.coroutines.q qVar = this.f64415b;
        if (i16 == 0 && i17 == 0) {
            if (((kotlinx.coroutines.r) qVar).m()) {
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type RESPONSE of com.tencent.mm.ipcinvoker.wx_extension.Cgi.send$lambda$2");
                qVar.resumeWith(Result.m311constructorimpl((yf5) fVar));
            }
        } else if (((kotlinx.coroutines.r) qVar).m()) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new d(i16, i17, str, cVar))));
        }
        this.f64416c.dead();
    }
}
