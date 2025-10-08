package c84;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.e5;
import pp2.f5;

/* loaded from: classes9.dex */
public final class m implements e5 {

    /* renamed from: a */
    public final /* synthetic */ r f20879a;

    /* renamed from: b */
    public final /* synthetic */ f5 f20880b;

    /* renamed from: c */
    public final /* synthetic */ Continuation f20881c;

    public m(r rVar, f5 f5Var, Continuation continuation) {
        this.f20879a = rVar;
        this.f20880b = f5Var;
        this.f20881c = continuation;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        m2.j(this.f20879a.f20904l, "requestFinderData ret:" + i17 + ", type:" + i16 + ", feed:" + obj, null);
        Continuation continuation = this.f20881c;
        if (obj == null || !(obj instanceof FinderObject)) {
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new Exception("error:" + i17 + ", type:" + i16 + ", request finderObject failed"))));
            return;
        }
        r64.a aVarLb = ((w6) this.f20880b).lb((FinderObject) obj);
        if (aVarLb != null) {
            continuation.resumeWith(Result.m311constructorimpl(aVarLb));
            return;
        }
        Result.Companion companion2 = Result.INSTANCE;
        continuation.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new Exception("error:" + i17 + ", type:" + i16 + ", mediaInfo from finderObject failed"))));
    }
}
