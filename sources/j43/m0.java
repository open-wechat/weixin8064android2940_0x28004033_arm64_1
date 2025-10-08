package j43;

import android.view.MenuItem;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;

/* loaded from: classes4.dex */
public class m0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276726d;

    public m0(MassSendHistoryUI massSendHistoryUI) {
        this.f276726d = massSendHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f276726d.finish();
        return true;
    }
}
