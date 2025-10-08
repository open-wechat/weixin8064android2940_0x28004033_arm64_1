package sg3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import nt0.n8;

/* loaded from: classes13.dex */
public class f implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356024d;

    public f(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356024d = facingCreateChatRoomAllInOneUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        int i16 = FacingCreateChatRoomAllInOneUI.f145538l1;
        this.f356024d.getClass();
        n8.e().c(r61.i.CTRL_INDEX);
    }
}
