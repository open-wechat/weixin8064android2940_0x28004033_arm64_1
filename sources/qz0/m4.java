package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;

/* loaded from: classes7.dex */
public class m4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileFriendUI f341073d;

    public m4(MobileFriendUI mobileFriendUI) {
        this.f341073d = mobileFriendUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rz0.p0.j(false);
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        yy0.i1.g(false, true);
        this.f341073d.finish();
    }
}
