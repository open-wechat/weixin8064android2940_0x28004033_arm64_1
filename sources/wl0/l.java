package wl0;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class l extends vh5.l implements di5.l {

    /* renamed from: d */
    public long f393358d;

    /* renamed from: e */
    public int f393359e;

    /* renamed from: f */
    public final /* synthetic */ t f393360f;

    /* renamed from: g */
    public final /* synthetic */ Boolean f393361g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t tVar, Boolean bool, Continuation continuation) {
        super(1, continuation);
        this.f393360f = tVar;
        this.f393361g = bool;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new l(this.f393360f, this.f393361g, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((l) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00f2 A[LOOP:0: B:105:0x00f0->B:106:0x00f2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0082  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wl0.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
