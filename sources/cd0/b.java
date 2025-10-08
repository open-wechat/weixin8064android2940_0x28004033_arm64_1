package cd0;

import di5.p;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes11.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public Object f22931d;

    /* renamed from: e */
    public Object f22932e;

    /* renamed from: f */
    public int f22933f;

    /* renamed from: g */
    public final /* synthetic */ Map f22934g;

    /* renamed from: h */
    public final /* synthetic */ c f22935h;

    /* renamed from: i */
    public final /* synthetic */ String f22936i;

    /* renamed from: m */
    public final /* synthetic */ String f22937m;

    /* renamed from: n */
    public final /* synthetic */ di5.l f22938n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Map map, c cVar, String str, String str2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f22934g = map;
        this.f22935h = cVar;
        this.f22936i = str;
        this.f22937m = str2;
        this.f22938n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f22934g, this.f22935h, this.f22936i, this.f22937m, this.f22938n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0161 A[RETURN] */
    /* JADX WARN: Type inference failed for: r6v0, types: [di5.l] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cd0.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
