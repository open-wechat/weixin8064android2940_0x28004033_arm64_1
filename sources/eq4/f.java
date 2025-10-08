package eq4;

import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.ui.blur.mask.BlurMaskView;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableHeroSeekBarView f223194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ExpandableHeroSeekBarView expandableHeroSeekBarView) {
        super(0);
        this.f223194d = expandableHeroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (BlurMaskView) this.f223194d.findViewById(R.id.f43688u41);
    }
}
