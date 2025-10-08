package uh3;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.MotionEvent;
import com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender;
import com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI;

/* loaded from: classes13.dex */
public final class j extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ FinderRedPacketCoverEditUI f373016d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI) {
        super(4);
        this.f373016d = finderRedPacketCoverEditUI;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        MotionEvent e26 = (MotionEvent) obj2;
        float fFloatValue = ((Number) obj3).floatValue();
        float fFloatValue2 = ((Number) obj4).floatValue();
        kotlin.jvm.internal.o.g(e26, "e2");
        a aVar = this.f373016d.f146406n;
        if (aVar != null) {
            float f16 = -fFloatValue;
            float f17 = -fFloatValue2;
            n63.b renderView = aVar.getRenderView();
            MMTextureViewRender mMTextureViewRender = renderView instanceof MMTextureViewRender ? (MMTextureViewRender) renderView : null;
            if (mMTextureViewRender != null) {
                Matrix transform = mMTextureViewRender.getTransform(null);
                kotlin.jvm.internal.o.f(transform, "getTransform(...)");
                n63.b renderView2 = aVar.getRenderView();
                kotlin.jvm.internal.o.e(renderView2, "null cannot be cast to non-null type com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender");
                float width = ((MMTextureViewRender) renderView2).getWidth();
                n63.b renderView3 = aVar.getRenderView();
                kotlin.jvm.internal.o.e(renderView3, "null cannot be cast to non-null type com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender");
                float height = ((MMTextureViewRender) renderView3).getHeight();
                RectF rectF = new RectF(0.0f, 0.0f, width, height);
                transform.mapRect(rectF);
                float f18 = rectF.left;
                if (f18 + f16 > 0.0f) {
                    f16 = -f18;
                } else {
                    float f19 = rectF.right;
                    if (f19 + f16 < width) {
                        f16 = width - f19;
                    }
                }
                float f26 = rectF.top;
                if (f26 + f17 > 0.0f) {
                    f17 = -f26;
                } else {
                    float f27 = rectF.bottom;
                    if (f27 + f17 < height) {
                        f17 = height - f27;
                    }
                }
                transform.postTranslate(f16, f17);
                mMTextureViewRender.setTransform(transform);
            }
        }
        return oh5.f0.f319900a;
    }
}
