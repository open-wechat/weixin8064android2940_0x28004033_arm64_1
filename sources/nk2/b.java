package nk2;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import pp2.k4;
import y00.u0;

/* loaded from: classes9.dex */
public final class b implements u0 {
    public void a(FrameLayout videoContainer, boolean z16) {
        o.g(videoContainer, "videoContainer");
        View childAt = videoContainer.getChildAt(0);
        FinderThumbPlayerProxy finderThumbPlayerProxy = childAt instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) childAt : null;
        if (finderThumbPlayerProxy == null) {
            return;
        }
        m2.j("MicroMsg.FinderVideoPlayHelper", "playOrPause mediaId:" + finderThumbPlayerProxy.getVideoMediaId() + ", play:" + z16, null);
        if (z16) {
            finderThumbPlayerProxy.setVideoViewFocused(true);
            k4.o(finderThumbPlayerProxy, null, 1, null);
        } else {
            finderThumbPlayerProxy.setVideoViewFocused(false);
            finderThumbPlayerProxy.pause();
        }
    }
}
