package r22;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.uic.w1;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import d05.z;

/* loaded from: classes2.dex */
public final class u extends w1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int B3(int i16) {
        return 18;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int C3() {
        return 195;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int D3() {
        return getActivity().getIntent().getIntExtra("key_latest_index", 0);
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public FinderTabUIC E3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(x.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (FinderTabUIC) c1VarA;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int G3() {
        return 18;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public boolean K3() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.w1, com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        I3().f429106b.setEnableRefresh(false);
        ViewGroup.LayoutParams layoutParams = I3().f429106b.getLayoutParams();
        androidx.coordinatorlayout.widget.c cVar = layoutParams instanceof androidx.coordinatorlayout.widget.c ? (androidx.coordinatorlayout.widget.c) layoutParams : null;
        if (cVar != null) {
            ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = (int) getDimension(R.dimen.f36476bw);
            I3().f429106b.setLayoutParams(cVar);
        }
    }
}
