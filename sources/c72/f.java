package c72;

import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import kotlin.coroutines.Continuation;
import wq4.ux3;

/* loaded from: classes13.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f20048d;

    public f(x xVar) {
        this.f20048d = xVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str = (String) obj;
        x xVar = this.f20048d;
        boolean z16 = xVar.f20183v;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!z16) {
            return f0Var;
        }
        ux3 ux3Var = xVar.f20179r;
        boolean z17 = false;
        if (!kotlin.jvm.internal.o.b(str, ux3Var != null ? ux3Var.getString(0) : null)) {
            return f0Var;
        }
        xVar.f20183v = false;
        LiveBottomSheetPanel liveBottomSheetPanel = xVar.Y3().f20100d;
        if (liveBottomSheetPanel != null && liveBottomSheetPanel.isShowing) {
            z17 = true;
        }
        if (z17) {
            Object objN3 = x.N3(xVar, "resourceLoadFinish", continuation);
            return objN3 == uh5.a.f373049d ? objN3 : f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j(xVar.f20174m, "waitingInitMaasResurceDownload " + str + " but panel hide!", null);
        return f0Var;
    }
}
