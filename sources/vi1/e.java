package vi1;

import android.view.MenuItem;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;

/* loaded from: classes4.dex */
public final class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizComSchIntermediateUI f382149d;

    public e(BizComSchIntermediateUI bizComSchIntermediateUI) {
        this.f382149d = bizComSchIntermediateUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = BizComSchIntermediateUI.f88453w;
        this.f382149d.R6();
        return true;
    }
}
