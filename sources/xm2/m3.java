package xm2;

import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes9.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePlayView f425054d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(FinderLivePlayView finderLivePlayView) {
        super(1);
        this.f425054d = finderLivePlayView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        int iIntValue = ((Number) obj).intValue();
        Integer numValueOf = Integer.valueOf(iIntValue);
        int playStatus = 2;
        Integer[] numArr = {2003, Integer.valueOf(TXLiveConstants.PLAY_EVT_GET_MESSAGE)};
        int i16 = 0;
        while (true) {
            if (i16 >= 2) {
                z16 = false;
                break;
            }
            if (kotlin.jvm.internal.o.b(numArr[i16], numValueOf)) {
                z16 = true;
                break;
            }
            i16++;
        }
        FinderLivePlayView finderLivePlayView = this.f425054d;
        if (!z16) {
            playStatus = iIntValue < 0 ? 1 : finderLivePlayView.getPlayStatus();
        }
        finderLivePlayView.setPlayStatus(playStatus);
        return oh5.f0.f319900a;
    }
}
