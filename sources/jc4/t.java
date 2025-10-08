package jc4;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorVideoCompositionPluginLayout f279225d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f279225d = editorVideoCompositionPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f279225d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Rect rect;
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Rect rect2 = xh3.n.f423883d;
        EditorVideoCompositionPluginLayout editorVideoCompositionPluginLayout = this.f279225d;
        rect2.set(editorVideoCompositionPluginLayout.getMediaModel().f279240g);
        g previewNewPlugin = editorVideoCompositionPluginLayout.getPreviewNewPlugin();
        fn0.b captureInfo = editorVideoCompositionPluginLayout.getCaptureInfo();
        kotlin.jvm.internal.o.d(captureInfo);
        RecordConfigProvider configProvider = editorVideoCompositionPluginLayout.getConfigProvider();
        previewNewPlugin.getClass();
        StringBuilder sb6 = new StringBuilder("start preview ");
        sb6.append(captureInfo);
        sb6.append(' ');
        VideoCompositionPlayView videoCompositionPlayView = previewNewPlugin.f279187d;
        sb6.append(videoCompositionPlayView != null ? Integer.valueOf(videoCompositionPlayView.hashCode()) : null);
        m2.j("MicroMsg.EditVideoPreviewPlugin", sb6.toString(), null);
        previewNewPlugin.f279192i = captureInfo;
        previewNewPlugin.f279193m = configProvider != null ? configProvider.f146471w : 10000;
        if (previewNewPlugin.f279187d == null) {
            previewNewPlugin.f279187d = new VideoCompositionPlayView(previewNewPlugin.f279190g);
        }
        previewNewPlugin.f279198r = true;
        VideoCompositionPlayView videoCompositionPlayView2 = previewNewPlugin.f279187d;
        eo.e eVar = new eo.e(videoCompositionPlayView2 != null ? videoCompositionPlayView2.getContext() : null);
        previewNewPlugin.f279191h = eVar;
        eVar.b();
        VideoCompositionPlayView videoCompositionPlayView3 = previewNewPlugin.f279187d;
        if (videoCompositionPlayView3 != null) {
            videoCompositionPlayView3.setVisibility(0);
        }
        VideoCompositionPlayView videoCompositionPlayView4 = previewNewPlugin.f279187d;
        if (videoCompositionPlayView4 != null) {
            videoCompositionPlayView4.setPlayerCallback(previewNewPlugin.f279199s);
        }
        previewNewPlugin.f279195o = captureInfo.f231926d;
        previewNewPlugin.f279196p = captureInfo.f231927e;
        TextView textView = previewNewPlugin.f279189f;
        if (textView != null) {
            textView.setVisibility(8);
        }
        if (textView != null && vs4.c.a()) {
            v63.u.f379432a.postToWorker(new e(previewNewPlugin, textView));
        }
        x xVar = previewNewPlugin.f279197q;
        h1 h1Var = xVar != null ? xVar.f279243j : null;
        VideoCompositionPlayView videoCompositionPlayView5 = previewNewPlugin.f279187d;
        if (videoCompositionPlayView5 != null) {
            kotlin.jvm.internal.o.d(h1Var);
            videoCompositionPlayView5.l(h1Var.e());
        }
        Bundle bundle = new Bundle();
        int i17 = previewNewPlugin.f279196p - previewNewPlugin.f279195o;
        if (i17 > previewNewPlugin.f279193m + 750) {
            bundle.putBoolean("PARAM_VIDEO_NEED_CROP", true);
        }
        ui3.y yVar = ui3.y.f373251v1;
        ui3.z zVar = previewNewPlugin.f279188e;
        zVar.l(yVar, bundle);
        int i18 = previewNewPlugin.f279193m;
        if (i17 > i18 + 750) {
            previewNewPlugin.f279196p = i18 + 250;
            ui3.z.p(zVar, ui3.y.f373257x0, null, 2, null);
        } else {
            if (((rj2.p) ((w00.e) n0.c(w00.e.class))).da(i17)) {
                ui3.z.p(zVar, ui3.y.J2, null, 2, null);
            }
            ui3.z.p(zVar, ui3.y.K2, null, 2, null);
        }
        x xVar2 = previewNewPlugin.f279197q;
        Rect rect3 = xVar2 != null ? xVar2.f279240g : null;
        ViewGroup viewGroupA = previewNewPlugin.a();
        if (rect3 == null) {
            m2.j("MicroMsg.EditVideoPreviewPlugin", "setupPreviewMatrixData: failed, videoRect", null);
        } else if (viewGroupA == null) {
            m2.j("MicroMsg.EditVideoPreviewPlugin", "setupPreviewMatrixData: failed, layoutView", null);
        } else {
            rect3.toString();
            kc4.b bVar = (kc4.b) ((oh5.n) previewNewPlugin.f279200t).getValue();
            bVar.f288402a = viewGroupA.getMeasuredWidth();
            bVar.f288403b = viewGroupA.getMeasuredHeight();
            double dWidth = (rect3.width() * 1.0d) / rect3.height();
            bVar.f288405d = dWidth;
            if (dWidth >= 1.0d) {
                float f16 = bVar.f288404c;
                if (f16 <= 0.0f) {
                    f16 = bVar.f288403b * 0.75f;
                }
                rect = new Rect();
                float f17 = bVar.f288403b - f16;
                m2.j("MicroMsg.PreviewTransformCalculateHandler", "createLandscapeTargetRect centerYOffset:0 maxBottomViewHeight:" + f16 + ", videoAreaHeight:" + f17 + " videoRatio:" + ((rect3.width() * 1.0f) / rect3.height()), null);
                int iHeight = (int) ((f17 - ((float) rect3.height())) / 2.0f);
                rect.top = iHeight;
                rect.left = rect3.left;
                rect.right = rect3.right;
                rect.bottom = iHeight + rect3.height();
            } else {
                float f18 = bVar.f288404c;
                if (f18 <= 0.0f) {
                    f18 = bVar.f288403b * 0.75f;
                }
                Rect rect4 = new Rect();
                float f19 = bVar.f288403b - f18;
                float fWidth = (rect3.width() * 1.0f) / rect3.height();
                m2.j("MicroMsg.PreviewTransformCalculateHandler", "createPortraitTargetRect maxBottomViewHeight:" + f18 + ", videoAreaHeight:" + f19 + ", videoRatio:" + fWidth, null);
                float f26 = fWidth * f19;
                rect4.top = 0;
                int iB = fi5.d.b(((((float) bVar.f288402a) - f26) * 1.0f) / ((float) 2));
                rect4.left = iB;
                rect4.right = fi5.d.b(((float) iB) + f26);
                rect4.bottom = fi5.d.b(((float) rect4.top) + f19);
                rect = rect4;
            }
            float fWidth2 = rect3.left + (rect3.width() / 2.0f);
            kotlin.jvm.internal.e0 e0Var = new kotlin.jvm.internal.e0();
            float fHeight = rect3.height() / 2.0f;
            e0Var.f292774d = fHeight;
            if (bVar.f288405d < 1.0d && (i16 = rect3.top) > 0) {
                e0Var.f292774d = fHeight + i16;
            }
            float fWidth3 = (rect.width() * 1.0f) / rect3.width();
            float fHeight2 = (rect.height() * 1.0f) / rect3.height();
            float f27 = (rect3.top + rect3.bottom) / 2.0f;
            rect.toString();
            viewGroupA.clearAnimation();
            bVar.f288406e = new kc4.a(bVar, viewGroupA, fWidth2, e0Var, fWidth3, fHeight2, rect.centerX() - rect3.centerX(), (((rect.top + rect.bottom) / 2.0f) - f27) - ((f27 - f27) * fHeight2), viewGroupA.getTranslationX(), viewGroupA.getTranslationY());
        }
        editorVideoCompositionPluginLayout.A();
        return oh5.f0.f319900a;
    }
}
