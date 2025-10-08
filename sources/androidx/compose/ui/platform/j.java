package androidx.compose.ui.platform;

import android.view.accessibility.AccessibilityNodeInfo;
import java.util.List;

/* loaded from: classes12.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f6278a = new j();

    public final void a(AccessibilityNodeInfo node, List<String> data) {
        kotlin.jvm.internal.o.g(node, "node");
        kotlin.jvm.internal.o.g(data, "data");
        node.setAvailableExtraData(data);
    }
}
