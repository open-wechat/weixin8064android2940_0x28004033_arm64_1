package so0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.m;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.p;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f implements m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f357661a;

    public f(i iVar) {
        this.f357661a = iVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.m
    public void a(float f16, float f17, q composingPanel) {
        o.g(composingPanel, "composingPanel");
        p f65123e = composingPanel.getF65123e();
        p pVar = p.f65165i;
        i iVar = this.f357661a;
        if (f65123e == pVar) {
            float f18 = iVar.f357664a * f17;
            di5.p pVar2 = iVar.f357665b;
            if (pVar2 != null) {
                pVar2.invoke(Float.valueOf(f18), Float.valueOf(f17));
                return;
            }
            return;
        }
        if (composingPanel.getF65123e() == p.f65163g) {
            float f19 = iVar.f357664a * f17;
            di5.p pVar3 = iVar.f357665b;
            if (pVar3 != null) {
                pVar3.invoke(Float.valueOf(f19), Float.valueOf(f17));
            }
        }
    }
}
