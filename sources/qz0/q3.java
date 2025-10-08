package qz0;

import com.tencent.mm.plugin.account.bind.ui.GoogleFriendUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.j7;

/* loaded from: classes4.dex */
public class q3 implements j7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GoogleFriendUI f341115d;

    public q3(GoogleFriendUI googleFriendUI) {
        this.f341115d = googleFriendUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String str) {
        x8.n(str);
        GoogleFriendUI googleFriendUI = this.f341115d;
        googleFriendUI.f68839h = str;
        o3 o3Var = googleFriendUI.f68838g;
        if (o3Var != null) {
            String str2 = googleFriendUI.f68839h;
            o3Var.getClass();
            x8.n(str2);
            o3Var.f341094r = str2;
            o3Var.c();
            o3Var.q();
        }
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
