package xw4;

import android.view.MenuItem;
import com.tencent.mm.ui.bizchat.BizChatAtSomeoneUI;

/* loaded from: classes7.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizChatAtSomeoneUI f428011d;

    public a(BizChatAtSomeoneUI bizChatAtSomeoneUI) {
        this.f428011d = bizChatAtSomeoneUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        BizChatAtSomeoneUI bizChatAtSomeoneUI = this.f428011d;
        bizChatAtSomeoneUI.setResult(0);
        bizChatAtSomeoneUI.finish();
        return true;
    }
}
