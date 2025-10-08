package eq4;

import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableHeroSeekBarView f223199d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ExpandableHeroSeekBarView expandableHeroSeekBarView) {
        super(0);
        this.f223199d = expandableHeroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (SuspendableHeroSeekBarView) this.f223199d.findViewById(R.id.u4j);
    }
}
