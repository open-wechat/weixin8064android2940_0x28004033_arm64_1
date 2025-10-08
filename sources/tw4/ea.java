package tw4;

import android.graphics.PointF;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.ui.base.WxImageView;

/* loaded from: classes13.dex */
public class ea implements SubsamplingScaleImageView.OnStateChangedListener {

    /* renamed from: d */
    public final /* synthetic */ e0 f367619d;

    public ea(WxImageView wxImageView, e0 e0Var) {
        this.f367619d = e0Var;
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnStateChangedListener
    public void onCenterChanged(PointF pointF, int i16) {
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnStateChangedListener
    public void onScaleChanged(float f16, float f17, int i16) {
        ((qn3.j) this.f367619d).a(f17, f16);
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnStateChangedListener
    public void onScaleFinish(float f16) {
    }
}
