package j43;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;

/* loaded from: classes.dex */
public class n0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276733d;

    public n0(MassSendHistoryUI massSendHistoryUI) {
        this.f276733d = massSendHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        intent.putExtra("Contact_User", "masssendapp");
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.i(intent, this.f276733d);
        return true;
    }
}
