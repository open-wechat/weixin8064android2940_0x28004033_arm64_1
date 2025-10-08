package xq0;

import com.tencent.maas.camstudio.MJCamTemplateInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public interface z {
    static /* synthetic */ void b(z zVar, boolean z16, boolean z17, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: muteMic");
        }
        if ((i16 & 2) != 0) {
            z17 = true;
        }
        ((ShootComposingPluginLayout) zVar).E0(z16, z17);
    }

    static /* synthetic */ void i(z zVar, String str, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i16 & 1) != 0) {
            str = null;
        }
        ((ShootComposingPluginLayout) zVar).S0(str);
    }

    boolean getCurrentCameraIsFront();

    boolean getCurrentMicIsMute();

    MJCamTemplateInfo getCurrentTemplateInfo();

    MJTime getNormalMaxRecordingDuration();

    String getSelfFinderUsername();

    void setCameraUsage(em0.j jVar);

    void setShouldDisableBeautyAndMakeup(boolean z16);
}
