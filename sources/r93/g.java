package r93;

import androidx.recyclerview.widget.k2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f343582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f343583e;

    public g(e0 e0Var, k2 k2Var) {
        this.f343582d = e0Var;
        this.f343583e = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxRecyclerView wxRecyclerView = this.f343582d.f343568i;
        if (wxRecyclerView == null) {
            return;
        }
        wxRecyclerView.setItemAnimator(this.f343583e);
    }
}
