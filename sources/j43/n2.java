package j43;

import android.view.MenuItem;
import com.tencent.mm.plugin.masssend.ui.MassSendSelectPreviewFinderActivity;

/* loaded from: classes3.dex */
public final class n2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MassSendSelectPreviewFinderActivity f276736d;

    public n2(MassSendSelectPreviewFinderActivity massSendSelectPreviewFinderActivity) {
        this.f276736d = massSendSelectPreviewFinderActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f276736d.finish();
        return false;
    }
}
