package hm3;

import androidx.lifecycle.k0;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSearchUI;

/* loaded from: classes3.dex */
public final class j implements k0 {

    /* renamed from: d */
    public final /* synthetic */ RingtoneSearchUI f263367d;

    public j(RingtoneSearchUI ringtoneSearchUI) {
        this.f263367d = ringtoneSearchUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        this.f263367d.hideVKB();
    }
}
