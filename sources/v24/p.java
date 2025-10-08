package v24;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI;
import com.tencent.mm.ui.MMFragment;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FMessageConversationUI f377967d;

    public p(FMessageConversationUI fMessageConversationUI) {
        this.f377967d = fMessageConversationUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intentPutExtra = new Intent().putExtra("Search_Scene", 2).putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0).putExtra("MMActivity.OverrideExitAnimation", 0);
        FMessageConversationUI fMessageConversationUI = this.f377967d;
        Bundle bundle = ActivityOptions.makeSceneTransitionAnimation(fMessageConversationUI, new Pair[0]).toBundle();
        ((o10.u) ((q10.q) n0.c(q10.q.class))).da(fMessageConversationUI.getContext(), ".ui.FTSAddFriendUI", intentPutExtra, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
