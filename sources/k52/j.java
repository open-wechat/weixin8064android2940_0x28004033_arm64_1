package k52;

import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.widget.FinderLiveMentionTitleView;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMentionTitleView f286332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderLiveMentionTitleView finderLiveMentionTitleView) {
        super(0);
        this.f286332d = finderLiveMentionTitleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (FlexboxLayout) this.f286332d.findViewById(R.id.s45);
    }
}
