package xw4;

import android.view.MenuItem;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;

/* loaded from: classes7.dex */
public class y0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizChatroomInfoUI f428133d;

    public y0(BizChatroomInfoUI bizChatroomInfoUI) {
        this.f428133d = bizChatroomInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f428133d.finish();
        return true;
    }
}
