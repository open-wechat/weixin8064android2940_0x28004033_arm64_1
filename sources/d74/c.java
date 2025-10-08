package d74;

import com.tencent.mm.xeffect.effect.EffectManager;
import java.util.List;

/* loaded from: classes9.dex */
public interface c {
    long getCurrentPositionMs();

    EffectManager getEffectManager();

    x64.e getReportInfo();

    void setFirstFrameRenderCallback(di5.a aVar);

    void setLoop(boolean z16);

    void setMediaChangeListener(u uVar);

    void setMediaList(List list);

    void setMute(boolean z16);

    void setMvMusicProxy(t tVar);

    void setOnPlayFinishListener(di5.a aVar);

    void setOnProgressCallback(di5.p pVar);

    void setPauseOnVideoPlay(boolean z16);

    void setPlayStatusChangeListener(u64.u uVar);
}
