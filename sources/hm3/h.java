package hm3;

import android.view.MenuItem;
import com.tencent.mm.plugin.ringtone.ui.RingtonePrivacyUI;

/* loaded from: classes.dex */
public final class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtonePrivacyUI f263365d;

    public h(RingtonePrivacyUI ringtonePrivacyUI) {
        this.f263365d = ringtonePrivacyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f263365d.finish();
        return true;
    }
}
