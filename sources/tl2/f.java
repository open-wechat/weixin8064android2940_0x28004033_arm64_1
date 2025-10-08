package tl2;

import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.finder.ui.fragment.FinderBaseGridFeedFragment;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBaseGridFeedFragment f365446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FinderBaseGridFeedFragment finderBaseGridFeedFragment) {
        super(0);
        this.f365446d = finderBaseGridFeedFragment;
    }

    @Override // di5.a
    public Object invoke() {
        FragmentActivity activity = this.f365446d.getActivity();
        kotlin.jvm.internal.o.d(activity);
        return (MMActivity) activity;
    }
}
