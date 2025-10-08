package bl1;

import com.tencent.mm.modelbase.f;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.nr3;

/* loaded from: classes.dex */
public final class b implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f16914a;

    public b(Continuation continuation) {
        this.f16914a = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        f fVar = (f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        nr3 nr3Var = (nr3) fVar.f66523d;
        m2.j("BrandServiceManageCgiServe", "runCgi: " + i16 + ", " + i17, null);
        Continuation continuation = this.f16914a;
        if (i16 == 0 && i17 == 0) {
            continuation.resumeWith(Result.m311constructorimpl(nr3Var));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return f0.f319900a;
    }
}
