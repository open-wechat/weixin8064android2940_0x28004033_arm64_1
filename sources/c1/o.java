package c1;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import o2.z;
import oh5.f0;

/* loaded from: classes12.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f18998d;

    /* renamed from: e */
    public Object f18999e;

    /* renamed from: f */
    public int f19000f;

    /* renamed from: g */
    public /* synthetic */ Object f19001g;

    /* renamed from: h */
    public final /* synthetic */ r f19002h;

    /* renamed from: i */
    public final /* synthetic */ z f19003i;

    /* renamed from: m */
    public final /* synthetic */ z1.g f19004m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, z zVar, z1.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f19002h = rVar;
        this.f19003i = zVar;
        this.f19004m = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f19002h, this.f19003i, this.f19004m, continuation);
        oVar.f19001g = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00d7 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #2 {all -> 0x0036, blocks: (B:99:0x0031, B:136:0x00d3, B:138:0x00d7), top: B:170:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x011c  */
    /* JADX WARN: Type inference failed for: r4v2, types: [oh5.l] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, oh5.l] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, oh5.l] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
