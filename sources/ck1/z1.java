package ck1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.ui.ReceiveTemplateMsgMgrUI;

/* loaded from: classes9.dex */
public class z1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ReceiveTemplateMsgMgrUI f24582d;

    public z1(ReceiveTemplateMsgMgrUI receiveTemplateMsgMgrUI) {
        this.f24582d = receiveTemplateMsgMgrUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f24582d.finish();
        return true;
    }
}
