package eq4;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableHeroSeekBarView f223196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ExpandableHeroSeekBarView expandableHeroSeekBarView) {
        super(0);
        this.f223196d = expandableHeroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (FrameLayout) this.f223196d.findViewById(R.id.f43690u43);
    }
}
