package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.viewmodel.component.c00;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.t40;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import java.util.Set;
import kotlin.Metadata;
import wq4.al2;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSelfUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lpp2/p9;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderSelfUI extends MMFinderUI implements pp2.p9 {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 95;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{t40.class, c00.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.p7.class)), vi2.p4.class, xo2.f.class, h12.d2.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.s4.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.r4.class))});
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        hideActionbarLine();
        setBackBtn(new df(this));
        al2 al2VarJ3 = ((jz) ((pp2.k9) d05.z.f207384a.a(this).c(pp2.k9.class))).J3();
        long longExtra = getIntent().getLongExtra("key_ref_feed_id", 0L);
        int intExtra = getIntent().getIntExtra("key_ref_comment_scene", 0);
        String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(longExtra, intExtra);
        kq1.a aVar = (kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderSelfUI);
        aVar.sd(this, qq1.a.Finder);
        aVar.xd(this, 40, 1, false);
        oh5.l[] lVarArr = new oh5.l[7];
        fk2.k2 k2Var = fk2.k2.f230402a;
        FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
        lVarArr[0] = new oh5.l("enterscene", Integer.valueOf(finderFeedReportObject != null ? finderFeedReportObject.getEnterScene() : 0));
        lVarArr[1] = new oh5.l("finder_context_id", al2VarJ3.getString(1));
        lVarArr[2] = new oh5.l("finder_tab_context_id", al2VarJ3.getString(2));
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5)));
        lVarArr[4] = new oh5.l("source_feedid", ah0.v.t(longExtra));
        lVarArr[5] = new oh5.l("source_feed_commentScene", Integer.valueOf(intExtra));
        lVarArr[6] = new oh5.l("source_feed_sessionbuffer", strMd);
        aVar.Xd(this, ph5.c1.j(lVarArr));
    }
}
