package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.GoogleFriendUI;

/* loaded from: classes4.dex */
public class t3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GoogleFriendUI f341138d;

    public t3(GoogleFriendUI googleFriendUI) {
        this.f341138d = googleFriendUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        GoogleFriendUI googleFriendUI = this.f341138d;
        googleFriendUI.f68844p = true;
        rg0.j1.d().d(googleFriendUI.f68846r);
    }
}
