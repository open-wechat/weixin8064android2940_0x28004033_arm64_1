package b72;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import tw4.u7;

/* loaded from: classes.dex */
public final class v implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12917a;

    public v(AnchorMilestoneShareView anchorMilestoneShareView) {
        this.f12917a = anchorMilestoneShareView;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12917a;
        u7.i(anchorMilestoneShareView.getContext(), anchorMilestoneShareView.getContext().getResources().getString(R.string.e1i), R.raw.icons_filled_done);
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12917a;
        u7.i(anchorMilestoneShareView.getContext(), anchorMilestoneShareView.getContext().getResources().getString(R.string.e1h), R.raw.icons_filled_close);
    }
}
