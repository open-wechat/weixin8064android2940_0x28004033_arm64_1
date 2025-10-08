package eq4;

import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableHeroSeekBarView f223223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ExpandableHeroSeekBarView expandableHeroSeekBarView) {
        super(0);
        this.f223223d = expandableHeroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f223223d.findViewById(R.id.u46);
    }
}
