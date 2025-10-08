package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f431516d;

    /* renamed from: e */
    public Object f431517e;

    /* renamed from: f */
    public int f431518f;

    /* renamed from: g */
    public final /* synthetic */ r5 f431519g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(r5 r5Var, Continuation continuation) {
        super(2, continuation);
        this.f431519g = r5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q5(this.f431519g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x009b, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r1.f431597m, "[play-start] event:" + r4, null);
        r11.f431516d = r4;
        r11.f431517e = r5;
        r11.f431518f = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00b8, code lost:
    
        if (r5.S(r4, r11) != r0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00ba, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00bb, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Path cross not found for [B:96:0x00df, B:95:0x00dd], limit reached: 62 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:90:0x00bb -> B:91:0x00bc). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.q5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
