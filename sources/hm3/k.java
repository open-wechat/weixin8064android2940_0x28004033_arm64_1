package hm3;

import android.view.MenuItem;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSelectUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtoneSelectUI f263368d;

    public k(RingtoneSelectUI ringtoneSelectUI) {
        this.f263368d = ringtoneSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.RingtoneSelectUI", "backBtn", null);
        RingtoneSelectUI ringtoneSelectUI = this.f263368d;
        ringtoneSelectUI.setResult(-2);
        ringtoneSelectUI.finish();
        return false;
    }
}
