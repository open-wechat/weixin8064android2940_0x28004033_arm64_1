package d80;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;

/* loaded from: classes4.dex */
public final class q2 extends com.tencent.mm.app.k2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p) {
            rg0.m.s();
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p && !rg0.m.s()) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_VIDEO_RECORD_CLEAN_BG_MIX_TASK_TIME_LONG;
            Object objM = r2VarD.m(y2Var, 0L);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Long");
            if (x8.H1(x8.r1((Long) objM)) > 86400) {
                rg0.j1.u().d().x(y2Var, Long.valueOf(x8.i1()));
                xh3.n nVar = xh3.n.f423880a;
                xh3.h hVar = xh3.n.f423881b;
                hVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.mix_background.VideoEditStorageUtil", "clean expired task, num:" + hVar.f423863d.delete(xh3.h.f423862f, "timeStamp< ?-expiredTime", new String[]{"" + System.currentTimeMillis()}), null);
            }
        }
    }
}
