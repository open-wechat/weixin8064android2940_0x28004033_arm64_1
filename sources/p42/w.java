package p42;

import android.content.Context;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import wq4.pn;
import wq4.tl;
import wq4.vc5;
import wq4.zc5;

/* loaded from: classes9.dex */
public final class w extends e0 {

    /* renamed from: f */
    public final /* synthetic */ RenderView f324359f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(RenderView renderView, Context context) {
        super(renderView, context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f324359f = renderView;
    }

    public int h(f0 renderContext, o0 split) {
        float f16;
        pn pnVar;
        tl tlVar;
        kotlin.jvm.internal.o.g(renderContext, "renderContext");
        kotlin.jvm.internal.o.g(split, "split");
        setSplit(split);
        v vVar = (v) ph5.n0.X(split.f324321b);
        float fJ = 0.0f;
        if (vVar != null) {
            t tVar = renderContext.f324252a;
            zc5 zc5VarA = a(tVar);
            if (zc5VarA != null) {
                int iIntValue = ((Number) d(((Number) s.f324339a.n(zc5VarA, tVar).f319907d).intValue()).f319907d).intValue();
                if (iIntValue == -2) {
                    iIntValue = this.f324359f.f100077e;
                }
                f16 = (iIntValue / 2) + 0.0f;
            } else {
                f16 = 0.0f;
            }
            s sVar = s.f324339a;
            zc5 zc5Var = vVar.f324349a;
            kotlin.jvm.internal.o.f(getContext(), "getContext(...)");
            float width = f16 + s.d(sVar, zc5Var, r3, tVar, 0.0f, 4, null).getWidth();
            kotlin.jvm.internal.o.f(getContext(), "getContext(...)");
            vc5 vc5Var = vVar.f324349a.f415927f;
            fJ = width + (sVar.j(r1, (vc5Var == null || (pnVar = vc5Var.f412408e) == null || (tlVar = pnVar.f407520g) == null) ? 0 : tlVar.f410833d, 0.0f) * 2);
        }
        return (int) fJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:225:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x02ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(p42.f0 r21, p42.o0 r22) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.w.i(p42.f0, p42.o0):void");
    }
}
