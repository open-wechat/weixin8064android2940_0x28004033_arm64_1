package eq4;

import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;
import com.tencent.mm.ui.base.MMImageButton;

/* loaded from: classes7.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SuspendableHeroSeekBarView f223232d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(SuspendableHeroSeekBarView suspendableHeroSeekBarView) {
        super(0);
        this.f223232d = suspendableHeroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMImageButton) this.f223232d.findViewById(R.id.tto);
    }
}
