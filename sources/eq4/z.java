package eq4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.FinderHeroSeekBarView;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderHeroSeekBarView f223237d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(FinderHeroSeekBarView finderHeroSeekBarView) {
        super(0);
        this.f223237d = finderHeroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f223237d.findViewById(R.id.h00);
    }
}
