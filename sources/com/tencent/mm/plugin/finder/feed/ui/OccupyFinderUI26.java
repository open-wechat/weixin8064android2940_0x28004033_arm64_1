package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/OccupyFinderUI26;", "Lcom/tencent/mm/plugin/sns/ui/visiblerange/BaseSelectVisibleRangeUI;", "<init>", "()V", "com/tencent/mm/plugin/finder/feed/ui/gm", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class OccupyFinderUI26 extends BaseSelectVisibleRangeUI {
    public static final /* synthetic */ int F = 0;

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI
    public com.tencent.mm.plugin.sns.ui.x6 P6(Context context, p04.o oVar) {
        return new com.tencent.mm.plugin.sns.ui.u2(context, oVar);
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI
    public p04.o Q6() {
        return new gm(this);
    }

    @Override // com.tencent.mm.plugin.sns.ui.visiblerange.BaseSelectVisibleRangeUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.f160816p = true;
        super.onCreate(bundle);
        setMMTitle(R.string.lwa);
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderSettingPrivacyDetailUI);
        aVar.sd(this, qq1.a.Finder);
        ((kq1.a) aVar.ae(this, 12, 27010)).Xd(this, ph5.c1.j(new oh5.l("comment_scene", Integer.valueOf(getIntent().getIntExtra("key_to_comment_scene", 0))), new oh5.l("finder_tab_context_id", getIntent().getStringExtra("key_click_tab_context_id")), new oh5.l("finder_context_id", getIntent().getStringExtra("key_context_id"))));
    }
}
