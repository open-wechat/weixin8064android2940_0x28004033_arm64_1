package eq4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.HeroSeekBarView;

/* loaded from: classes7.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HeroSeekBarView f223198d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(HeroSeekBarView heroSeekBarView) {
        super(0);
        this.f223198d = heroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f223198d.findViewById(R.id.kwl);
    }
}
