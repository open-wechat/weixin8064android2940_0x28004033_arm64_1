package lz0;

import bv4.n0;
import com.tencent.mm.app.f7;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vr.v1;
import wq4.z;

/* loaded from: classes4.dex */
public class o implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f301452a;

    public o(p pVar, e65.b bVar) {
        this.f301452a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.PaylistAAInteractor", "on urgeAAPay finish, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        e65.b bVar = this.f301452a;
        if (i16 == 0 && fVar.f66521b == 0) {
            z zVar = (z) fVar.f66523d;
            m2.j("MicroMsg.PaylistAAInteractor", "on urgeAAPay finish, retcode: %s, retmsg: %s", Integer.valueOf(zVar.f415667d), zVar.f415668e);
            int i17 = zVar.f415667d;
            if (i17 == 0) {
                m2.j("MicroMsg.PaylistAAInteractor", "on urgeAAPay success", null);
                ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).Ca();
                bVar.c(Boolean.TRUE);
                g0.INSTANCE.idkeyStat(407L, 24L, 1L, false);
            } else {
                if (i17 <= 0 || x8.K0(zVar.f415668e)) {
                    bVar.a(Boolean.FALSE);
                } else {
                    bVar.a(zVar.f415668e);
                }
                g0.INSTANCE.idkeyStat(407L, 26L, 1L, false);
            }
        } else {
            bVar.a(Boolean.FALSE);
            g0.INSTANCE.idkeyStat(407L, 25L, 1L, false);
        }
        return null;
    }
}
