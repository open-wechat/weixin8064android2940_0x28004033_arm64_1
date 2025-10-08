package k52;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.widget.FinderLiveMentionTitleView;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class i extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMentionTitleView f286331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(FinderLiveMentionTitleView finderLiveMentionTitleView) {
        super(0);
        this.f286331d = finderLiveMentionTitleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f286331d.findViewById(R.id.kbq);
    }
}
