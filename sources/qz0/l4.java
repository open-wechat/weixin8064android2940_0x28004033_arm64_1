package qz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;

/* loaded from: classes7.dex */
public class l4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileFriendUI f341067d;

    public l4(MobileFriendUI mobileFriendUI) {
        this.f341067d = mobileFriendUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11438, 6);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileFriendUI", "[cpan] kv report logid:%d scene:%d", 11438, 6);
        rz0.p0.j(true);
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        yy0.i1.g(true, true);
        int i17 = MobileFriendUI.f68850p;
        this.f341067d.L6();
    }
}
