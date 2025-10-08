package com.tencent.mm.plugin.finder.activity;

import android.os.Bundle;
import b22.e;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityParticipateUIC;
import com.tencent.mm.plugin.finder.activity.uic.FinderActivityTabUIC;
import com.tencent.mm.plugin.finder.activity.uic.a;
import com.tencent.mm.plugin.finder.activity.uic.b;
import com.tencent.mm.plugin.finder.activity.uic.c;
import com.tencent.mm.plugin.finder.activity.uic.o;
import com.tencent.mm.plugin.finder.activity.uic.q1;
import java.util.Set;
import kotlin.Metadata;
import lq1.v;
import ph5.z;
import w12.g;
import wq4.vr2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/activity/FinderActivityProfileUI;", "Lcom/tencent/mm/plugin/finder/activity/base/ui/BaseProfileUI;", "Lwq4/vr2;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderActivityProfileUI extends BaseProfileUI<vr2> {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f96030s = 0;

    /* renamed from: r, reason: collision with root package name */
    public final b f96031r = new b();

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, x12.b
    public int H2() {
        return R.layout.adt;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 59;
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, x12.a
    /* renamed from: i6 */
    public e getF96047r() {
        return this.f96031r;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{FinderActivityTabUIC.class, o.class, FinderActivityParticipateUIC.class, a.class, c.class, q1.class});
    }

    @Override // com.tencent.mm.plugin.finder.activity.base.ui.BaseProfileUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kq1.a aVar = (kq1.a) ((kq1.a) ((v) n0.c(v.class))).Ld(this, qq1.c.FinderActivityProfileUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.xd(this, 12, 1, false);
        aVar.xd(this, 12, 3, false);
        aVar.Xd(this, g.f388338a.b(this));
    }
}
