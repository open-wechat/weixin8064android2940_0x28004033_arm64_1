package hm3;

import android.view.MenuItem;
import com.tencent.mm.plugin.ringtone.ui.RingtoneHistoryUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtoneHistoryUI f263358d;

    public a(RingtoneHistoryUI ringtoneHistoryUI) {
        this.f263358d = ringtoneHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.RingtoneHistoryUI", "backBtn", null);
        this.f263358d.finish();
        return false;
    }
}
