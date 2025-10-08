package g02;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f234672d;

    /* renamed from: e */
    public Object f234673e;

    /* renamed from: f */
    public Object f234674f;

    /* renamed from: g */
    public int f234675g;

    /* renamed from: h */
    public final /* synthetic */ y f234676h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar, Continuation continuation) {
        super(2, continuation);
        this.f234676h = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f234676h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:123:0x02b9, B:99:0x0182], limit reached: 64 */
    /* JADX WARN: Path cross not found for [B:99:0x0182, B:123:0x02b9], limit reached: 64 */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0182  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0177 -> B:97:0x017a). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g02.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
