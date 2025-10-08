package xm2;

import android.graphics.Bitmap;
import android.view.ViewParent;
import android.widget.ImageView;
import com.tencent.mm.plugin.finder.storage.FeedData;

/* loaded from: classes2.dex */
public interface o9 extends pp2.k4 {
    /* renamed from: B */
    boolean getIsPreloadedView();

    y72.n C(long j16, long j17);

    boolean D();

    void E();

    default void G(xh0.w txPlayer, int i16, int i17, long j16, Float f16) {
        kotlin.jvm.internal.o.g(txPlayer, "txPlayer");
    }

    boolean I();

    default void J(xh0.y scene, int i16) {
        kotlin.jvm.internal.o.g(scene, "scene");
    }

    float getAlpha();

    Bitmap getBitmap();

    /* renamed from: getContextTag */
    int getF118012z();

    ImageView getCoverImage();

    sb5.m getEventDetector();

    int getHeight();

    boolean getIsNeverStart();

    boolean getIsShouldPlayResume();

    ViewParent getParentView();

    Object getPlayer();

    Object getTag();

    Object getTag(int i16);

    j9 getVideoAdapter();

    String getVideoMediaId();

    /* renamed from: getVideoMediaInfo */
    ha getF118002p();

    int getWidth();

    void h();

    /* renamed from: m */
    boolean getF118006t();

    void setAlpha(float f16);

    void setContextTag(int i16);

    void setFinderVideoPlayTrace(aq2.a aVar);

    void setFullScreenEnjoy(boolean z16);

    void setIsShouldPlayResume(boolean z16);

    void setIsShowBasicControls(boolean z16);

    void setPreloadedView(boolean z16);

    void setScaleType(com.tencent.mm.pluginsdk.ui.k1 k1Var);

    void setTag(int i16, Object obj);

    void setTag(Object obj);

    void setVideoMuteListener(ia iaVar);

    void setVideoPlayLifecycle(pa paVar);

    void u();

    void v(oe2.s4 s4Var, boolean z16, FeedData feedData);

    int z();
}
