package qz0;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;

/* loaded from: classes.dex */
public class o4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileFriendUI f341096d;

    public o4(MobileFriendUI mobileFriendUI) {
        this.f341096d = mobileFriendUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        MobileFriendUI mobileFriendUI = this.f341096d;
        AppCompatActivity context = mobileFriendUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        mobileFriendUI.finish();
    }
}
