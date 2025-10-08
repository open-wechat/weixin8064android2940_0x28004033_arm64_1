package g62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearBubbleAnimateContainer f236206d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(LinearBubbleAnimateContainer linearBubbleAnimateContainer) {
        super(0);
        this.f236206d = linearBubbleAnimateContainer;
    }

    @Override // di5.a
    public Object invoke() {
        LinearBubbleAnimateContainer linearBubbleAnimateContainer = this.f236206d;
        FrameBubbleContentLayout frameBubbleContentLayout = (FrameBubbleContentLayout) linearBubbleAnimateContainer.f105675d.pop();
        if (frameBubbleContentLayout != null) {
            linearBubbleAnimateContainer.f105676e.add(frameBubbleContentLayout);
            linearBubbleAnimateContainer.f105678g = kotlinx.coroutines.l.d(linearBubbleAnimateContainer.getScope(), null, null, new k(linearBubbleAnimateContainer, frameBubbleContentLayout, null), 3, null);
        }
        return f0.f319900a;
    }
}
