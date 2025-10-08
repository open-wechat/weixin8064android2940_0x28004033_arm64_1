package eq4;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.FinderHeroSeekBarView;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderHeroSeekBarView f223233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(FinderHeroSeekBarView finderHeroSeekBarView) {
        super(0);
        this.f223233d = finderHeroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f223233d.findViewById(R.id.gzx);
    }
}
