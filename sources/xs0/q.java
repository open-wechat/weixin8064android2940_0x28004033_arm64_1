package xs0;

import android.app.Activity;
import com.tencent.mm.plugin.vlog.ui.thumb.SegmentClipThumbSeekBarContainer;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b2 f427438d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(b2 b2Var) {
        super(0);
        this.f427438d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        jb0.z zVar = (jb0.z) bv4.n0.c(jb0.z.class);
        b2 b2Var = this.f427438d;
        Activity context = b2Var.getContext();
        os0.d behaviorHolder = b2Var.X3();
        ((ib0.q) zVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(behaviorHolder, "behaviorHolder");
        SegmentClipThumbSeekBarContainer segmentClipThumbSeekBarContainer = new SegmentClipThumbSeekBarContainer(context);
        segmentClipThumbSeekBarContainer.setupBehaviorHolder(behaviorHolder);
        return segmentClipThumbSeekBarContainer;
    }
}
