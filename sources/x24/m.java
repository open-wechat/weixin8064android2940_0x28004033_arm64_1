package x24;

import android.app.ActivityOptions;
import android.content.Intent;
import android.util.Pair;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.subapp.ui.pluginapp.AddMoreFriendsUI;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddMoreFriendsUI f419555d;

    public m(AddMoreFriendsUI addMoreFriendsUI) {
        this.f419555d = addMoreFriendsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intentPutExtra = new Intent().putExtra("Search_Scene", 2).putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0).putExtra("MMActivity.OverrideExitAnimation", 0);
        AddMoreFriendsUI addMoreFriendsUI = this.f419555d;
        ((o10.u) ((q10.q) n0.c(q10.q.class))).da(addMoreFriendsUI.getContext(), ".ui.FTSAddFriendUI", intentPutExtra.putExtra("report_add_friends_sessionid", ((i) addMoreFriendsUI.component(i.class)).B3()), (oj.C() || addMoreFriendsUI.isVASValid()) ? null : ActivityOptions.makeSceneTransitionAnimation(addMoreFriendsUI, new Pair[0]).toBundle());
        i iVar = (i) addMoreFriendsUI.component(i.class);
        iVar.getClass();
        ah0.v.J(null, new g(iVar));
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
