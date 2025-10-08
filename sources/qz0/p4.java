package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;

/* loaded from: classes4.dex */
public class p4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileFriendUI f341105d;

    public p4(MobileFriendUI mobileFriendUI) {
        this.f341105d = mobileFriendUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f341105d.finish();
    }
}
