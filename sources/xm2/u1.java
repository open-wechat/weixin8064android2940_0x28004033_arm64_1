package xm2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f425216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f425216d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f425216d;
        View viewFindViewById = finderFullSeekBarLayout.getSeekLayout().findViewById(R.id.ggw);
        viewFindViewById.setOnClickListener(new t1(finderFullSeekBarLayout));
        return viewFindViewById;
    }
}
