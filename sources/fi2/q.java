package fi2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherActiveMsgLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ PlayTogetherActiveMsgLayout f229574d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(PlayTogetherActiveMsgLayout playTogetherActiveMsgLayout) {
        super(0);
        this.f229574d = playTogetherActiveMsgLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f229574d.findViewById(R.id.fsg);
    }
}
