package fl3;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231333d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        super(0);
        this.f231333d = repairerMvvmDBDemoUI;
    }

    @Override // di5.a
    public Object invoke() {
        RepairerMvvmDBDemoUI repairerMvvmDBDemoUI = this.f231333d;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) repairerMvvmDBDemoUI.findViewById(R.id.knc);
        repairerMvvmDBDemoUI.f = wxRecyclerView;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter((pb3.t0) ((oh5.n) repairerMvvmDBDemoUI.h).getValue());
        }
        WxRecyclerView wxRecyclerView2 = repairerMvvmDBDemoUI.f;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setLayoutManager(new LinearLayoutManager(repairerMvvmDBDemoUI));
        }
        return oh5.f0.f319900a;
    }
}
