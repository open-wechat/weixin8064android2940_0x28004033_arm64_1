package hm3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ringtone.ui.RingtoneHistoryUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class f implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RingtoneHistoryUI f263363d;

    public f(RingtoneHistoryUI ringtoneHistoryUI) {
        this.f263363d = ringtoneHistoryUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        RingtoneHistoryUI ringtoneHistoryUI = this.f263363d;
        g4Var.d(1, ringtoneHistoryUI.getContext().getResources().getColor(R.color.f35373ac), ringtoneHistoryUI.getContext().getString(R.string.b7k));
    }
}
