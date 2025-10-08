package v24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI;

/* loaded from: classes6.dex */
public class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FMessageConversationUI f377973d;

    public u(FMessageConversationUI fMessageConversationUI) {
        this.f377973d = fMessageConversationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f377973d.finish();
        return true;
    }
}
