package xm2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f424803d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f424803d.getSeekLayout().findViewById(R.id.p0i);
    }
}
