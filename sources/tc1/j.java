package tc1;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ij6;
import wq4.p07;

/* loaded from: classes4.dex */
public final class j implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f363516d;

    public j(Continuation continuation) {
        this.f363516d = continuation;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        m2.j("MicroMsg.AppBrand.CgiRevokeUserInfoAuthorize", "callback, errType: " + i16 + ", errCode: " + i17 + ", errMsg: " + str, null);
        Continuation continuation = this.f363516d;
        if (i16 != 0 || i17 != 0) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("Server Framework Error(errType: " + i16 + ", errCode: " + i17 + ", errMsg: " + str + ')'))));
            return 0;
        }
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        p07 p07Var = fVar instanceof p07 ? (p07) fVar : null;
        if (p07Var == null) {
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("Client Framework Error(resp is null)"))));
            return 0;
        }
        ij6 ij6Var = p07Var.f406951d;
        int i18 = ij6Var.f401653d;
        String str2 = ij6Var.f401654e;
        m2.j("MicroMsg.AppBrand.CgiRevokeUserInfoAuthorize", "callback, logicErrCode: " + i18 + ", logicErrMsg: " + str2, null);
        if (i18 == 0) {
            Result.Companion companion3 = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
            return 0;
        }
        Result.Companion companion4 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new IOException("Server Logic Error(logicErrCode: " + i18 + ", logicErrMsg: " + str2 + ')'))));
        return 0;
    }
}
