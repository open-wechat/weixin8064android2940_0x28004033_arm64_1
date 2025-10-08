package com.tencent.mm.plugin.finder.edit;

import ah0.v;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew;
import com.tencent.mm.plugin.recordvideo.ui.WxCropOperationLayout;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import ei3.s;
import f42.n;
import gi3.e;
import java.util.ArrayList;
import java.util.regex.Pattern;
import ki3.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import uh3.y;
import yi3.h;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/edit/FinderVideoEditPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditorVideoPluginLayoutNew;", "Landroid/view/View;", "getPlayerView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-vlog-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class FinderVideoEditPluginLayout extends EditorVideoPluginLayoutNew {
    public Matrix D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderVideoEditPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout
    public View getPlayerView() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setBackgroundColor(-16777216);
        n nVar = new n(getContext());
        setPreviewPlugin(new o1(nVar, this, (TextView) findViewById(R.id.oyh)));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(nVar, layoutParams);
        return frameLayout;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void k(y navigator, RecordConfigProvider configProvider) throws Resources.NotFoundException {
        ViewParent parent;
        o.g(navigator, "navigator");
        o.g(configProvider, "configProvider");
        super.k(navigator, configProvider);
        Bundle bundle = configProvider.M;
        if (bundle != null) {
            VideoPlayerTextureView videoPlayerTextureView = getPreviewPlugin().f290156d;
            ViewParent parent2 = (videoPlayerTextureView == null || (parent = videoPlayerTextureView.getParent()) == null) ? null : parent.getParent();
            o.e(parent2, "null cannot be cast to non-null type android.widget.RelativeLayout");
            Context context = getContext();
            o.f(context, "getContext(...)");
            WxCropOperationLayout wxCropOperationLayout = new WxCropOperationLayout(context);
            RectF visibilityRect = wxCropOperationLayout.getVisibilityRect();
            Parcelable parcelable = bundle.getParcelable("cropRect");
            o.d(parcelable);
            visibilityRect.set((Rect) parcelable);
            ((RelativeLayout) parent2).addView(wxCropOperationLayout, new ViewGroup.LayoutParams(-1, -1));
            wxCropOperationLayout.setStyle(cj3.o.f24219f);
            wxCropOperationLayout.bringToFront();
            float[] floatArray = bundle.getFloatArray("matrix");
            float[] floatArray2 = bundle.getFloatArray("offset");
            if (floatArray2 == null) {
                floatArray2 = new float[2];
            }
            float f16 = floatArray2[0];
            float f17 = floatArray2[1];
            if (floatArray != null) {
                Matrix matrix = new Matrix();
                matrix.setValues(floatArray);
                VideoPlayerTextureView videoPlayerTextureView2 = getPreviewPlugin().f290156d;
                if (videoPlayerTextureView2 != null) {
                    float f18 = floatArray[0];
                    double d16 = f18 * f18;
                    double d17 = floatArray[3];
                    videoPlayerTextureView2.setScaleX((float) Math.sqrt(d16 + (d17 * d17)));
                }
                VideoPlayerTextureView videoPlayerTextureView3 = getPreviewPlugin().f290156d;
                if (videoPlayerTextureView3 != null) {
                    float f19 = floatArray[0];
                    double d18 = floatArray[3];
                    videoPlayerTextureView3.setScaleY((float) Math.sqrt((f19 * f19) + (d18 * d18)));
                }
                VideoPlayerTextureView videoPlayerTextureView4 = getPreviewPlugin().f290156d;
                if (videoPlayerTextureView4 != null) {
                    videoPlayerTextureView4.setTranslationX(f16);
                }
                VideoPlayerTextureView videoPlayerTextureView5 = getPreviewPlugin().f290156d;
                if (videoPlayerTextureView5 != null) {
                    videoPlayerTextureView5.setTranslationY(f17);
                }
                StringBuilder sb6 = new StringBuilder("translationX=");
                VideoPlayerTextureView videoPlayerTextureView6 = getPreviewPlugin().f290156d;
                sb6.append(videoPlayerTextureView6 != null ? Float.valueOf(videoPlayerTextureView6.getTranslationX()) : null);
                sb6.append(" translationY=");
                VideoPlayerTextureView videoPlayerTextureView7 = getPreviewPlugin().f290156d;
                sb6.append(videoPlayerTextureView7 != null ? Float.valueOf(videoPlayerTextureView7.getTranslationY()) : null);
                sb6.append(" scaleX=");
                VideoPlayerTextureView videoPlayerTextureView8 = getPreviewPlugin().f290156d;
                sb6.append(videoPlayerTextureView8 != null ? Float.valueOf(videoPlayerTextureView8.getScaleX()) : null);
                sb6.append(" offsetX=");
                sb6.append(f16);
                sb6.append(" offsetY=");
                sb6.append(f17);
                sb6.append(" matrix=");
                sb6.append(matrix);
                m2.j("MicroMsg.EditorVideoPluginLayoutNew", sb6.toString(), null);
                Matrix matrix2 = new Matrix();
                this.D = matrix2;
                matrix.invert(matrix2);
            }
        }
        getCropVideoPlugin().f305542s = true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.EditorVideoPluginLayoutNew, com.tencent.mm.plugin.recordvideo.plugin.parent.BaseEditVideoPluginLayout, ui3.z
    public void l(ui3.y status, Bundle bundle) throws JSONException {
        int i16;
        o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 63 && iOrdinal != 65) {
            if (status != ui3.y.f373223l1) {
                m2.e("MicroMsg.EditorVideoPluginLayoutNew", "unknown status " + status, null);
            }
            super.l(status, bundle);
            return;
        }
        String strB = getBgPlugin().b();
        getPreviewPlugin().release();
        getItemContainerPlugin().onPause();
        getAddMusicPlugin().onPause();
        if (getMoreMenuPlugin().f290029m) {
            Pattern pattern = v.f3296a;
            i16 = 1;
        } else {
            i16 = 0;
        }
        e eVar = e.f247261c;
        eVar.f247263b.putInt("key_extra_feature_flag", i16);
        int i17 = getMoreMenuPlugin().f290030n;
        Bundle bundle2 = eVar.f247263b;
        if (i17 == 2) {
            bundle2.putString("key_group_list", getMoreMenuPlugin().a());
        } else if (getMoreMenuPlugin().f290030n == 3) {
            bundle2.putString("key_black_list", getMoreMenuPlugin().a());
        }
        s sVar = new s(getAddMusicPlugin().c(), getAddMusicPlugin().f364774n, getItemContainerPlugin().d(this.D), getItemContainerPlugin().c(), getItemContainerPlugin().b(), getPreviewPlugin().f290164o, getPreviewPlugin().f290165p, new ArrayList(), strB, getItemContainerPlugin().b());
        m2.j("MicroMsg.EditorVideoPluginLayoutNew", "edit config: " + sVar, null);
        getReMuxPlugin().l(sVar);
        h hVar = h.f437076a;
        hVar.n("KEY_ADD_EMOJI_COUNT_INT", Integer.valueOf(getItemContainerPlugin().e()));
        hVar.n("KEY_ADD_TEXT_COUNT_INT", Integer.valueOf(getItemContainerPlugin().f()));
        hVar.n("KEY_SELECT_MUSIC_INT", Integer.valueOf(getAddMusicPlugin().f364774n == null ? 0 : 1));
        hVar.n("KEY_SELECT_ORIGIN_INT", Integer.valueOf(!getAddMusicPlugin().c() ? 1 : 0));
        hVar.n("KEY_AFTER_EDIT_INT", 1);
        hVar.h();
        hVar.d(13);
        h.f437079d.f57953i = System.currentTimeMillis();
        RecordConfigProvider configProvider = getConfigProvider();
        hVar.g(configProvider != null ? configProvider.F : 0);
        ii3.v vVar = ii3.v.f270415i;
        if (vVar != null) {
            vVar.e();
        }
    }
}
