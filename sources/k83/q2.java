package k83;

import android.view.View;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;

/* loaded from: classes12.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g3 f287581d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(g3 g3Var) {
        super(0);
        this.f287581d = g3Var;
    }

    @Override // di5.a
    public Object invoke() {
        g3 g3Var = this.f287581d;
        MultiTalkMainUI multiTalkMainUI = g3Var.f287392a;
        View viewH = g3Var.h();
        kotlin.jvm.internal.o.f(viewH, "access$getMultitalkScreenProjectorAction(...)");
        View viewG = g3Var.g();
        kotlin.jvm.internal.o.f(viewG, "access$getMultiScreenProjectRedDot(...)");
        return new j83.a(multiTalkMainUI, viewH, "screenShare", viewG);
    }
}
