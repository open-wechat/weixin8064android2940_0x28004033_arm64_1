package jk1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wq4.hq5;

/* loaded from: classes3.dex */
public final class l implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f280514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f280515b;

    public l(m mVar, Continuation continuation) {
        this.f280514a = mVar;
        this.f280515b = continuation;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        hq5 hq5Var = (hq5) fVar.f66523d;
        this.f280514a.getClass();
        m2.j("BizPCSettingCgiServe", "runSetCgi: " + i16 + ", " + i17, null);
        Continuation continuation = this.f280515b;
        if (i16 == 0 && i17 == 0) {
            continuation.resumeWith(Result.m311constructorimpl(hq5Var));
        } else {
            continuation.resumeWith(Result.m311constructorimpl(null));
        }
        return f0.f319900a;
    }
}
