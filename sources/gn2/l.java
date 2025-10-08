package gn2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class l extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ m f254684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar) {
        super(0);
        this.f254684d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFeedBubbleTipsLayout finderFeedBubbleTipsLayoutE = this.f254684d.e();
        if (finderFeedBubbleTipsLayoutE != null) {
            return (FinderFullSeekBarLayout) finderFeedBubbleTipsLayoutE.findViewById(R.id.ghd);
        }
        return null;
    }
}
