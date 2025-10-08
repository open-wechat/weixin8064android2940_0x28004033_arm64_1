package of5;

import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes14.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f319394d;

    /* renamed from: e, reason: collision with root package name */
    public Object f319395e;

    /* renamed from: f, reason: collision with root package name */
    public int f319396f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f319397g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f319398h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Map f319399i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, Map map, Continuation continuation) {
        super(2, continuation);
        this.f319398h = str;
        this.f319399i = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        n nVar = new n(this.f319398h, this.f319399i, continuation);
        nVar.f319397g = obj;
        return nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: of5.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
