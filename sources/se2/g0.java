package se2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import qe2.z2;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f355022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var) {
        super(1);
        this.f355022d = i0Var;
    }

    public static final void a(i0 i0Var, tr1 tr1Var) {
        tr1 tr1Var2;
        if (!((zd2.v0) i0Var.P0(zd2.v0.class)).W4()) {
            m2.j("FinderLiveLotteryVisitorCardPlugin", "visitorDoneAction liveStatus:" + ((zd2.v0) i0Var.P0(zd2.v0.class)).X1, null);
            return;
        }
        View view = i0Var.f355181u;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/card/FinderLiveVisitorLotteryCardPlugin$doneAnimCallback$1", "invoke$visitorDoneAction", "(Lcom/tencent/mm/plugin/finder/lottery/card/FinderLiveVisitorLotteryCardPlugin;Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/lottery/card/FinderLiveVisitorLotteryCardPlugin$doneAnimCallback$1", "invoke$visitorDoneAction", "(Lcom/tencent/mm/plugin/finder/lottery/card/FinderLiveVisitorLotteryCardPlugin;Lcom/tencent/mm/protocal/protobuf/FinderLiveLotteryInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        v0 v0Var = i0Var.H;
        if (v0Var != null) {
            xd2.x xVar = ((z2) i0Var.P0(z2.class)).f336339m;
            if (xVar != null && (tr1Var2 = xVar.f422778d) != null) {
                tr1Var = tr1Var2;
            }
            v0Var.d(tr1Var, true);
        }
        i0Var.K0(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r12) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: se2.g0.invoke(java.lang.Object):java.lang.Object");
    }
}
