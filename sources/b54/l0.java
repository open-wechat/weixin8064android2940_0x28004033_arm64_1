package b54;

import wk5.n0;

/* loaded from: classes9.dex */
public final class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f12707a = new l0();

    public final b64.f a(String str) {
        b64.r rVarDa;
        if ((str == null || n0.K(str)) || (rVarDa = ((x) bv4.n0.c(x.class)).da(str)) == null) {
            return null;
        }
        e64.b0 b0VarY0 = rVarDa.y0();
        if (b0VarY0 == null) {
            b0VarY0 = new e64.b0();
        }
        b64.f fVar = new b64.f();
        fVar.field_UserName = str;
        fVar.field_StatusID = rVarDa.field_textStatusId;
        e54.x.f218689d.l(fVar, b0VarY0);
        if (ja0.i0.x(fVar, false, 1, null).f219265f == null || ja0.i0.x(fVar, false, 1, null).f219265f.isEmpty()) {
            return null;
        }
        return fVar;
    }
}
