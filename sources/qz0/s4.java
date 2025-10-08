package qz0;

import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.j7;

/* loaded from: classes7.dex */
public class s4 implements j7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileFriendUI f341131d;

    public s4(MobileFriendUI mobileFriendUI) {
        this.f341131d = mobileFriendUI;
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
        MobileFriendUI mobileFriendUI = this.f341131d;
        mobileFriendUI.f68856m = str;
        z3 z3Var = mobileFriendUI.f68852f;
        if (z3Var != null) {
            h4 h4Var = (h4) z3Var;
            String strTrim = mobileFriendUI.f68856m.trim();
            x8.n(strTrim);
            h4Var.f341039o = strTrim;
            h4Var.c();
            h4Var.q();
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
