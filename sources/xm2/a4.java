package xm2;

import android.view.ViewConfiguration;
import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;

/* loaded from: classes2.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLongVideoPlayerSeekBar f424806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(FinderLongVideoPlayerSeekBar finderLongVideoPlayerSeekBar) {
        super(0);
        this.f424806d = finderLongVideoPlayerSeekBar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(ViewConfiguration.get(this.f424806d.getContext()).getScaledTouchSlop());
    }
}
