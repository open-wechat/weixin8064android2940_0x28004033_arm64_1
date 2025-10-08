package sg3;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;

/* loaded from: classes3.dex */
public class a implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356019d;

    public a(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356019d = facingCreateChatRoomAllInOneUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = this.f356019d;
        AppCompatActivity context = facingCreateChatRoomAllInOneUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        facingCreateChatRoomAllInOneUI.finish();
    }
}
