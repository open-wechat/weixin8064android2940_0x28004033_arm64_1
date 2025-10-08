package g62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer;
import com.tencent.mm.sdk.platformtools.m2;
import g4.a1;
import g4.o1;
import java.util.WeakHashMap;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FrameBubbleContentLayout f236199d;

    /* renamed from: e */
    public final /* synthetic */ LinearBubbleAnimateContainer f236200e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FrameBubbleContentLayout frameBubbleContentLayout, LinearBubbleAnimateContainer linearBubbleAnimateContainer) {
        super(0);
        this.f236199d = frameBubbleContentLayout;
        this.f236200e = linearBubbleAnimateContainer;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("requestBubbleHide curContent: ");
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236199d;
        sb6.append(frameBubbleContentLayout);
        m2.j("LinearBubbleAnimateContainer", sb6.toString(), null);
        LinearBubbleAnimateContainer linearBubbleAnimateContainer = this.f236200e;
        linearBubbleAnimateContainer.f105675d.remove(frameBubbleContentLayout);
        linearBubbleAnimateContainer.f105676e.remove(frameBubbleContentLayout);
        if (frameBubbleContentLayout.getVisibility() != 8) {
            WeakHashMap weakHashMap = o1.f235921a;
            if (a1.c(frameBubbleContentLayout) && linearBubbleAnimateContainer.f105679h) {
                linearBubbleAnimateContainer.f(frameBubbleContentLayout, 8);
            } else {
                frameBubbleContentLayout.setVisibility(8);
            }
        }
        return f0.f319900a;
    }
}
