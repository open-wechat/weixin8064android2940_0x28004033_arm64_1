package eq4;

import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;

/* loaded from: classes7.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HeroSeekBarView f223200d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(HeroSeekBarView heroSeekBarView) {
        super(0);
        this.f223200d = heroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (SeekBar) this.f223200d.findViewById(R.id.gzy);
    }
}
