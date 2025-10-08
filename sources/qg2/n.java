package qg2;

import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.rtmp.TXLiveConstants;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class n extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLivePreviewView f336913d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(NearbyLivePreviewView nearbyLivePreviewView) {
        super(1);
        this.f336913d = nearbyLivePreviewView;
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
        NearbyLivePreviewView nearbyLivePreviewView = this.f336913d;
        if (!z16) {
            playStatus = iIntValue < 0 ? 1 : nearbyLivePreviewView.getPlayStatus();
        }
        nearbyLivePreviewView.setPlayStatus(playStatus);
        return f0.f319900a;
    }
}
