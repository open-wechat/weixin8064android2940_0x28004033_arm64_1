package y62;

import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class nc implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tc f431329d;

    public nc(tc tcVar) {
        this.f431329d = tcVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        zd2.u1 u1Var = (zd2.u1) obj;
        tc tcVar = this.f431329d;
        boolean zI3 = tcVar.I3();
        String str = "observeDanmakuSpeedChange landscape:" + zI3 + ", liveStart:" + ((zd2.v0) tcVar.business(zd2.v0.class)).W4() + ", speed:" + u1Var + '!';
        String str2 = tcVar.f431785m;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        if (zI3) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "update danmaku speed " + u1Var, null);
            zd2.q1 q1VarE3 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
            if (q1VarE3 != null) {
                tc.Q3(tcVar, q1VarE3, false, 2, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
