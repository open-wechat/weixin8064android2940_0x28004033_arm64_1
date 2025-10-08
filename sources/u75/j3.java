package u75;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f371018d;

    /* renamed from: e, reason: collision with root package name */
    public int f371019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c4 f371020f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f371021g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(c4 c4Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f371020f = c4Var;
        this.f371021g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j3(this.f371020f, this.f371021g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:19:0x0056, B:36:0x0093], limit reached: 54 */
    /* JADX WARN: Path cross not found for [B:36:0x0093, B:19:0x0056], limit reached: 54 */
    /* JADX WARN: Path cross not found for [B:43:0x009f, B:46:0x00ad], limit reached: 54 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002e -> B:14:0x0031). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.j3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
