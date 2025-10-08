package rg2;

import android.os.Looper;
import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class s2 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ t2 f345813a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(t2 t2Var, Looper looper) {
        super(looper);
        this.f345813a = t2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        Integer numValueOf = message != null ? Integer.valueOf(message.what) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            t2 t2Var = this.f345813a;
            if (t2Var.f345822h) {
                t2Var.K3(t2Var.f345823i, t2Var.f345824m);
                return;
            }
            RecyclerView recyclerView = t2Var.f345820f;
            WxRecyclerAdapter wxRecyclerAdapter = t2Var.f345821g;
            if (recyclerView == null || wxRecyclerAdapter == null) {
                return;
            }
            kotlinx.coroutines.x0 lifecycleScope = t2Var.getLifecycleScope();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(lifecycleScope, kotlinx.coroutines.internal.b0.f293133a, null, new l2(t2Var, recyclerView, wxRecyclerAdapter, null), 2, null);
        }
    }
}
