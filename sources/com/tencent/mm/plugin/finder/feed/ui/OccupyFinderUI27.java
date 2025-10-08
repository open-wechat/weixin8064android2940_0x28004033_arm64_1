package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.plugin.finder.view.crit.LiveCritBuffAnimView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritAnounceView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritBuffView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;
import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoneView;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.y55;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI27;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class OccupyFinderUI27 extends MMLiveFinderUI {

    /* renamed from: s */
    public static final /* synthetic */ int f103862s = 0;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b07;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((LivePkCritAnounceView) findViewById(R.id.vk)).d();
        LivePkCritAnounceView livePkCritAnounceView = (LivePkCritAnounceView) findViewById(R.id.vh);
        LinkedList linkedList = new LinkedList();
        y55 y55Var = new y55();
        y55Var.set(1, 10L);
        y55Var.set(0, 3);
        y55Var.set(3, "MMFinderLiveGift100001");
        linkedList.add(y55Var);
        y55 y55Var2 = new y55();
        y55Var2.set(1, 10L);
        y55Var2.set(0, 3);
        y55Var2.set(3, "MMFinderLiveGift100002");
        linkedList.add(y55Var2);
        livePkCritAnounceView.j(linkedList, 1.5f);
        LivePkCritAnounceView livePkCritAnounceView2 = (LivePkCritAnounceView) findViewById(R.id.vi);
        LinkedList linkedList2 = new LinkedList();
        y55 y55Var3 = new y55();
        y55Var3.set(1, 10L);
        y55Var3.set(0, 2);
        linkedList2.add(y55Var3);
        livePkCritAnounceView2.j(linkedList2, 3.0f);
        LivePkCritAnounceView livePkCritAnounceView3 = (LivePkCritAnounceView) findViewById(R.id.vj);
        LinkedList linkedList3 = new LinkedList();
        y55 y55Var4 = new y55();
        y55Var4.set(1, 10L);
        y55Var4.set(0, 1);
        y55Var4.set(3, "MMFinderLiveGift100001");
        linkedList3.add(y55Var4);
        y55 y55Var5 = new y55();
        y55Var5.set(1, 10L);
        y55Var5.set(0, 1);
        y55Var5.set(3, "MMFinderLiveGift100002");
        linkedList3.add(y55Var5);
        livePkCritAnounceView3.j(linkedList3, 2.6f);
        LivePkCritDoingView livePkCritDoingView = (LivePkCritDoingView) findViewById(R.id.nyl);
        livePkCritDoingView.m(30);
        LinkedList linkedList4 = new LinkedList();
        y55 y55Var6 = new y55();
        y55Var6.set(1, 10L);
        y55Var6.set(2, 3L);
        y55Var6.set(0, 3);
        y55Var6.set(3, "MMFinderLiveGift100001");
        linkedList4.add(y55Var6);
        y55 y55Var7 = new y55();
        y55Var7.set(1, 10L);
        y55Var7.set(2, 7L);
        y55Var7.set(0, 3);
        y55Var7.set(3, "MMFinderLiveGift100002");
        linkedList4.add(y55Var7);
        livePkCritDoingView.l(linkedList4, im.f104416d);
        LivePkCritDoingView livePkCritDoingView2 = (LivePkCritDoingView) findViewById(R.id.nym);
        livePkCritDoingView2.m(30);
        LinkedList linkedList5 = new LinkedList();
        y55 y55Var8 = new y55();
        y55Var8.set(1, 10L);
        y55Var8.set(2, 2L);
        y55Var8.set(0, 2);
        linkedList5.add(y55Var8);
        livePkCritDoingView2.l(linkedList5, jm.f104461d);
        LivePkCritDoingView livePkCritDoingView3 = (LivePkCritDoingView) findViewById(R.id.nyn);
        livePkCritDoingView3.m(30);
        livePkCritDoingView3.setScope(kotlinx.coroutines.h2.f293122d);
        LinkedList linkedList6 = new LinkedList();
        y55 y55Var9 = new y55();
        y55Var9.set(1, 10L);
        y55Var9.set(2, 3L);
        y55Var9.set(0, 1);
        y55Var9.set(3, "MMFinderLiveGift100001");
        linkedList6.add(y55Var9);
        y55 y55Var10 = new y55();
        y55Var10.set(1, 10L);
        y55Var10.set(2, 7L);
        y55Var10.set(0, 1);
        y55Var10.set(3, "MMFinderLiveGift100002");
        linkedList6.add(y55Var10);
        livePkCritDoingView3.l(linkedList6, km.f104489d);
        LivePkCritDoneView livePkCritDoneView = (LivePkCritDoneView) findViewById(R.id.nyo);
        LinkedList linkedList7 = new LinkedList();
        y55 y55Var11 = new y55();
        y55Var11.set(1, 10L);
        y55Var11.set(2, 3L);
        y55Var11.set(0, 3);
        y55Var11.set(3, "MMFinderLiveGift100001");
        linkedList7.add(y55Var11);
        y55 y55Var12 = new y55();
        y55Var12.set(1, 10L);
        y55Var12.set(2, 8L);
        y55Var12.set(0, 3);
        y55Var12.set(3, "MMFinderLiveGift100002");
        linkedList7.add(y55Var12);
        livePkCritDoneView.c(3, linkedList7);
        LivePkCritDoneView livePkCritDoneView2 = (LivePkCritDoneView) findViewById(R.id.nyp);
        LinkedList linkedList8 = new LinkedList();
        y55 y55Var13 = new y55();
        y55Var13.set(1, 10L);
        y55Var13.set(2, 3L);
        y55Var13.set(0, 3);
        y55Var13.set(3, "MMFinderLiveGift100001");
        linkedList8.add(y55Var13);
        y55 y55Var14 = new y55();
        y55Var14.set(1, 10L);
        y55Var14.set(2, 7L);
        y55Var14.set(0, 3);
        y55Var14.set(3, "MMFinderLiveGift100002");
        linkedList8.add(y55Var14);
        livePkCritDoneView2.c(5, linkedList8);
        LivePkCritDoneView livePkCritDoneView3 = (LivePkCritDoneView) findViewById(R.id.nyq);
        LinkedList linkedList9 = new LinkedList();
        y55 y55Var15 = new y55();
        y55Var15.set(1, 10L);
        y55Var15.set(2, 10L);
        y55Var15.set(0, 3);
        y55Var15.set(3, "MMFinderLiveGift100001");
        linkedList9.add(y55Var15);
        y55 y55Var16 = new y55();
        y55Var16.set(1, 10L);
        y55Var16.set(2, 10L);
        y55Var16.set(0, 3);
        y55Var16.set(3, "MMFinderLiveGift100002");
        linkedList9.add(y55Var16);
        livePkCritDoneView3.c(4, linkedList9);
        LivePkCritBuffView livePkCritBuffView = (LivePkCritBuffView) findViewById(R.id.nyu);
        livePkCritBuffView.e(1.5f);
        livePkCritBuffView.f(30);
        ((LivePkCritBuffView) findViewById(R.id.nyv)).g();
        ((LivePkCritBuffView) findViewById(R.id.nyw)).d(7655);
        ((Button) findViewById(R.id.b1r)).setOnClickListener(new hm((LiveCritBuffAnimView) findViewById(R.id.b1s)));
    }
}
