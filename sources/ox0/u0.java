package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import wq4.vw;

/* loaded from: classes3.dex */
public final class u0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f322969a;

    public u0(Continuation continuation) {
        this.f322969a = continuation;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        m2.j("MicroMsg.OpenIMKefuConfirmController", "checkAppBrandBindState errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        Continuation continuation = this.f322969a;
        if (i16 != 0 || i17 != 0) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(new oh5.l(6, "check failed")));
            return;
        }
        if ((oVar != null ? oVar.f66621b.f66604a : null) instanceof vw) {
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.CheckAppCustomerServiceBindResponse");
            vw vwVar = (vw) fVar;
            m2.j("MicroMsg.OpenIMKefuConfirmController", "checkAppBrandBindState bindState: %s", Integer.valueOf(vwVar.f412917d));
            if (vwVar.f412917d == 1) {
                Result.Companion companion2 = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(new oh5.l(0, "")));
            } else {
                Result.Companion companion3 = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(new oh5.l(6, "not bind")));
            }
        }
    }
}
