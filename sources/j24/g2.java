package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryVideoView;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class g2 implements com.tencent.mm.pluginsdk.ui.i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j2 f276314d;

    public g2(j2 j2Var) {
        this.f276314d = j2Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        j2 j2Var = this.f276314d;
        StoryVideoView storyVideoView = j2Var.f276331a;
        if ((storyVideoView == null || storyVideoView.J1) ? false : true) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(j2Var.f276340j, j17, j18, z16);
            if (j17 < 141 || j17 > 145) {
                return;
            }
            StringBuilder sb6 = new StringBuilder("initCreateVideoView test key ");
            sb6.append(j17);
            sb6.append(" value ");
            sb6.append(j18);
            sb6.append(" currVideoItem:");
            sb6.append(j2Var.f276336f);
            sb6.append(' ');
            boolean z17 = x8.f182599a;
            sb6.append(new c4());
            m2.j("MicroMsg.Gallery.StoryVideoViewMgr", sb6.toString(), null);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.i1
    public void kvStat(int i16, String str) {
    }
}
