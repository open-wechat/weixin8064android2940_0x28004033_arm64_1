package ix2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274960d;

    public p(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274960d = groupSolitatireEditUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "back_dialot ok", null);
        gx2.p pVarDa = ((cx2.e) bv4.n0.c(cx2.e.class)).da();
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274960d;
        hx2.a aVar = groupSolitatireEditUI.C;
        int i17 = groupSolitatireEditUI.I;
        if (i17 == 3 || i17 == 4) {
            i17 = 3;
        }
        pVarDa.g(aVar, i17, 2, groupSolitatireEditUI.G);
        groupSolitatireEditUI.finish();
    }
}
