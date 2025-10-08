package hm3;

import android.view.MenuItem;
import com.tencent.mm.plugin.ringtone.ui.RingtonePrivacyUI;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSelectUI;

/* loaded from: classes7.dex */
public final class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtoneSelectUI f263370d;

    public m(RingtoneSelectUI ringtoneSelectUI) {
        this.f263370d = ringtoneSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = RingtoneSelectUI.f149001e;
        this.f263370d.startActivity(RingtonePrivacyUI.class);
        return true;
    }
}
