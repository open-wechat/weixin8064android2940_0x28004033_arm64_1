package bh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.qqmail.ui.MailAddrProfileUI;

/* loaded from: classes.dex */
public class d2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MailAddrProfileUI f15969d;

    public d2(MailAddrProfileUI mailAddrProfileUI) {
        this.f15969d = mailAddrProfileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MailAddrProfileUI mailAddrProfileUI = this.f15969d;
        mailAddrProfileUI.hideVKB();
        mailAddrProfileUI.finish();
        return true;
    }
}
