package s62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f352237d;

    /* renamed from: e */
    public Object f352238e;

    /* renamed from: f */
    public int f352239f;

    /* renamed from: g */
    public final /* synthetic */ j82.g f352240g;

    /* renamed from: h */
    public final /* synthetic */ y f352241h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(j82.g gVar, y yVar, Continuation continuation) {
        super(2, continuation);
        this.f352240g = gVar;
        this.f352241h = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f352240g, this.f352241h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x022e  */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.tencent.mm.protobuf.e] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v18 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
