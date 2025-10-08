package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class tb extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f431781d;

    /* renamed from: e */
    public int f431782e;

    /* renamed from: f */
    public /* synthetic */ Object f431783f;

    /* renamed from: g */
    public final /* synthetic */ ub f431784g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(ub ubVar, Continuation continuation) {
        super(2, continuation);
        this.f431784g = ubVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        tb tbVar = new tb(this.f431784g, continuation);
        tbVar.f431783f = obj;
        return tbVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((tb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:155:0x01cf, B:147:0x0187], limit reached: 88 */
    /* JADX WARN: Path cross not found for [B:162:0x0203, B:145:0x0180], limit reached: 88 */
    /* JADX WARN: Path cross not found for [B:164:0x020f, B:179:0x0293], limit reached: 88 */
    /* JADX WARN: Path cross not found for [B:180:0x0294, B:143:0x0178], limit reached: 88 */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0297 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x0295 -> B:183:0x0298). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.tb.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
