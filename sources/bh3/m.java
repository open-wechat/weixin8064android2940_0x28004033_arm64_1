package bh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;

/* loaded from: classes6.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f16048d;

    public m(ComposeUI composeUI) {
        this.f16048d = composeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ComposeUI composeUI = this.f16048d;
        MailAddrsViewControl mailAddrsViewControl = composeUI.f145620f;
        if (mailAddrsViewControl != null) {
            mailAddrsViewControl.getAddrsString();
        }
        composeUI.f145624l1.onClick(null);
        return false;
    }
}
