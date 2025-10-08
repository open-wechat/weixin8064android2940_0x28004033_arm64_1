package vn2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ LivePkCritDoingView f385089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(LivePkCritDoingView livePkCritDoingView) {
        super(0);
        this.f385089d = livePkCritDoingView;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(is4.a.f(this.f385089d.getContext(), R.dimen.d7));
    }
}
