package androidx.compose.ui.platform;

import android.view.RenderNode;

/* loaded from: classes12.dex */
public final class x3 {

    /* renamed from: a, reason: collision with root package name */
    public static final x3 f6507a = new x3();

    public final int a(RenderNode renderNode) {
        kotlin.jvm.internal.o.g(renderNode, "renderNode");
        return renderNode.getAmbientShadowColor();
    }

    public final int b(RenderNode renderNode) {
        kotlin.jvm.internal.o.g(renderNode, "renderNode");
        return renderNode.getSpotShadowColor();
    }

    public final void c(RenderNode renderNode, int i16) {
        kotlin.jvm.internal.o.g(renderNode, "renderNode");
        renderNode.setAmbientShadowColor(i16);
    }

    public final void d(RenderNode renderNode, int i16) {
        kotlin.jvm.internal.o.g(renderNode, "renderNode");
        renderNode.setSpotShadowColor(i16);
    }
}
