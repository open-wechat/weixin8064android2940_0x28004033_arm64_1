package g62;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class b extends com.tencent.mm.plugin.finder.live.plugin.i {

    /* renamed from: p, reason: collision with root package name */
    public final FrameBubbleContentLayout f236193p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        o.g(root, "root");
        o.g(statusMonitor, "statusMonitor");
        ViewParent parent = root.getParent();
        o.e(parent, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout");
        this.f236193p = (FrameBubbleContentLayout) parent;
    }

    public final View s1() {
        return this.f236193p.getChildAt(0);
    }
}
