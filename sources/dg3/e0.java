package dg3;

import android.view.MenuItem;
import com.tencent.mm.plugin.profile.ui.newbizinfo.auth.NewBizInfoRecordingUI;

/* loaded from: classes4.dex */
public final class e0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewBizInfoRecordingUI f211164d;

    public e0(NewBizInfoRecordingUI newBizInfoRecordingUI) {
        this.f211164d = newBizInfoRecordingUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f211164d.finish();
        return true;
    }
}
