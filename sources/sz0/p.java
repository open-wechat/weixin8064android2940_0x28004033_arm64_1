package sz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;

/* loaded from: classes10.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMContactInviteUI f359764d;

    public p(FindMContactInviteUI findMContactInviteUI) {
        this.f359764d = findMContactInviteUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        FindMContactInviteUI findMContactInviteUI = this.f359764d;
        findMContactInviteUI.f68917x = true;
        findMContactInviteUI.finish();
    }
}
