package qz0;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;
import com.tencent.mm.plugin.account.friend.ui.InviteFriendUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class u4 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MobileFriendUI f341147d;

    public u4(MobileFriendUI mobileFriendUI) {
        this.f341147d = mobileFriendUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/MobileFriendUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MobileFriendUI mobileFriendUI = this.f341147d;
        if (i16 < mobileFriendUI.f68851e.getHeaderViewsCount()) {
            ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        rz0.a aVar = (rz0.a) mobileFriendUI.f68852f.getItem(i16 - mobileFriendUI.f68851e.getHeaderViewsCount());
        int i17 = aVar.f350860o;
        if (i17 == 1 || i17 == 2) {
            mobileFriendUI.M6(aVar);
        }
        if (aVar.f350860o == 0) {
            Intent intent = new Intent(mobileFriendUI, (Class<?>) InviteFriendUI.class);
            intent.putExtra("friend_type", 1);
            intent.putExtra("friend_user_name", aVar.i());
            intent.putExtra("friend_num", aVar.f() + "");
            intent.putExtra("friend_nick", aVar.h());
            intent.putExtra("friend_weixin_nick", aVar.g());
            intent.putExtra("friend_scene", 13);
            MobileFriendUI mobileFriendUI2 = this.f341147d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(mobileFriendUI2, arrayList2.toArray(), "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI$8", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            mobileFriendUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(mobileFriendUI2, "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI$8", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/MobileFriendUI$8", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
