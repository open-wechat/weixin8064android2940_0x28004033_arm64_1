package jk1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.rf3;

/* loaded from: classes3.dex */
public final class k implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f280512a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f280513b;

    public k(m mVar, Continuation continuation) {
        this.f280512a = mVar;
        this.f280513b = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        rf3 rf3Var = (rf3) fVar.f66523d;
        this.f280512a.getClass();
        m2.j("BizPCSettingCgiServe", "runGetCgi: " + i16 + ", " + i17, null);
        Continuation continuation = this.f280513b;
        if (i16 == 0 && i17 == 0) {
            continuation.resumeWith(Result.m311constructorimpl(rf3Var));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return f0.f319900a;
    }
}
