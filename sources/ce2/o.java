package ce2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ t f23208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar) {
        super(1);
        this.f23208d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        m2.j("FinderLiveChargeWhiteListUIC", "live charge choose wecoin:" + iIntValue, null);
        this.f23208d.D3(iIntValue);
        return f0.f319900a;
    }
}
