package v24;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI;
import com.tencent.mm.plugin.subapp.ui.pluginapp.AddMoreFriendsUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FMessageConversationUI f377972d;

    public t(FMessageConversationUI fMessageConversationUI) {
        this.f377972d = fMessageConversationUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent(this.f377972d, (Class<?>) AddMoreFriendsUI.class);
        intent.putExtra("invite_friend_scene", 3);
        FMessageConversationUI fMessageConversationUI = this.f377972d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(fMessageConversationUI, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$6", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        fMessageConversationUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(fMessageConversationUI, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$6", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }
}
