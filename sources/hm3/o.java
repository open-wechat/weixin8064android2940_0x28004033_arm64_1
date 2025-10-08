package hm3;

import android.view.MenuItem;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSettingsUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class o implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtoneSettingsUI f263372d;

    public o(RingtoneSettingsUI ringtoneSettingsUI) {
        this.f263372d = ringtoneSettingsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.SettingsNewRingtoneUI", "backBtn", null);
        this.f263372d.L6();
        return false;
    }
}
