package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.l70;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderTimelineLbsUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderTimelineLbsUI extends MMFinderUI {

    /* renamed from: q */
    public static final /* synthetic */ int f103826q = 0;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f118940a0).getValue()).p()).intValue() == 1 ? 15 : 34;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        a20 a20Var = a20.f118939a;
        return ((Number) ((o32.g) ((oh5.n) a20.f118940a0).getValue()).p()).intValue() == 1 ? 3 : 5;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.o1.a(l70.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.f6g);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("finder_tl_nearby_tab");
        setBackBtn(new qk(this));
        setTitleBarClickListener(new rk(this), new sk(this));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "FinderTimelineLbsUI");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 40, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new tk(this));
    }
}
