package w42;

import android.content.Context;
import androidx.recyclerview.widget.l1;
import com.tencent.mm.plugin.finder.feed.flow.FlowLayoutManager;

/* loaded from: classes14.dex */
public class c extends l1 {

    /* renamed from: n */
    public final /* synthetic */ FlowLayoutManager f388880n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FlowLayoutManager flowLayoutManager, Context context) {
        super(context);
        this.f388880n = flowLayoutManager;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v0 android.graphics.PointF, still in use, count: 2, list:
          (r1v0 android.graphics.PointF) from 0x00f5: PHI (r1v1 android.graphics.PointF) = (r1v0 android.graphics.PointF), (r1v3 android.graphics.PointF) binds: [B:59:0x00d4, B:68:0x015d] A[DONT_GENERATE, DONT_INLINE]
          (r1v0 android.graphics.PointF) from 0x0045: MOVE (r16v8 android.graphics.PointF) = (r1v0 android.graphics.PointF)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    @Override // androidx.recyclerview.widget.d3
    public android.graphics.PointF a(int r22) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w42.c.a(int):android.graphics.PointF");
    }
}
