package sz0;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;

/* loaded from: classes10.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMContactInviteUI f359762d;

    public o(FindMContactInviteUI findMContactInviteUI) {
        this.f359762d = findMContactInviteUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        FindMContactInviteUI findMContactInviteUI = this.f359762d;
        AppCompatActivity context = findMContactInviteUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        findMContactInviteUI.f68917x = true;
        findMContactInviteUI.finish();
    }
}
