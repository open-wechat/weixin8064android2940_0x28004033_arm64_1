package c84;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes9.dex */
public final /* synthetic */ class g extends kotlin.jvm.internal.m implements di5.p {
    public g(Object obj) {
        super(2, obj, r.class, "onStateChange", "onStateChange(II)V", 0);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a84.a aVar;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        r rVar = (r) this.receiver;
        rVar.getClass();
        int i16 = 3;
        if (iIntValue2 == 3) {
            i16 = 1;
        } else if (iIntValue2 == 4) {
            i16 = 2;
        } else if (iIntValue2 != 5) {
            i16 = iIntValue2 != 6 ? iIntValue2 != 7 ? (iIntValue2 == 9 && !rVar.f20897e) ? 11 : -1 : 4 : 5;
        }
        m2.j(rVar.f20904l, "onStateChange curState:" + iIntValue2 + ", preState:" + iIntValue + ", event:" + i16, null);
        if (i16 > 0 && (aVar = rVar.f20893a) != null) {
            a84.a.a(aVar, i16, null, 2, null);
        }
        return f0.f319900a;
    }
}
