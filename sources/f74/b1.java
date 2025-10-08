package f74;

import com.tencent.pigeon.ting.AsyncResult;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f226613d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(di5.l lVar) {
        super(1);
        this.f226613d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        gf5.x0 asyncResultUR = (gf5.x0) obj;
        kotlin.jvm.internal.o.g(asyncResultUR, "asyncResultUR");
        long j16 = asyncResultUR.f245961d;
        String str = asyncResultUR.f245964g[2] ? asyncResultUR.f245962e : "";
        kotlin.jvm.internal.o.f(str, "getErrorMessage(...)");
        this.f226613d.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(j16, str, asyncResultUR.initialProtobufBytes()))));
        return oh5.f0.f319900a;
    }
}
