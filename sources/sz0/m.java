package sz0;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.account.friend.ui.FindMContactAddUI;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes13.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FindMContactAddUI f359750d;

    public m(FindMContactAddUI findMContactAddUI) {
        this.f359750d = findMContactAddUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        FindMContactAddUI findMContactAddUI = this.f359750d;
        String str = findMContactAddUI.f68895t;
        if (str == null || !str.contains("2")) {
            findMContactAddUI.R6();
            return;
        }
        Intent intent = new Intent(findMContactAddUI, (Class<?>) FindMContactInviteUI.class);
        intent.putExtra("regsetinfo_ticket", findMContactAddUI.f68893r);
        intent.putExtra("login_type", findMContactAddUI.f68897v);
        intent.putExtra("regsetinfo_NextStyle", findMContactAddUI.f68896u);
        MMWizardActivity.O6(findMContactAddUI, intent);
    }
}
