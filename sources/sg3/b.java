package sg3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;

/* loaded from: classes3.dex */
public class b implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356020d;

    public b(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356020d = facingCreateChatRoomAllInOneUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f356020d.finish();
    }
}
