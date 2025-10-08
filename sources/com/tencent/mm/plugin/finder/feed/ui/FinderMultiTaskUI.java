package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.viewmodel.component.sr;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderMultiTaskUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderFloatBallDetailUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMultiTaskUI extends FinderFloatBallDetailUI {
    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderFloatBallDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 4;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set setU0 = ph5.n0.U0(super.importUIComponents());
        setU0.add(sr.class);
        return setU0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderLoaderFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            extras.remove("key_multi_task_common_info");
            extras.remove("KEY_VIDEO_THUMB_LOCAL_PATH");
        } else {
            extras = null;
        }
        pgVar.I3(extras);
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderMultiTaskUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.ae(this, x61.r0.CTRL_INDEX, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new re(this));
    }
}
