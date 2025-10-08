package j14;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import i14.n;
import rg0.j1;

/* loaded from: classes10.dex */
public class i implements ld5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h65.b f276071a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f276072b;

    public i(j jVar, h65.b bVar) {
        this.f276072b = jVar;
        this.f276071a = bVar;
    }

    @Override // ld5.b
    public void a(ld5.e eVar) {
        ld5.c cVar = (ld5.c) eVar;
        m2.j("MicroMsg.SoterPrepareAskFunc", "SoterPrepareAskFunc onResult errCode: %d, errMsg: %s", Integer.valueOf(cVar.f237616a), cVar.f237617b);
        boolean zA = cVar.a();
        j jVar = this.f276072b;
        if (zA) {
            jVar.f276073a.c(this.f276071a.a(1));
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_IS_LAST_UPLOAD_ASK_SUCCESS_BOOLEAN_SYNC;
            Boolean bool = Boolean.FALSE;
            if (!((Boolean) r2VarD.m(y2Var, bool)).booleanValue()) {
                g0.INSTANCE.y(1104, 29);
            }
            r2 r2VarD2 = j1.u().d();
            y2 y2Var2 = y2.USERINFO_IS_LAST_GEN_ASK_SUCCESS_BOOLEAN_SYNC;
            if (!((Boolean) r2VarD2.m(y2Var2, bool)).booleanValue()) {
                g0.INSTANCE.y(1104, 30);
            }
            r2 r2VarD3 = j1.u().d();
            Boolean bool2 = Boolean.TRUE;
            r2VarD3.x(y2Var2, bool2);
            j1.u().d().x(y2Var, bool2);
        } else {
            if (cVar.f237616a == 1003) {
                jVar.getClass();
                j1.u().d().x(y2.USERINFO_IS_LAST_UPLOAD_ASK_SUCCESS_BOOLEAN_SYNC, Boolean.FALSE);
            }
            if (cVar.f237616a == 4) {
                jVar.getClass();
                j1.u().d().x(y2.USERINFO_IS_LAST_GEN_ASK_SUCCESS_BOOLEAN_SYNC, Boolean.FALSE);
            }
            n.c(1, cVar.f237616a, 1L);
            jVar.f276073a.a(h65.j.c(Integer.valueOf(cVar.f237616a), cVar.f237617b));
        }
        if (dd5.a.g() == 1) {
            n.c(1, -2, 1L);
        } else {
            n.c(1, -3, 1L);
        }
    }
}
