package xm2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425015d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f425015d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        Object parent = this.f425015d.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        return ((View) parent).findViewById(R.id.r8k);
    }
}
