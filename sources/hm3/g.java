package hm3;

import android.view.MenuItem;
import com.tencent.mm.plugin.ringtone.ui.RingtoneHistoryUI;
import tw4.t4;

/* loaded from: classes4.dex */
public final class g implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RingtoneHistoryUI f263364d;

    public g(RingtoneHistoryUI ringtoneHistoryUI) {
        this.f263364d = ringtoneHistoryUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            RingtoneHistoryUI.L6(this.f263364d);
        }
    }
}
