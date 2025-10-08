package bh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.plugin.qqmail.ui.MailAddrListUI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class z1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrListUI f16169d;

    public z1(MailAddrListUI mailAddrListUI) {
        this.f16169d = mailAddrListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MailAddrListUI mailAddrListUI = this.f16169d;
        c2 c2Var = mailAddrListUI.f145660i;
        c2Var.getClass();
        ArrayList arrayList = new ArrayList();
        HashMap map = (HashMap) c2Var.f15959e;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add((xg3.u) map.get((String) it.next()));
        }
        ComposeUI.f145617p1 = arrayList;
        mailAddrListUI.setResult(-1);
        mailAddrListUI.finish();
        return true;
    }
}
