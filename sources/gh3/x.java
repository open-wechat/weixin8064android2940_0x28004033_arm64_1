package gh3;

import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.app.p7;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;
import vr.v1;

/* loaded from: classes.dex */
public class x implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReaderAppUI f247201d;

    public x(ReaderAppUI readerAppUI) {
        this.f247201d = readerAppUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        p7 p7Var = ((ur.d) ((v1) n0.c(v1.class))).f375172d;
        Intent intent = new Intent();
        ReaderAppUI readerAppUI = this.f247201d;
        p7Var.i(intent.putExtra("Contact_User", readerAppUI.f145847o).putExtra("reportSessionId", readerAppUI.f145846n), readerAppUI);
        return true;
    }
}
