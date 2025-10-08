package d35;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x4 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a5 f208007d;

    public x4(a5 a5Var) {
        this.f208007d = a5Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        ArrayList arrayList;
        qb3.o oVar = (qb3.o) obj;
        if ((oVar != null ? oVar.f335231a : null) == qb3.p.f335235f) {
            a5 a5Var = this.f208007d;
            WxRecyclerView wxRecyclerViewK = a5Var.I3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (((mvvmListA == null || (arrayList = mvvmListA.f143239o) == null) ? 0 : arrayList.size()) > 0) {
                a5Var.I3().d().setVisibility(8);
                return;
            }
            if (!a5Var.f207814e) {
                a5Var.f207814e = true;
                FrameLayout frameLayoutD = a5Var.I3().d();
                if (frameLayoutD != null) {
                    View viewInflate = LayoutInflater.from(frameLayoutD.getContext()).inflate(R.layout.dpc, (ViewGroup) null);
                    if (viewInflate != null) {
                        viewInflate.setOnClickListener(new w4(a5Var));
                    }
                    frameLayoutD.addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
                }
            }
            a5Var.I3().d().setVisibility(0);
        }
    }
}
