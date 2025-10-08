package s62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f352225d;

    /* renamed from: e */
    public Object f352226e;

    /* renamed from: f */
    public int f352227f;

    /* renamed from: g */
    public final /* synthetic */ j82.a f352228g;

    /* renamed from: h */
    public final /* synthetic */ y f352229h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(j82.a aVar, y yVar, Continuation continuation) {
        super(2, continuation);
        this.f352228g = aVar;
        this.f352229h = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f352228g, this.f352229h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02f0  */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, java.lang.Object[], rw.x] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r3v12, types: [wq4.kw1] */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.tencent.mm.protobuf.e] */
    /* JADX WARN: Type inference failed for: r3v15 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.s.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
