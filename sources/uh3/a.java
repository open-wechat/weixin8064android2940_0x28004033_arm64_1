package uh3;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;
import com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender;
import com.tencent.thumbplayer.tplayer.TPPlayer;
import wq4.h04;

/* loaded from: classes13.dex */
public final class a extends MMVideoFrameLayout {

    /* renamed from: t */
    public di5.p f372997t;

    /* renamed from: u */
    public di5.p f372998u;

    /* renamed from: v */
    public di5.l f372999v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final h04 getLocalCropRectModel() {
        n63.b renderView = getRenderView();
        MMTextureViewRender mMTextureViewRender = renderView instanceof MMTextureViewRender ? (MMTextureViewRender) renderView : null;
        if (mMTextureViewRender == null) {
            return null;
        }
        Matrix transform = mMTextureViewRender.getTransform(null);
        kotlin.jvm.internal.o.f(transform, "getTransform(...)");
        n63.b renderView2 = getRenderView();
        kotlin.jvm.internal.o.e(renderView2, "null cannot be cast to non-null type com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender");
        float width = ((MMTextureViewRender) renderView2).getWidth();
        n63.b renderView3 = getRenderView();
        kotlin.jvm.internal.o.e(renderView3, "null cannot be cast to non-null type com.tencent.mm.plugin.mmplayer.render.MMTextureViewRender");
        float height = ((MMTextureViewRender) renderView3).getHeight();
        RectF rectF = new RectF(0.0f, 0.0f, width, height);
        transform.mapRect(rectF);
        h04 h04Var = new h04();
        h04Var.set(0, Float.valueOf(Math.abs(rectF.top) / rectF.height()));
        h04Var.set(1, Float.valueOf(Math.abs(rectF.left) / rectF.width()));
        h04Var.set(2, Float.valueOf(width / rectF.width()));
        h04Var.set(3, Float.valueOf(height / rectF.height()));
        return h04Var;
    }

    public final di5.l getOnPreparedListener() {
        return this.f372999v;
    }

    public final di5.p getOnProgressChange() {
        return this.f372998u;
    }

    public final di5.p getOnVideoSizeChange() {
        return this.f372997t;
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void k(j63.o mp5, j63.s mediaInfo) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        super.k(mp5, mediaInfo);
        di5.l lVar = this.f372999v;
        if (lVar != null) {
            lVar.invoke(Long.valueOf(mp5.getDurationMs()));
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void l(j63.o mp5, long j16, long j17) {
        kotlin.jvm.internal.o.g(mp5, "mp");
        di5.p pVar = this.f372998u;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(j16), Long.valueOf(j17));
        }
    }

    @Override // com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout
    public void n(int i16, int i17) {
        di5.p pVar = this.f372997t;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17));
        }
    }

    public final void setOnPreparedListener(di5.l lVar) {
        this.f372999v = lVar;
    }

    public final void setOnProgressChange(di5.p pVar) {
        this.f372998u = pVar;
    }

    public final void setOnVideoSizeChange(di5.p pVar) {
        this.f372997t = pVar;
    }

    public final void u(long j16, long j17) {
        Object objM = getPlayer().m();
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type com.tencent.thumbplayer.tplayer.TPPlayer");
        ((TPPlayer) objM).setLoopback(true, j16, j17);
    }
}
