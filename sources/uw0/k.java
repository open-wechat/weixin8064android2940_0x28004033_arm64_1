package uw0;

import android.view.MenuItem;
import com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI;

/* loaded from: classes13.dex */
public final class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizSubscribeMsgManagerUI f376331d;

    public k(BizSubscribeMsgManagerUI bizSubscribeMsgManagerUI) {
        this.f376331d = bizSubscribeMsgManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f376331d.finish();
        return false;
    }
}
