package xw4;

import android.view.MenuItem;
import com.tencent.mm.ui.bizchat.BizChatFavUI;

/* loaded from: classes7.dex */
public class v implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizChatFavUI f428127d;

    public v(BizChatFavUI bizChatFavUI) {
        this.f428127d = bizChatFavUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f428127d.finish();
        return true;
    }
}
