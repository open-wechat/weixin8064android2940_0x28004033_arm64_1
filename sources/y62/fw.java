package y62;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430680d;

    /* renamed from: e, reason: collision with root package name */
    public Object f430681e;

    /* renamed from: f, reason: collision with root package name */
    public int f430682f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f430683g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f430684h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ rw f430685i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw(List list, rw rwVar, Continuation continuation) {
        super(2, continuation);
        this.f430684h = list;
        this.f430685i = rwVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        fw fwVar = new fw(this.f430684h, this.f430685i, continuation);
        fwVar.f430683g = obj;
        return fwVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0094 -> B:24:0x009b). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.fw.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
