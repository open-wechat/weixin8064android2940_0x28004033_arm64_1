package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes3.dex */
public final class l8 implements hb0.s0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f189102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189103e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w9 f189104f;

    public l8(kotlinx.coroutines.q qVar, com.tencent.mm.storage.i8 i8Var, w9 w9Var) {
        this.f189102d = qVar;
        this.f189103e = i8Var;
        this.f189104f = w9Var;
    }

    @Override // hb0.s0
    public void l(hb0.p0 notifyInfo) {
        kotlin.jvm.internal.o.g(notifyInfo, "notifyInfo");
        kotlinx.coroutines.q qVar = this.f189102d;
        if (((kotlinx.coroutines.r) qVar).n()) {
            return;
        }
        com.tencent.mm.storage.i8 i8Var = this.f189103e;
        aw0.t2 t2VarS = m0.s(i8Var);
        String strD = t2VarS != null ? t2VarS.d() : null;
        String str = notifyInfo.f260401a;
        if (kotlin.jvm.internal.o.b(str, strD)) {
            w9 w9Var = this.f189104f;
            f8 f8Var = (f8) w9Var.f189497t.get(str);
            if (t2VarS == null || f8Var == null) {
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.m2.ya().y(this);
                Result.Companion companion = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("Couldn't find video info: info=" + t2VarS + ", item=" + f8Var))));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "onNotifyChange, status:" + t2VarS.f9972i, null);
            if ((!i8Var.P2() && i8Var.C2()) || t2VarS.f9972i == 198) {
                if (w9Var.H(f8Var)) {
                    co.a.makeText(w9Var.f188867d.f189142g, R.string.k78, 0).show();
                }
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.m2.ya().y(this);
                Result.Companion companion2 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("Video is expired or failed to download"))));
                return;
            }
            int iF = aw0.b3.f(t2VarS);
            int i16 = f8Var.f188912a;
            ga gaVarJ = w9Var.j(i16);
            if (w9Var.f188867d.f189142g.A7() == i16 && gaVarJ != null) {
                w9Var.K(gaVarJ, iF);
            }
            if (t2VarS.i()) {
                w9Var.H(f8Var);
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.m2.ya().y(this);
                Result.Companion companion3 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
            }
        }
    }
}
