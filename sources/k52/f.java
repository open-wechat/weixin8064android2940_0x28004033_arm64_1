package k52;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.widget.FinderLiveMentionTitleView;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMentionTitleView f286328d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FinderLiveMentionTitleView finderLiveMentionTitleView) {
        super(0);
        this.f286328d = finderLiveMentionTitleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f286328d.findViewById(R.id.e_c);
    }
}
