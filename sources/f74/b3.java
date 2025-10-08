package f74;

import com.tencent.pigeon.ting.TingWecoinSubscribeResult;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f226615d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(di5.l lVar) {
        super(1);
        this.f226615d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        TingWecoinSubscribeResult wecoinSubscribeResult = (TingWecoinSubscribeResult) obj;
        kotlin.jvm.internal.o.g(wecoinSubscribeResult, "wecoinSubscribeResult");
        this.f226615d.invoke(Result.m310boximpl(Result.m311constructorimpl(wecoinSubscribeResult)));
        return oh5.f0.f319900a;
    }
}
