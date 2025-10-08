package bh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.qqmail.ui.MailWebViewUI;

/* loaded from: classes6.dex */
public class a3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailWebViewUI f15939d;

    public a3(MailWebViewUI mailWebViewUI) {
        this.f15939d = mailWebViewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f15939d.finish();
        return true;
    }
}
