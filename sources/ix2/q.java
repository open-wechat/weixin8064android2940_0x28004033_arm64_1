package ix2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class q implements DialogInterface.OnClickListener {
    public q(GroupSolitatireEditUI groupSolitatireEditUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.groupsolitaire.GroupSolitatireEditUI", "back_dialot cancel", null);
    }
}
