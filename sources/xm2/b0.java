package xm2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;
import com.tencent.mm.ui.sj;

/* loaded from: classes2.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f424823d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        super(0);
        this.f424823d = finderFeedNewSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f424823d.findViewById(R.id.f43051qp2);
        kotlin.jvm.internal.o.d(textView);
        sj.a(textView);
        return textView;
    }
}
