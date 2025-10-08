package r93;

import android.os.Handler;
import androidx.recyclerview.widget.e2;
import androidx.recyclerview.widget.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class i extends e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f343587a;

    public i(e0 e0Var) {
        this.f343587a = e0Var;
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) {
        e0 e0Var = this.f343587a;
        WxRecyclerView wxRecyclerView = e0Var.f343568i;
        k2 itemAnimator = wxRecyclerView != null ? wxRecyclerView.getItemAnimator() : null;
        if (itemAnimator != null) {
            m2.s("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "originItemAnimator=" + itemAnimator, null);
            WxRecyclerView wxRecyclerView2 = e0Var.f343568i;
            if (wxRecyclerView2 != null) {
                wxRecyclerView2.setItemAnimator(null);
            }
            Handler handler = e0Var.f343579w;
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(new g(e0Var, itemAnimator), itemAnimator.f7812f + 60);
        }
    }

    @Override // androidx.recyclerview.widget.e2
    public void d(int i16, int i17, Object obj) {
        e0 e0Var = this.f343587a;
        WxRecyclerView wxRecyclerView = e0Var.f343568i;
        k2 itemAnimator = wxRecyclerView != null ? wxRecyclerView.getItemAnimator() : null;
        if (itemAnimator != null) {
            m2.s("MicroMsg.MultiTask.MultiTaskMinusScreenUIC", "originItemAnimator=" + itemAnimator, null);
            WxRecyclerView wxRecyclerView2 = e0Var.f343568i;
            if (wxRecyclerView2 != null) {
                wxRecyclerView2.setItemAnimator(null);
            }
            Handler handler = e0Var.f343579w;
            handler.removeCallbacksAndMessages(null);
            handler.postDelayed(new h(e0Var, itemAnimator), itemAnimator.f7812f + 60);
        }
        c(i16, i17);
    }
}
