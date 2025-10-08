package bh3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.MailAddrListUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.tools.j7;

/* loaded from: classes6.dex */
public class u1 implements j7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrListUI f16127d;

    public u1(MailAddrListUI mailAddrListUI) {
        this.f16127d = mailAddrListUI;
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
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        MailAddrListUI mailAddrListUI = this.f16127d;
        mailAddrListUI.f145661m = mailAddrListUI.f145659h.e(str.toLowerCase().trim());
        if (mailAddrListUI.f145661m.size() == 0) {
            mailAddrListUI.f145657f.setText(R.string.hjs);
            mailAddrListUI.f145657f.setVisibility(0);
            mailAddrListUI.enableOptionMenu(false);
        } else {
            mailAddrListUI.f145657f.setVisibility(8);
            mailAddrListUI.enableOptionMenu(true);
        }
        mailAddrListUI.f145660i.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String str) {
        return false;
    }
}
