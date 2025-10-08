package j43;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;

/* loaded from: classes.dex */
public class c2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276660d;

    public c2(MassSendMsgUI massSendMsgUI) {
        this.f276660d = massSendMsgUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f276660d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}
