package q62;

import android.view.View;
import com.tencent.mm.plugin.finder.live.view.finderlivelogo.FinderLiveLogoGroupView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d implements b {

    /* renamed from: d */
    public final View f333473d;

    /* renamed from: e */
    public final FinderLiveLogoGroupView f333474e;

    /* renamed from: f */
    public final MMActivity f333475f;

    public d(View root, FinderLiveLogoGroupView finderLiveLogoGroupView, MMActivity activity, a aVar) {
        o.g(root, "root");
        o.g(activity, "activity");
        this.f333473d = root;
        this.f333474e = finderLiveLogoGroupView;
        this.f333475f = activity;
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f333475f;
    }
}
