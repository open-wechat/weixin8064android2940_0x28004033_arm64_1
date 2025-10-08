package et3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes4.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMActivity f223900d;

    /* renamed from: e */
    public final /* synthetic */ b f223901e;

    public a(MMActivity mMActivity, b bVar) {
        this.f223900d = mMActivity;
        this.f223901e = bVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdActionBarUIC$configActionBar$1$1");
        kotlin.jvm.internal.o.g(it, "it");
        MMActivity mMActivity = this.f223900d;
        mMActivity.hideVKB();
        if (!this.f223901e.D3()) {
            mMActivity.finish();
            mMActivity.overridePendingTransition(0, R.anim.ed);
        }
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdActionBarUIC$configActionBar$1$1");
        return true;
    }
}
