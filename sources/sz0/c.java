package sz0;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.account.friend.ui.FindMContactAddUI;

/* loaded from: classes10.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FindMContactAddUI f359712d;

    public c(FindMContactAddUI findMContactAddUI) {
        this.f359712d = findMContactAddUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        FindMContactAddUI findMContactAddUI = this.f359712d;
        AppCompatActivity context = findMContactAddUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        findMContactAddUI.f68900y = true;
        findMContactAddUI.finish();
    }
}
