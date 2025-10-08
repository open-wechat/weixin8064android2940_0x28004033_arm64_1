package y42;

import android.view.View;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderRecommendReasonFragment;

/* loaded from: classes2.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRecommendReasonFragment f429500d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(FinderRecommendReasonFragment finderRecommendReasonFragment) {
        super(0);
        this.f429500d = finderRecommendReasonFragment;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f429500d.f104305w;
        return Boolean.valueOf(view == null || !view.canScrollVertically(-1));
    }
}
