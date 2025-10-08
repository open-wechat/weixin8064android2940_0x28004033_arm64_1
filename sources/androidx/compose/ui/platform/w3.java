package androidx.compose.ui.platform;

import android.view.RenderNode;

/* loaded from: classes12.dex */
public final class w3 {

    /* renamed from: a, reason: collision with root package name */
    public static final w3 f6478a = new w3();

    public final void a(RenderNode renderNode) {
        kotlin.jvm.internal.o.g(renderNode, "renderNode");
        renderNode.discardDisplayList();
    }
}
