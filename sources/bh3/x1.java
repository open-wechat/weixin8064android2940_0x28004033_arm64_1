package bh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.qqmail.ui.MailAddrListUI;

/* loaded from: classes3.dex */
public class x1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrListUI f16150d;

    public x1(MailAddrListUI mailAddrListUI) {
        this.f16150d = mailAddrListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MailAddrListUI mailAddrListUI = this.f16150d;
        mailAddrListUI.setResult(0);
        mailAddrListUI.finish();
        return true;
    }
}
