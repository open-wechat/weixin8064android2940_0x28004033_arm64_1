package g62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import oh5.f0;

/* loaded from: classes12.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FrameBubbleContentLayout f236201d;

    /* renamed from: e */
    public final /* synthetic */ LinearBubbleAnimateContainer f236202e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FrameBubbleContentLayout frameBubbleContentLayout, LinearBubbleAnimateContainer linearBubbleAnimateContainer) {
        super(0);
        this.f236201d = frameBubbleContentLayout;
        this.f236202e = linearBubbleAnimateContainer;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("requestBubbleShow curContent: ");
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236201d;
        sb6.append(frameBubbleContentLayout);
        m2.j("LinearBubbleAnimateContainer", sb6.toString(), null);
        LinearBubbleAnimateContainer linearBubbleAnimateContainer = this.f236202e;
        if (linearBubbleAnimateContainer.f105676e.contains(frameBubbleContentLayout)) {
            m2.j("LinearBubbleAnimateContainer", "requestBubbleShow is doing job return, curContent: " + frameBubbleContentLayout, null);
        } else {
            if (frameBubbleContentLayout.f105670i == 2) {
                frameBubbleContentLayout.setVisibility(0);
            } else {
                LinkedList linkedList = linearBubbleAnimateContainer.f105675d;
                if (!linkedList.contains(frameBubbleContentLayout)) {
                    linkedList.offer(frameBubbleContentLayout);
                    q2 q2Var = linearBubbleAnimateContainer.f105678g;
                    if (q2Var != null ? ((b3) q2Var).Q() : true) {
                        LinearBubbleAnimateContainer.c(linearBubbleAnimateContainer);
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
