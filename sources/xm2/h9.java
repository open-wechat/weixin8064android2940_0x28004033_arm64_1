package xm2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public interface h9 {
    static /* synthetic */ void c(h9 h9Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pause");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        h9Var.f(z16);
    }

    static /* synthetic */ void d(h9 h9Var, int i16, aq2.a aVar, BaseFinderFeed baseFinderFeed, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: play");
        }
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            aVar = null;
        }
        if ((i17 & 4) != 0) {
            baseFinderFeed = null;
        }
        h9Var.e(i16, aVar, baseFinderFeed);
    }

    String a();

    /* renamed from: b */
    boolean getIsPreRenderFirstFrame();

    void e(int i16, aq2.a aVar, BaseFinderFeed baseFinderFeed);

    void f(boolean z16);

    m7 getPlayInfo();

    o9 getVideoView();

    void i(int i16);

    /* renamed from: isMute */
    boolean getIsMute();

    void setMute(boolean z16);

    void setSelectedToPlay(boolean z16);
}
