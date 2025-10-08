package eq4;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;

/* loaded from: classes7.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SuspendableHeroSeekBarView f223231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(SuspendableHeroSeekBarView suspendableHeroSeekBarView) {
        super(0);
        this.f223231d = suspendableHeroSeekBarView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f223231d.findViewById(R.id.e8);
    }
}
