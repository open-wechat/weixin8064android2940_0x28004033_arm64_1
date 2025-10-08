package v61;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f379292d;

    /* renamed from: e */
    public int f379293e;

    /* renamed from: f */
    public final /* synthetic */ a0 f379294f;

    /* renamed from: g */
    public final /* synthetic */ long f379295g;

    /* renamed from: h */
    public final /* synthetic */ int f379296h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f379294f = a0Var;
        this.f379295g = j16;
        this.f379296h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f379294f, this.f379295g, this.f379296h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x00cf -> B:65:0x002d). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v61.z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
