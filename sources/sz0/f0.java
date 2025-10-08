package sz0;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.view.MenuItem;
import com.tencent.mm.plugin.account.friend.ui.InviteFriendUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import tw4.t4;

/* loaded from: classes6.dex */
public class f0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ HashMap f359726d;

    /* renamed from: e */
    public final /* synthetic */ Uri f359727e;

    /* renamed from: f */
    public final /* synthetic */ String f359728f;

    /* renamed from: g */
    public final /* synthetic */ i0 f359729g;

    public f0(i0 i0Var, HashMap map, Uri uri, String str) {
        this.f359729g = i0Var;
        this.f359726d = map;
        this.f359727e = uri;
        this.f359728f = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str = ((Object) menuItem.getTitle()) + "";
        Intent intent = new Intent();
        HashMap map = this.f359726d;
        intent.setComponent(new ComponentName(((ResolveInfo) map.get(str)).activityInfo.packageName, ((ResolveInfo) map.get(str)).activityInfo.name));
        intent.setAction("android.intent.action.SENDTO");
        intent.setData(this.f359727e);
        intent.putExtra("sms_body", this.f359728f);
        InviteFriendUI inviteFriendUI = this.f359729g.f359740d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(inviteFriendUI, arrayList.toArray(), "com/tencent/mm/plugin/account/friend/ui/InviteFriendUI$1$4", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        inviteFriendUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(inviteFriendUI, "com/tencent/mm/plugin/account/friend/ui/InviteFriendUI$1$4", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
