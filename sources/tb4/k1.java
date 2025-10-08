package tb4;

import android.content.res.AssetManager;
import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;
import com.tencent.mm.xeffect.effect.EffectManager;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public final class k1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ n1 f363166d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(n1 n1Var) {
        super(2);
        this.f363166d = n1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ra5.y yVarH;
        ((Number) obj).intValue();
        jb4.e item = (jb4.e) obj2;
        kotlin.jvm.internal.o.g(item, "item");
        boolean z16 = item instanceof jb4.d;
        n1 n1Var = this.f363166d;
        if (z16) {
            EffectManager effectManager = kb4.g.f288277f;
            if (effectManager != null) {
                ra5.k kVar = ra5.k.PAGGlobalAnimateEffect;
                AssetManager assets = n1Var.f363216d.getContext().getAssets();
                kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                yVarH = effectManager.h(kVar, assets, ((jb4.d) item).f279047b.f279038a);
            } else {
                yVarH = null;
            }
            EffectManager effectManager2 = kb4.g.f288277f;
            if (effectManager2 != null) {
                effectManager2.c(yVarH);
            }
            k0 k0Var = n1Var.f363219g;
            k0Var.A();
            VideoCompositionPlayView videoCompositionPlayView = k0Var.f363152m;
            kotlin.jvm.internal.o.d(videoCompositionPlayView);
            long position = videoCompositionPlayView.getPosition();
            long j16 = 0;
            long jH = position + j16;
            com.tencent.mm.plugin.vlog.model.u0 u0Var = n1Var.f363218f;
            if (jH > u0Var.f165671t.h()) {
                jH = u0Var.f165671t.h();
                position = Math.max(jH - j16, 0L);
            }
            long j17 = position;
            long j18 = jH;
            if (yVarH != null) {
                yVarH.b(j17, j18);
            }
            jb4.b bVar = new jb4.b(((jb4.d) item).f279047b, yVarH, j17, j18, 0, 16, null);
            StringBuilder sb6 = new StringBuilder("add magic: ");
            sb6.append(yVarH);
            sb6.append(", ");
            sb6.append(yVarH != null ? Long.valueOf(yVarH.f343884a) : null);
            sb6.append(", ");
            sb6.append(j17);
            sb6.append(", ");
            sb6.append(j18);
            sb6.append(", 0");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiEditMagicPlugin", sb6.toString(), null);
            jb4.c cVar = n1Var.f363227r;
            cVar.getClass();
            LinkedList linkedList = cVar.f279045a;
            linkedList.add(0, bVar);
            bVar.f279044f = linkedList.size();
            n1Var.f363225p.v(cVar.a());
            n1.a(n1Var, bVar);
            n1Var.f363221i.setShow(false);
        } else if (item instanceof jb4.b) {
            n1.a(n1Var, (jb4.b) item);
            n1Var.f363221i.setShow(false);
        }
        return oh5.f0.f319900a;
    }
}
