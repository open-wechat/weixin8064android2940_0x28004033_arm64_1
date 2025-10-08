package xm2;

import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;

/* loaded from: classes2.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f424900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(FinderFullSeekBarLayout finderFullSeekBarLayout) {
        super(0);
        this.f424900d = finderFullSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f424900d;
        SeekBar seekBar = (SeekBar) finderFullSeekBarLayout.getSeekLayout().findViewById(R.id.f42714l43);
        seekBar.setOnSeekBarChangeListener(finderFullSeekBarLayout);
        return seekBar;
    }
}
