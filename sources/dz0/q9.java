package dz0;

import com.tencent.pigeon.mm_foundation.FlutterCgiResponse;
import kotlin.Result;
import wq4.yf5;

/* loaded from: classes7.dex */
public final class q9 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f217351a;

    public q9(kotlinx.coroutines.q qVar) {
        this.f217351a = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        long j16 = fVar.f66521b;
        long j17 = fVar.f66520a;
        byte[] byteArray = ((yf5) fVar.f66523d).toByteArray();
        kotlin.jvm.internal.o.d(byteArray);
        FlutterCgiResponse flutterCgiResponse = new FlutterCgiResponse(j17, j16, byteArray);
        fVar.f66525f.dead();
        ((kotlinx.coroutines.r) this.f217351a).resumeWith(Result.m311constructorimpl(flutterCgiResponse));
        return oh5.f0.f319900a;
    }
}
