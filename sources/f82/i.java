package f82;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.SurfaceView;
import android.widget.FrameLayout;
import com.tencent.mm.feature.finder.live.j6;
import com.tencent.mm.live.core.view.FinderLiveSurfaceView;
import com.tencent.mm.live.core.view.LiveVideoView;
import com.tencent.mm.live.core.view.LiveVideoViewCompatCover;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.rtmp.ITXLivePlayListener;
import s00.b1;

/* loaded from: classes3.dex */
public final class i implements ITXLivePlayListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d15.v f227239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f227240e;

    public i(d15.v vVar, j0 j0Var) {
        this.f227239d = vVar;
        this.f227240e = j0Var;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) {
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) {
        if (i16 == 2003) {
            m2.j("FinderLiveSurfaceViewService", "rcv PLAY_EVT_RCV_FIRST_I_FRAME", null);
            return;
        }
        d15.v vVar = this.f227239d;
        if (i16 != 2009) {
            if (i16 != 2033) {
                return;
            }
            m2.j("FinderLiveSurfaceViewService", "rcv PLAY_EVT_RENDER_FIRST_FRAME_ON_VIEW", null);
            vVar.f207550a.f207487i.put("key_first_frame_render", Boolean.TRUE);
            Object obj = vVar.f207550a.f207487i.get("key_enter_anim_complete");
            Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            LiveVideoViewCompatCover liveVideoViewCompatCover = (LiveVideoViewCompatCover) vVar.f207552c;
            this.f227240e.getClass();
            m2.j("FinderLiveSurfaceViewService", "handleStaticCoverImage animEnd=" + zBooleanValue + " firstFrameRender=true", null);
            if (!zBooleanValue || liveVideoViewCompatCover == null) {
                return;
            }
            liveVideoViewCompatCover.a();
            return;
        }
        int i17 = bundle != null ? bundle.getInt("EVT_PARAM1") : 0;
        int i18 = bundle != null ? bundle.getInt("EVT_PARAM2") : 0;
        vVar.f207550a.f207487i.put("key_video_w", Integer.valueOf(i17));
        vVar.f207550a.f207487i.put("key_video_h", Integer.valueOf(i18));
        m2.j("FinderLiveSurfaceViewService", "rcv PLAY_EVT_CHANGE_RESOLUTION videoWidth=" + i17 + " videoHeight=" + i18 + " videoRatioWH=" + ((i17 * 1.0f) / i18), null);
        LiveVideoViewCompatCover liveVideoViewCompatCover2 = (LiveVideoViewCompatCover) vVar.f207552c;
        if (liveVideoViewCompatCover2 != null) {
            Integer numValueOf = Integer.valueOf(i17);
            int iIntValue = Integer.valueOf(i18).intValue();
            int iIntValue2 = numValueOf.intValue();
            int i19 = nk.b(liveVideoViewCompatCover2.getContext()).x;
            int i26 = nk.b(liveVideoViewCompatCover2.getContext()).y;
            if (iIntValue <= 0 || iIntValue2 <= 0) {
                LiveVideoView liveVideoView = liveVideoViewCompatCover2.f64626e;
                if (liveVideoView == null) {
                    kotlin.jvm.internal.o.o("liveVideoView");
                    throw null;
                }
                liveVideoView.setAlpha(0.0f);
                m2.e("LiveVideoViewCompatCover", "adjustLayout size = 0", null);
                return;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            ((j6) ((b1) bv4.n0.c(b1.class))).getClass();
            Rect rectB = g82.a.f236748a.b(iIntValue2, iIntValue);
            layoutParams.topMargin = rectB.top;
            layoutParams.width = i19;
            int iHeight = rectB.height();
            layoutParams.height = iHeight;
            LiveVideoView liveVideoView2 = liveVideoViewCompatCover2.f64626e;
            if (liveVideoView2 == null) {
                kotlin.jvm.internal.o.o("liveVideoView");
                throw null;
            }
            int i27 = layoutParams.width;
            SurfaceView surfaceView = liveVideoView2.f64624g;
            FinderLiveSurfaceView finderLiveSurfaceView = surfaceView instanceof FinderLiveSurfaceView ? (FinderLiveSurfaceView) surfaceView : null;
            if (finderLiveSurfaceView != null) {
                finderLiveSurfaceView.a(i27, iHeight);
            }
            LiveVideoView liveVideoView3 = liveVideoViewCompatCover2.f64626e;
            if (liveVideoView3 == null) {
                kotlin.jvm.internal.o.o("liveVideoView");
                throw null;
            }
            liveVideoView3.setLayoutParams(layoutParams);
            m2.j("LiveVideoViewCompatCover", "adjustLayout top=" + rectB.top + " left=" + rectB.left + " width=" + rectB.width() + " height=" + rectB.height() + " screenWidth=" + i19 + " screenHeight=" + i26, null);
        }
    }
}
