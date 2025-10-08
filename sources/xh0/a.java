package xh0;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import vi0.m1;

/* loaded from: classes3.dex */
public abstract class a implements ITXLivePlayListener {
    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        if (i16 == 2008) {
            m2.j("AbsTXLivePlayListener", "receive EVT_START_VIDEO_DECODER " + bundle, null);
            oh5.g gVar = m1.f382062a;
            vi0.g0 g0Var = vi0.g0.f381988a;
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }
}
