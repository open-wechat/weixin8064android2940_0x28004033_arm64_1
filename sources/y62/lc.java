package y62;

import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class lc implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tc f431178d;

    public lc(tc tcVar) {
        this.f431178d = tcVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        zd2.t1 range = (zd2.t1) obj;
        tc tcVar = this.f431178d;
        boolean zI3 = tcVar.I3();
        boolean zW4 = ((zd2.v0) tcVar.business(zd2.v0.class)).W4();
        String str = tcVar.f431785m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "observeDanmakuRangeChange landsscape:" + zI3 + ", liveStart:" + zW4 + ", range:" + range + '!', null);
        if (zI3 && zW4) {
            zd2.q1 q1VarE3 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
            if (range == (q1VarE3 != null ? q1VarE3.f444010c.f444047a : null)) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "updateCommentConfig but newRange:" + range + " same with old value", null);
            } else {
                zd2.q1 q1VarE32 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
                if (q1VarE32 != null) {
                    kotlin.jvm.internal.o.g(range, "range");
                    com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveDanmakuSlice", "saveDanmakuDisplayRange range:" + range, null);
                    int iOrdinal = range.ordinal();
                    if (iOrdinal == 1) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_RANGE_INT_SYNC, 1);
                    } else if (iOrdinal != 2) {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_RANGE_INT_SYNC, 0);
                    } else {
                        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_DANMAKU_COMMENT_RANGE_INT_SYNC, 2);
                    }
                    zd2.r1 r1Var = q1VarE32.f444010c;
                    r1Var.getClass();
                    r1Var.f444047a = range;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "update danmaku range baseConfig:" + ((zd2.b2) tcVar.business(zd2.b2.class)).E3(), null);
                zd2.q1 q1VarE33 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
                if (q1VarE33 != null) {
                    tc.Q3(tcVar, q1VarE33, false, 2, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
