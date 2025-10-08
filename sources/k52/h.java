package k52;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.widget.FinderLiveMentionTitleView;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class h extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMentionTitleView f286330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(FinderLiveMentionTitleView finderLiveMentionTitleView) {
        super(0);
        this.f286330d = finderLiveMentionTitleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f286330d.findViewById(R.id.gaf);
    }
}
