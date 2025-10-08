package of5;

import com.tencent.shadow.dynamic.host.EnterCallback;
import com.tencent.shadow.dynamic.host.ErrorInfo;
import com.tencent.wva.hostsdk.WVAException;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import ph5.q0;

/* loaded from: classes14.dex */
public final class m implements EnterCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f319393a;

    public m(Continuation continuation) {
        this.f319393a = continuation;
    }

    @Override // com.tencent.shadow.dynamic.host.EnterCallback
    public final void onComplete(ErrorInfo errorInfo, Object obj) {
        boolean zIsOk = errorInfo.isOk();
        Continuation continuation = this.f319393a;
        if (!zIsOk) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(WVAException.Companion.a(errorInfo, obj))));
            return;
        }
        if (obj == null ? true : obj instanceof Map) {
            Object obj2 = (Map) obj;
            if (obj2 == null) {
                obj2 = q0.f327432d;
            }
            continuation.resumeWith(Result.m311constructorimpl(obj2));
            return;
        }
        Result.Companion companion2 = Result.INSTANCE;
        nf5.g gVar = WVAException.Companion;
        ErrorInfo errorInfo2 = nf5.f.f310974a;
        continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(gVar.a(nf5.f.f310974a, obj))));
    }
}
