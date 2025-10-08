package xh3;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.h0;
import rd5.t0;

/* loaded from: classes13.dex */
public final class t implements pj0.p {
    @Override // pj0.p
    public void a(pj0.d dVar, pj0.u status) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        q task = (q) dVar;
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(status, "status");
        m2.j("MicroMsg.mix_background.VideoMixHandler", "loader finish! taskId:" + task.f423891f.field_taskId + ", status " + status, null);
        v.f423898b = false;
        di5.a aVar = v.f423902f;
        if (aVar != null) {
            aVar.invoke();
        }
        v.f423902f = null;
        int iOrdinal = status.ordinal();
        if (iOrdinal == 2) {
            v vVar = v.f423897a;
            g gVar = task.f423891f;
            int i16 = gVar.field_fromScene;
            String field_taskId = gVar.field_taskId;
            kotlin.jvm.internal.o.f(field_taskId, "field_taskId");
            v.a(vVar, i16, field_taskId, true, task.f423892g);
            vVar.b();
            return;
        }
        if (iOrdinal == 3) {
            v vVar2 = v.f423897a;
            g gVar2 = task.f423891f;
            int i17 = gVar2.field_fromScene;
            String field_taskId2 = gVar2.field_taskId;
            kotlin.jvm.internal.o.f(field_taskId2, "field_taskId");
            v.a(vVar2, i17, field_taskId2, false, task.f423892g);
            vVar2.b();
            return;
        }
        if (iOrdinal != 4) {
            return;
        }
        e eVar = e.f423829a;
        g gVar3 = task.f423891f;
        int i18 = gVar3.field_fromScene;
        String field_taskId3 = gVar3.field_taskId;
        kotlin.jvm.internal.o.f(field_taskId3, "field_taskId");
        m2.j("MicroMsg.mix_background.BgMixManager", "notifyWait, taskId:".concat(field_taskId3), null);
        ((t0) t0.f344539d).h(new d(i18, field_taskId3), "BgMixManager_notifyWait");
        h0 h0Var = new h0();
        String field_taskId4 = task.f423891f.field_taskId;
        kotlin.jvm.internal.o.f(field_taskId4, "field_taskId");
        r rVar = new r(field_taskId4, task.f423892g);
        h0Var.f292782d = rVar;
        v.f423900d.add(rVar);
        ah0.v.T(30000L, new s(h0Var));
    }
}
