package rt0;

import android.view.MenuItem;
import com.tencent.mm.model.gdpr.ui.MPGdprPolicyUI;

/* loaded from: classes6.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MPGdprPolicyUI f349407d;

    public g(MPGdprPolicyUI mPGdprPolicyUI) {
        this.f349407d = mPGdprPolicyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f349407d.finish();
        return true;
    }
}
