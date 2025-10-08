package re2;

import android.view.View;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f344559d;

    /* renamed from: e */
    public final /* synthetic */ float f344560e;

    /* renamed from: f */
    public final /* synthetic */ c0 f344561f;

    public b0(View view, float f16, c0 c0Var) {
        this.f344559d = view;
        this.f344560e = f16;
        this.f344561f = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f344559d;
        float f16 = this.f344560e;
        view.setScaleX(f16);
        view.setScaleY(f16);
        view.setPivotX(0.0f);
        c0 c0Var = this.f344561f;
        MMPAGView mMPAGView = c0Var.f344570o;
        if (mMPAGView != null) {
            mMPAGView.setScaleX(f16);
        }
        MMPAGView mMPAGView2 = c0Var.f344570o;
        if (mMPAGView2 == null) {
            return;
        }
        mMPAGView2.setScaleY(f16);
    }
}
