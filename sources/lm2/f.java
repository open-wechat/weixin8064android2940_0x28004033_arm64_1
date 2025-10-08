package lm2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public abstract class f {

    /* renamed from: a */
    public final HashMap f298761a = new HashMap();

    public final void a(m stage) {
        o.g(stage, "stage");
        m2.j("Finder.PipelineCore", "[start] taskId:" + stage.f298765d, null);
        synchronized (this.f298761a) {
            if (this.f298761a.containsKey(stage.f298765d)) {
                m2.j("Finder.PipelineCore", "[start] task in pipeline return, taskId:" + stage.f298765d, null);
                return;
            }
            km2.c cVar = (km2.c) this;
            c cVar2 = (c) ((LinkedHashMap) cVar.f291482d).get(Integer.valueOf(stage.a()));
            if (cVar2 == null) {
                cVar2 = cVar.f291481c;
            }
            this.f298761a.put(stage.f298765d, stage);
            km2.d dVar = cVar.f291483e;
            if (dVar != null) {
                dVar.b(stage.f298765d, stage);
            }
            m2.j("Finder.PipelineCore", "[start] exec taskId:" + stage.f298765d, null);
            cVar2.a(new e(this, stage));
        }
    }
}
