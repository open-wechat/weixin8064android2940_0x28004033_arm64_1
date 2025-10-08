package eq4;

import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.FinderHeroSeekBarView;

/* loaded from: classes12.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderHeroSeekBarView f223234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(FinderHeroSeekBarView finderHeroSeekBarView) {
        super(0);
        this.f223234d = finderHeroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (SeekBar) this.f223234d.findViewById(R.id.gzy);
    }
}
