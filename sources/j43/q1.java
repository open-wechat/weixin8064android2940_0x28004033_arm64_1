package j43;

import android.view.MenuItem;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;

/* loaded from: classes7.dex */
public class q1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MassSendMsgUI f276748d;

    public q1(MassSendMsgUI massSendMsgUI) {
        this.f276748d = massSendMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f276748d.finish();
        return true;
    }
}
