package x73;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f421270d;

    /* renamed from: e, reason: collision with root package name */
    public int f421271e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f421272f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f421273g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f421273g = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j jVar = new j(this.f421273g, continuation);
        jVar.f421272f = obj;
        return jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:0|2|(1:(1:(1:(3:7|44|45)(2:8|9))(14:10|47|11|12|49|25|29|(1:31)|32|(1:34)|35|(1:37)(1:38)|39|(4:41|(1:43)|44|45)(14:46|21|22|(1:24)|49|25|29|(0)|32|(0)|35|(0)(0)|39|(0)(0))))(1:15))(2:16|(1:18)(1:19))|20|21|22|(0)|49|25|29|(0)|32|(0)|35|(0)(0)|39|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007d -> B:49:0x0080). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x73.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
