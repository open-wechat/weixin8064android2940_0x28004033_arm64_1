package mc4;

import android.graphics.Rect;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.model.x;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import com.tencent.mm.xeffect.effect.EffectManager;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import um0.q;
import um0.r;
import wq4.c40;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: a */
    public final VideoCompositionPlayView f303871a;

    /* renamed from: b */
    public final gk3.c f303872b;

    /* renamed from: c */
    public final EffectManager f303873c;

    /* renamed from: d */
    public final h1 f303874d;

    public h(c40 compositionInfo, VideoCompositionPlayView playView) {
        o.g(compositionInfo, "compositionInfo");
        o.g(playView, "playView");
        this.f303871a = playView;
        gk3.c cVarE = x.e(compositionInfo);
        this.f303872b = cVarE;
        EffectManager effectManager = new EffectManager();
        this.f303873c = effectManager;
        ((gk3.f) cVarE).e();
        h1 h1VarD = x.d(compositionInfo, effectManager);
        this.f303874d = h1VarD;
        h1VarD.p(cVarE);
        h1VarD.t(new Rect());
    }

    public final void a() {
        q qVarA;
        h1 h1Var = this.f303874d;
        Iterator it = h1Var.f165526c.iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            if (i1Var.f165546b == 2 && (qVarA = r.f374280a.a(i1Var.f165545a)) != null) {
                h1Var.b(qVarA.f374277b, qVarA.f374278c, qVarA.f374279d);
            }
        }
    }
}
