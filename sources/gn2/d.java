package gn2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class d extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f254675d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m mVar) {
        super(0);
        this.f254675d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE = this.f254675d.e();
        if (finderFeedBubbleTipsLayoutE != null) {
            return finderFeedBubbleTipsLayoutE.findViewById(R.id.svx);
        }
        return null;
    }
}
