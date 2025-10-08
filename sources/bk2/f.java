package bk2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import wq4.ku1;
import wq4.ou1;

/* loaded from: classes3.dex */
public final class f implements to.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yj2.o0 f16687a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f16688b;

    public f(yj2.o0 o0Var, i iVar) {
        this.f16687a = o0Var;
        this.f16688b = iVar;
    }

    @Override // to.o
    public void a(uo.a danmaku, xo.m touchPoint, xo.d clickResult) throws Resources.NotFoundException {
        View f118019e;
        kotlin.jvm.internal.o.g(danmaku, "danmaku");
        kotlin.jvm.internal.o.g(touchPoint, "touchPoint");
        kotlin.jvm.internal.o.g(clickResult, "clickResult");
        float f16 = touchPoint.f425686d + (danmaku.f374543u / 2.0f);
        float f17 = touchPoint.f425687e + danmaku.f374544v;
        if (f16 <= 0.0f || f17 <= 0.0f) {
            m2.s(this.f16687a.f437349l, "danmakuClick: error xOffset=" + f16 + ", yOffset=" + f17, null);
            return;
        }
        i iVar = this.f16688b;
        long j16 = this.f16687a.f437299e;
        iVar.getClass();
        uo.h hVar = danmaku instanceof uo.h ? (uo.h) danmaku : null;
        if (hVar != null) {
            wo.n nVar = hVar.E;
            yj2.x0 x0Var = nVar instanceof yj2.x0 ? (yj2.x0) nVar : null;
            if (x0Var != null) {
                Object obj = ((uo.h) danmaku).f374547y;
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveMsgProxy");
                ou1 ou1Var = (ou1) obj;
                String str = iVar.f16716p;
                StringBuilder sb6 = new StringBuilder("danmakuClick: xOffset=");
                sb6.append(f16);
                sb6.append(", yOffset=");
                sb6.append(f17);
                sb6.append(", info=[time:");
                ku1 ku1Var = (ku1) ou1Var.getCustom(0);
                sb6.append(ku1Var != null ? Integer.valueOf(ku1Var.getInteger(17)) : null);
                sb6.append(",nickname:");
                ku1 ku1Var2 = (ku1) ou1Var.getCustom(0);
                sb6.append(ku1Var2 != null ? ku1Var2.getString(0) : null);
                sb6.append(",content:");
                ku1 ku1Var3 = (ku1) ou1Var.getCustom(0);
                sb6.append(ku1Var3 != null ? ku1Var3.getString(2) : null);
                sb6.append("}]");
                m2.j(str, sb6.toString(), null);
                ku1 ku1Var4 = (ku1) ou1Var.getCustom(0);
                if (ku1Var4 != null) {
                    ku1Var4.getString(6);
                }
                x0Var.f437377d.setBackgroundResource(R.drawable.a1l);
                danmaku.f374546x = true;
                yj2.o oVar = iVar.f16719s;
                if (oVar != null) {
                    to.p pVarI = ((yj2.o0) oVar).i();
                    pVarI.h(true);
                    pVarI.e();
                    y1 y1Var = (y1) iVar.W0(y1.class);
                    if (y1Var != null) {
                        y1Var.f16815r.performClick();
                    }
                }
                yj2.p pVar = iVar.f16717q;
                if (pVar == null || (f118019e = pVar.getF118019e()) == null) {
                    return;
                }
                Context context = f118019e.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                tb2.e buContext = iVar.S0();
                g gVar = new g(x0Var, ou1Var, danmaku, iVar);
                h hVar2 = new h(iVar);
                kotlin.jvm.internal.o.g(buContext, "buContext");
                f118019e.getLocationInWindow(new int[2]);
                int i16 = (int) (r0[0] + f16);
                int i17 = (int) (r0[1] + f17);
                yj2.r0 r0Var = new yj2.r0(ou1Var, hVar2, buContext, context);
                yj2.t0 t0Var = new yj2.t0(gVar);
                if (i16 <= 0 || i17 <= 0) {
                    return;
                }
                o55.r rVar = yj2.u0.f437372a;
                if (rVar != null) {
                    rVar.a();
                }
                o55.r rVar2 = new o55.r(f118019e.getContext());
                rVar2.C = true;
                rVar2.U = true;
                rVar2.L = t0Var;
                rVar2.X = yj2.s0.f437362a;
                yj2.u0.f437372a = rVar2;
                rVar2.f316750x = r0Var;
                rVar2.f316735f = f118019e;
                if (!(f118019e instanceof TextView) && (i16 == 0 || i17 == 0)) {
                    rVar2.l();
                }
                rVar2.f316752z.clear();
                rVar2.f316752z.h(1, context.getResources().getString(R.string.f47587dy4), R.raw.icons_filled_report_problem, -1);
                if (i16 == 0 && i17 == 0) {
                    rVar2.m();
                } else {
                    rVar2.n(i16, i17);
                }
            }
        }
    }

    @Override // to.o
    public void b(boolean z16) {
    }

    @Override // to.o
    public void c(List list) {
    }
}
