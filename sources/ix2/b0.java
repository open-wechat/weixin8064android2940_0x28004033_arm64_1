package ix2;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;

/* loaded from: classes3.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274889d;

    public b0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274889d = groupSolitatireEditUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f274889d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
