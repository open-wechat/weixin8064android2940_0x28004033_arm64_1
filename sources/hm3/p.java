package hm3;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.ringtone.ui.RingtoneSettingsUI;
import com.tencent.mm.plugin.ringtone.uic.v;
import d05.z;

/* loaded from: classes9.dex */
public final class p implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtoneSettingsUI f263373d;

    public p(RingtoneSettingsUI ringtoneSettingsUI) {
        this.f263373d = ringtoneSettingsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        RingtoneSettingsUI activity = this.f263373d;
        AppCompatActivity context = activity.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        kotlin.jvm.internal.o.g(activity, "activity");
        int i16 = ((v) z.f207384a.a(activity).a(v.class)).f149166e;
        ((xo2.f) ((yp2.b) z.f207384a.a(context).c(yp2.b.class))).B3(7, new tl3.k(i16, context));
        return true;
    }
}
