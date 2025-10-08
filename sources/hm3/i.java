package hm3;

import android.view.MenuItem;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSearchUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class i implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtoneSearchUI f263366d;

    public i(RingtoneSearchUI ringtoneSearchUI) {
        this.f263366d = ringtoneSearchUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.RingtoneSearchUI", "backBtn", null);
        RingtoneSearchUI ringtoneSearchUI = this.f263366d;
        ringtoneSearchUI.setResult(-2);
        ringtoneSearchUI.finish();
        return false;
    }
}
