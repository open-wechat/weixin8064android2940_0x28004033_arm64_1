package y62;

import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes7.dex */
public final class wm extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ym f432090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm(ym ymVar) {
        super(1);
        this.f432090d = ymVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        int iIntValue = ((Number) obj).intValue();
        Integer numValueOf = Integer.valueOf(iIntValue);
        int i16 = 2;
        Integer[] numArr = {2003, Integer.valueOf(TXLiveConstants.PLAY_EVT_GET_MESSAGE)};
        int i17 = 0;
        while (true) {
            if (i17 >= 2) {
                z16 = false;
                break;
            }
            if (kotlin.jvm.internal.o.b(numArr[i17], numValueOf)) {
                z16 = true;
                break;
            }
            i17++;
        }
        ym ymVar = this.f432090d;
        if (!z16) {
            i16 = iIntValue < 0 ? 1 : ymVar.f432265o;
        }
        ymVar.f432265o = i16;
        return oh5.f0.f319900a;
    }
}
