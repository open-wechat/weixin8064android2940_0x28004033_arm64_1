package f74;

import com.tencent.mm.protocal.protobuf.FinderObject;
import gf5.sy;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes9.dex */
public final class h4 implements pp2.e5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sy f226720a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f226721b;

    public h4(sy syVar, di5.l lVar) {
        this.f226720a = syVar;
        this.f226721b = lVar;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        di5.l lVar = this.f226721b;
        if (obj != null && (obj instanceof FinderObject)) {
            StringBuilder sb6 = new StringBuilder("requestMediaInfo success, tid:");
            String tid = this.f226720a.getTid();
            kotlin.jvm.internal.o.d(tid);
            sb6.append((Object) oh5.x.a(wk5.q0.c(tid)));
            v4.g(sb6.toString(), "TingFinderSourcePlugin");
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(((FinderObject) obj).toByteArray())));
            return;
        }
        v4.f("requestMediaInfo fail, errType: " + i16 + ", errCode: " + i17, "TingFinderSourcePlugin");
        Result.Companion companion2 = Result.INSTANCE;
        lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new Exception("errType: " + i16 + ", errCode: " + i17)))));
    }
}
