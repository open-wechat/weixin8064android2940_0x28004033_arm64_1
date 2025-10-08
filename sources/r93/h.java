package r93;

import androidx.recyclerview.widget.k2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f343585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k2 f343586e;

    public h(e0 e0Var, k2 k2Var) {
        this.f343585d = e0Var;
        this.f343586e = k2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxRecyclerView wxRecyclerView = this.f343585d.f343568i;
        if (wxRecyclerView == null) {
            return;
        }
        wxRecyclerView.setItemAnimator(this.f343586e);
    }
}
