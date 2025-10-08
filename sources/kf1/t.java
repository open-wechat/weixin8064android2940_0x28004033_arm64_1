package kf1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.AsyncResult;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f289074d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(di5.l lVar) {
        super(1);
        this.f289074d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ge4.a it = (ge4.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("consumeWCCoin onFailed, errorType: ");
        ge4.j jVar = it.f237818a;
        sb6.append(jVar);
        m2.e("FlutterBizAudioInteractPlugin", sb6.toString(), null);
        int iOrdinal = jVar.ordinal();
        di5.l lVar = this.f289074d;
        if (iOrdinal == 1) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(99993, "consumeWCCoin onFailed, no money!", new byte[0]))));
        } else if (iOrdinal != 2) {
            Result.Companion companion2 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(99992, "consumeWCCoin onFailed, defaultError!", new byte[0]))));
        } else {
            Result.Companion companion3 = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new AsyncResult(99994, "consumeWCCoin onFailed, intercept!", new byte[0]))));
        }
        return oh5.f0.f319900a;
    }
}
