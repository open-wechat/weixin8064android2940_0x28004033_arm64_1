package lm2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;
import pj0.u;

/* loaded from: classes2.dex */
public final class e extends pj0.d {

    /* renamed from: f */
    public final g f298759f;

    /* renamed from: g */
    public final /* synthetic */ f f298760g;

    public e(f fVar, g stage) {
        o.g(stage, "stage");
        this.f298760g = fVar;
        this.f298759f = stage;
    }

    @Override // pj0.d
    public void a() {
        g gVar = this.f298759f;
        if (gVar instanceof m) {
            g to5 = ((m) gVar).c();
            g from = this.f298759f;
            m2.j("Finder.PipelineCore", "[dealNextStage] taskId:" + this.f298759f.b(), null);
            if (to5 instanceof m) {
                g gVar2 = this.f298759f;
                m mVar = gVar2 instanceof m ? (m) gVar2 : null;
                if (mVar != null) {
                    mVar.e(to5);
                }
            } else if (to5 instanceof l) {
                g gVar3 = this.f298759f;
                m mVar2 = gVar3 instanceof m ? (m) gVar3 : null;
                if (mVar2 != null) {
                    mVar2.e(to5);
                }
            } else if (to5 instanceof d) {
                g gVar4 = this.f298759f;
                m mVar3 = gVar4 instanceof m ? (m) gVar4 : null;
                if (mVar3 != null) {
                    mVar3.d(to5);
                }
            } else if (to5 instanceof n) {
                g gVar5 = this.f298759f;
                m mVar4 = gVar5 instanceof m ? (m) gVar5 : null;
                if (mVar4 != null) {
                    mVar4.f(to5);
                }
            }
            f fVar = this.f298760g;
            synchronized (fVar.f298761a) {
                fVar.f298761a.put(this.f298759f.b(), to5);
                m2.j("Finder.PipelineCore", "[dealNextStage] add next stage, taskId:" + this.f298759f.b(), null);
            }
            f fVar2 = this.f298760g;
            String taskId = this.f298759f.b();
            fVar2.getClass();
            o.g(taskId, "taskId");
            o.g(from, "from");
            o.g(to5, "to");
            km2.d dVar = ((km2.c) this.f298760g).f291483e;
            if (dVar != null) {
                dVar.a(this.f298759f.b(), from, to5);
            }
            km2.c cVar = (km2.c) this.f298760g;
            cVar.getClass();
            c cVar2 = (c) ((LinkedHashMap) cVar.f291482d).get(Integer.valueOf(to5.a()));
            if (cVar2 == null) {
                cVar2 = cVar.f291481c;
            }
            cVar2.a(new e(this.f298760g, to5));
        } else if (gVar instanceof a) {
            ((a) gVar).c();
            m2.j("Finder.PipelineCore", "[call] taskId:" + ((a) this.f298759f).f298755d, null);
            f fVar3 = this.f298760g;
            synchronized (fVar3.f298761a) {
                fVar3.f298761a.remove(this.f298759f.b());
                m2.j("Finder.PipelineCore", "[call] remove taskId:" + ((a) this.f298759f).f298755d, null);
            }
            km2.d dVar2 = ((km2.c) this.f298760g).f291483e;
            if (dVar2 != null) {
                dVar2.c(this.f298759f.b(), this.f298759f);
            }
            f fVar4 = this.f298760g;
            g finalStage = this.f298759f;
            String taskId2 = ((a) finalStage).f298755d;
            km2.c cVar3 = (km2.c) fVar4;
            cVar3.getClass();
            o.g(taskId2, "taskId");
            o.g(finalStage, "finalStage");
            cVar3.b(finalStage);
        }
        b(u.f327774f);
    }

    @Override // pj0.d
    public String d() {
        StringBuilder sb6 = new StringBuilder();
        g gVar = this.f298759f;
        sb6.append(gVar.getClass().getSimpleName());
        sb6.append('_');
        sb6.append(gVar.b());
        return sb6.toString();
    }
}
