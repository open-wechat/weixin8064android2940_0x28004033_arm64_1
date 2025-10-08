package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;

/* loaded from: classes7.dex */
public class q4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileFriendUI f341116d;

    public q4(MobileFriendUI mobileFriendUI) {
        this.f341116d = mobileFriendUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        MobileFriendUI mobileFriendUI = this.f341116d;
        if (mobileFriendUI.f68855i != null) {
            rg0.j1.d().d(mobileFriendUI.f68855i);
        }
    }
}
