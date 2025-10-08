package gk1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.BizPersonalCenterActivity;

/* loaded from: classes7.dex */
public final class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizPersonalCenterActivity f247869d;

    public l(BizPersonalCenterActivity bizPersonalCenterActivity) {
        this.f247869d = bizPersonalCenterActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f247869d.finish();
        return true;
    }
}
