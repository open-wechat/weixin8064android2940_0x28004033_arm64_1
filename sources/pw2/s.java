package pw2;

import org.json.JSONException;

/* loaded from: classes9.dex */
public final class s extends q0 {

    /* renamed from: b, reason: collision with root package name */
    public c f331338b;

    /* renamed from: c, reason: collision with root package name */
    public d f331339c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(p0 delegate) {
        super(delegate);
        kotlin.jvm.internal.o.g(delegate, "delegate");
    }

    public static final void a(s sVar, iw2.i iVar, long j16, int i16) throws JSONException {
        sVar.getClass();
        String str = j16 == 72 ? "2" : null;
        boolean zD0 = iVar.D0();
        com.tencent.mm.game.report.d dVar = com.tencent.mm.game.report.e.f64196a;
        p0 p0Var = sVar.f331330a;
        if (zD0) {
            int iV = ((j) p0Var).v();
            String field_sessionId = iVar.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
            dVar.e(i16 + 1, j16, iV, field_sessionId, 0L, "", 0L, "", iVar.y0(), nw2.a.f314870a, str);
            return;
        }
        hw2.m mVarGa = ((hw2.x) ((dw2.y) bv4.n0.c(dw2.y.class))).ga(iVar.field_selfUserName);
        if (mVarGa != null) {
            int iV2 = ((j) p0Var).v();
            String field_sessionId2 = iVar.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId2, "field_sessionId");
            long j17 = mVarGa.field_accountType;
            String field_selfUserName = iVar.field_selfUserName;
            kotlin.jvm.internal.o.f(field_selfUserName, "field_selfUserName");
            hw2.m mVar = iVar.F;
            kotlin.jvm.internal.o.d(mVar);
            long j18 = mVar.field_accountType;
            String field_talker = iVar.field_talker;
            kotlin.jvm.internal.o.f(field_talker, "field_talker");
            dVar.e(i16 + 1, j16, iV2, field_sessionId2, j17, field_selfUserName, j18, field_talker, iVar.y0(), nw2.a.f314870a, str);
        }
    }
}
