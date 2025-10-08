package bh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.qqmail.ui.MailImageDownloadUI;

/* loaded from: classes3.dex */
public class t2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MailImageDownloadUI f16123d;

    public t2(MailImageDownloadUI mailImageDownloadUI) {
        this.f16123d = mailImageDownloadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        MailImageDownloadUI mailImageDownloadUI = this.f16123d;
        s1Var.d((com.tencent.mm.modelbase.n1) mailImageDownloadUI.f145687o);
        mailImageDownloadUI.finish();
        return true;
    }
}
