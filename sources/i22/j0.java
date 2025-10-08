package i22;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.music.uic.FinderMusicTopicHeaderUIC;
import com.tencent.mm.plugin.finder.activity.uic.w1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import fk2.x1;
import pp2.k9;
import t42.l7;
import wq4.al2;
import wq4.bb2;
import wq4.jb2;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class j0 extends w1 {

    /* renamed from: v */
    public int f266319v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int B3(int i16) {
        return this.f266319v;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int C3() {
        return 138;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int D3() {
        return getActivity().getIntent().getIntExtra("key_latest_index", 0);
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public FinderTabUIC E3() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(k0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (FinderTabUIC) c1VarA;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public int G3() {
        return 15;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC
    public boolean J3() {
        return 1 == this.f96033d;
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.w1
    public void Q3() throws Resources.NotFoundException {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        FinderMusicTopicHeaderUIC finderMusicTopicHeaderUIC = (FinderMusicTopicHeaderUIC) d05.z.f207384a.a(activity).a(FinderMusicTopicHeaderUIC.class);
        h22.g gVarN3 = finderMusicTopicHeaderUIC.N3();
        jb2 jb2Var = gVarN3.f258442a;
        bb2 bb2Var = jb2Var != null ? (bb2) jb2Var.getCustom(3) : null;
        FinderItem finderItemD = gVarN3.d();
        q52.h hVar = gVarN3.f258446e;
        if (hVar.f333209b == null && finderItemD != null) {
            hVar.f333209b = finderItemD;
            hVar.d(bb2Var);
        }
        finderMusicTopicHeaderUIC.I3();
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.w1
    public void R3() {
        jb2 jb2Var;
        bb2 bb2Var;
        jb2 jb2Var2;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) ((k9) d05.z.f207384a.a(activity).c(k9.class))).J3();
        Intent intent = getActivity().getIntent();
        long longExtra = intent != null ? intent.getLongExtra("key_feed_id", 0L) : 0L;
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        vr2 vr2Var = (vr2) ((k0) d05.z.f207384a.a(activity2).a(k0.class)).f11280w;
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("source_feedid", ah0.v.t(longExtra));
        String string = null;
        lVarArr[1] = new oh5.l("audioid", (vr2Var == null || (jb2Var2 = (jb2) vr2Var.getCustom(19)) == null) ? null : jb2Var2.getString(15));
        if (vr2Var != null && (jb2Var = (jb2) vr2Var.getCustom(19)) != null && (bb2Var = (bb2) jb2Var.getCustom(3)) != null) {
            string = bb2Var.getString(12);
        }
        lVarArr[2] = new oh5.l("songid", string);
        lVarArr[3] = new oh5.l("music_profile_tab_type", Integer.valueOf(this.f96033d));
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).gc("", "page_pull_up_refresh", x1.f230685a.b(al2VarJ3, ph5.c1.j(lVarArr)), 1, false);
    }

    @Override // com.tencent.mm.plugin.finder.activity.uic.w1, com.tencent.mm.plugin.finder.activity.base.uic.FinderBaseContentUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f266319v = getIntent().getIntExtra("key_topic_type", 15);
        super.onCreate(bundle);
        ((l7) ((oh5.n) P3().f101173u).getValue()).f361076f = (((Number) a20.f118939a.c0().p()).intValue() - 1) * 2;
        I3().f429106b.setEnableRefresh(false);
        ViewGroup.LayoutParams layoutParams = I3().f429106b.getLayoutParams();
        androidx.coordinatorlayout.widget.c cVar = layoutParams instanceof androidx.coordinatorlayout.widget.c ? (androidx.coordinatorlayout.widget.c) layoutParams : null;
        if (cVar != null) {
            ((ViewGroup.MarginLayoutParams) cVar).bottomMargin = (int) getDimension(R.dimen.bw);
            I3().f429106b.setLayoutParams(cVar);
        }
    }
}
