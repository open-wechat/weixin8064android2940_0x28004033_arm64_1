package fl3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerImageLoaderDemoUI;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerImageLoaderDemoUI f231413d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(RepairerImageLoaderDemoUI repairerImageLoaderDemoUI, Continuation continuation) {
        super(2, continuation);
        this.f231413d = repairerImageLoaderDemoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l2(this.f231413d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        l2 l2Var = (l2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zA = com.tencent.mm.contact.d.f61766g.a();
        zu4.d dVar = zu4.e.f447591a;
        lt4.i iVarD = dVar.g().d(zA ? gl.b2.R1.l(ph5.b0.c("0")) : gl.b2.I1.t("'%@%'"));
        lt4.a aVar2 = gl.b2.I1;
        lt4.i iVarB = iVarD.b(aVar2.j("weixin"));
        lt4.d0 d0VarG = gl.b2.G1.g(ph5.b0.c(aVar2));
        RepairerImageLoaderDemoUI repairerImageLoaderDemoUI = this.f231413d;
        String tag = repairerImageLoaderDemoUI.e;
        kotlin.jvm.internal.o.g(tag, "tag");
        d0VarG.f300464c = tag;
        d0VarG.f300465d = iVarB;
        d0VarG.f300467f = dVar.h();
        lt4.g0 g0VarA = d0VarG.a();
        xu4.a0 a0Var = rg0.j1.u().f345459f;
        if (!a0Var.z()) {
            a0Var = null;
        }
        List listL = g0VarA.l(a0Var);
        String str = (String) ph5.n0.Y(listL, new Random().nextInt(((ArrayList) listL).size()));
        if (str != null) {
            rt.b0 b0Var = (rt.b0) bv4.n0.c(rt.b0.class);
            hl.y1 y1Var = (hl.y1) ((oh5.n) repairerImageLoaderDemoUI.f).getValue();
            if (y1Var.f263064e == null) {
                y1Var.f263064e = (ImageView) y1Var.f263060a.findViewById(R.id.a9x);
            }
            ImageView imageView = y1Var.f263064e;
            kotlin.jvm.internal.o.f(imageView, "getAvatarContentIv(...)");
            ((wf1.p) b0Var).da(imageView, str);
        }
        return oh5.f0.f319900a;
    }
}
