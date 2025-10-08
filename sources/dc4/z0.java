package dc4;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.thumb.TrackCropView;

/* loaded from: classes7.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ a1 f210103d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(a1 a1Var) {
        super(0);
        this.f210103d = a1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (TrackCropView) ((ViewGroup) ((oh5.n) this.f210103d.f209974h).getValue()).findViewById(R.id.oi4);
    }
}
