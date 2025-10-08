package ls0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299520d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f299521e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f299521e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d4(this.f299521e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0212  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 539
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.d4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
