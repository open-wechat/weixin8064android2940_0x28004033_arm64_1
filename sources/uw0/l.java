package uw0;

import android.view.MenuItem;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI;

/* loaded from: classes9.dex */
public class l implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SubscribeMsgDetailUI f376334d;

    public l(SubscribeMsgDetailUI subscribeMsgDetailUI) {
        this.f376334d = subscribeMsgDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = SubscribeMsgDetailUI.f67737v;
        SubscribeMsgDetailUI subscribeMsgDetailUI = this.f376334d;
        subscribeMsgDetailUI.M6();
        subscribeMsgDetailUI.finish();
        return false;
    }
}
