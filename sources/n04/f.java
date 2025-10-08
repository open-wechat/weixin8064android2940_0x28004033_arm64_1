package n04;

import android.app.Activity;
import android.content.res.Configuration;
import android.view.ViewStub;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public interface f {
    int a();

    void b(Activity activity, ViewStub viewStub, OnlineVideoView onlineVideoView, q84 q84Var);

    void c(int i16);

    void destroy();

    void onConfigurationChanged(Configuration configuration);

    default void onTouchExplorationStateChanged(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onTouchExplorationStateChanged", "com.tencent.mm.plugin.sns.ui.video.ISnsVideoSeekBar");
        SnsMethodCalculate.markEndTimeMs("onTouchExplorationStateChanged", "com.tencent.mm.plugin.sns.ui.video.ISnsVideoSeekBar");
    }
}
