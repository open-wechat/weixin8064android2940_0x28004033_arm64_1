package kf1;

import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.sy;
import kotlin.Result;
import kotlin.ResultKt;
import pp2.e5;

/* loaded from: classes9.dex */
public final class o implements e5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ sy f289061a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f289062b;

    public o(sy syVar, di5.l lVar) {
        this.f289061a = syVar;
        this.f289062b = lVar;
    }

    @Override // pp2.e5
    public final void a(Object obj, int i16, int i17) {
        di5.l lVar = this.f289062b;
        if (obj != null && (obj instanceof FinderObject)) {
            StringBuilder sb6 = new StringBuilder("requestMediaInfo success, tid:");
            String tid = this.f289061a.getTid();
            kotlin.jvm.internal.o.d(tid);
            sb6.append((Object) oh5.x.a(wk5.q0.c(tid)));
            m2.j("MicroMsg.FlutterBizAudioFinderSourcePlugin", sb6.toString(), null);
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(((FinderObject) obj).toByteArray())));
            return;
        }
        m2.e("MicroMsg.FlutterBizAudioFinderSourcePlugin", "requestMediaInfo fail, errType: " + i16 + ", errCode: " + i17, null);
        Result.Companion companion2 = Result.INSTANCE;
        lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ResultKt.createFailure(new Exception("errType: " + i16 + ", errCode: " + i17)))));
    }
}
