package vi1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.wx;

/* loaded from: classes4.dex */
public final class q implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f382167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f382168b;

    public q(s sVar, Continuation continuation) {
        this.f382167a = sVar;
        this.f382168b = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        wx wxVar = (wx) fVar.f66523d;
        this.f382167a.getClass();
        m2.j("BizCommonSchemeUrlCgiServe", "CheckExternalUrlCgi: " + i16 + ", " + i17, null);
        Continuation continuation = this.f382168b;
        if (i16 == 0 && i17 == 0) {
            continuation.resumeWith(Result.m311constructorimpl(wxVar));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return f0.f319900a;
    }
}
