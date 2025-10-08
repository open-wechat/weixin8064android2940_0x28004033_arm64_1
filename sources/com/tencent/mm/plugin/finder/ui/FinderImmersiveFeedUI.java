package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.lo;
import com.tencent.mm.plugin.finder.viewmodel.component.oo;
import com.tencent.mm.plugin.finder.viewmodel.component.rn;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderImmersiveFeedUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes2.dex */
public final class FinderImmersiveFeedUI extends MMFinderUI {

    /* renamed from: q */
    public int f120917q = -1;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        T6();
        return getIntent().hasExtra("key_newlife_comment_scene") ? getIntent().getIntExtra("key_newlife_comment_scene", 0) : this.f120917q == 2 ? 192 : 199;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    public final void T6() {
        if (this.f120917q == -1) {
            FinderItem finderItemH = cl2.k.f24702a.h(getIntent().getLongExtra("intent_feed_id", 0L));
            this.f120917q = finderItemH != null ? finderItemH.getMediaType() : 4;
        }
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{oo.class, FinderImmersiveImageUIC.class, FinderImmersiveVideoUIC.class, lo.class, rn.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.t8.class)), zl2.x0.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.z4.class)), FinderBulletUIC.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.i6.class))});
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        T6();
        super.onCreate(bundle);
        long longExtra = getIntent().getLongExtra("intent_feed_id", 0L);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderImmersiveFeedUI);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, "FinderImmersiveFeedUI");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 40, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new i7(this, longExtra));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        if (wk5.i0.w(strC, "7-2-211", false)) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(this, 12, 3, false);
        }
    }
}
