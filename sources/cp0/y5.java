package cp0;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.maas.base.MJID;

/* loaded from: classes12.dex */
public final class y5 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f205124d;

    public y5(q6 q6Var) {
        this.f205124d = q6Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        MJID mjid = (MJID) obj;
        if (mjid == null) {
            return;
        }
        q6 q6Var = this.f205124d;
        RecyclerView.LayoutManager layoutManager = q6Var.j4().getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null) != null) {
            q6Var.j4().post(new x5(q6Var, mjid));
        }
    }
}
