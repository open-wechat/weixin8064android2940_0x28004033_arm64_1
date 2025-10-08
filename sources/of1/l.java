package of1;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f319281d;

    /* renamed from: e */
    public Object f319282e;

    /* renamed from: f */
    public Object f319283f;

    /* renamed from: g */
    public Object f319284g;

    /* renamed from: h */
    public boolean f319285h;

    /* renamed from: i */
    public int f319286i;

    /* renamed from: m */
    public final /* synthetic */ o f319287m;

    /* renamed from: n */
    public final /* synthetic */ Continuation f319288n;

    /* renamed from: o */
    public final /* synthetic */ boolean f319289o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar, Continuation continuation, boolean z16, Continuation continuation2) {
        super(2, continuation2);
        this.f319287m = oVar;
        this.f319288n = continuation;
        this.f319289o = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f319287m, this.f319288n, this.f319289o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x006c -> B:39:0x0075). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: of1.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
