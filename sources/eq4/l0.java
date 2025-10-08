package eq4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;

/* loaded from: classes7.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HeroSeekBarView f223205d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(HeroSeekBarView heroSeekBarView) {
        super(0);
        this.f223205d = heroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f223205d.findViewById(R.id.s0s);
    }
}
