package hm3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import com.tencent.mm.plugin.ringtone.ui.RingtoneHistoryUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.g4;

/* loaded from: classes4.dex */
public final class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RingtoneHistoryUI f263362d;

    public e(RingtoneHistoryUI ringtoneHistoryUI) {
        this.f263362d = ringtoneHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        RingtoneHistoryUI ringtoneHistoryUI = this.f263362d;
        LayoutInflater.from(ringtoneHistoryUI);
        i1 i1Var = new i1((Context) ringtoneHistoryUI, 1, false);
        g4 g4Var = new g4(ringtoneHistoryUI);
        new g4(ringtoneHistoryUI);
        c cVar = c.f263360d;
        d dVar = new d(ringtoneHistoryUI);
        g4Var.clear();
        g4 g4Var2 = new g4(ringtoneHistoryUI);
        cVar.onCreateMMMenu(g4Var2);
        if (g4Var2.z()) {
            m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = cVar;
            i1Var.f198469q = dVar;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        return false;
    }
}
