package hm3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.ringtone.ui.RingtoneHistoryUI;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes4.dex */
public final class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtoneHistoryUI f263359d;

    public b(RingtoneHistoryUI ringtoneHistoryUI) {
        this.f263359d = ringtoneHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = RingtoneHistoryUI.f148999e;
        RingtoneHistoryUI ringtoneHistoryUI = this.f263359d;
        ringtoneHistoryUI.getClass();
        i1 i1Var = new i1((Context) ringtoneHistoryUI.getContext(), 1, true);
        i1Var.f198461i = new f(ringtoneHistoryUI);
        i1Var.f198469q = new g(ringtoneHistoryUI);
        i1Var.s(false);
        i1Var.e(false);
        i1Var.u();
        return true;
    }
}
