package c84;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import z74.e0;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ r f20870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar) {
        super(3);
        this.f20870d = rVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        r rVar = this.f20870d;
        m2.e(rVar.f20904l, "TingFinderPlayerCore-Trace onTPPlayError, errorCode:" + iIntValue + ", errorType:" + iIntValue2, null);
        String str = "errorType:" + iIntValue2 + "|errorCode:" + iIntValue;
        a84.a aVar = rVar.f20893a;
        if (aVar != null) {
            ((e0) aVar).b(12, str);
        }
        return f0.f319900a;
    }
}
