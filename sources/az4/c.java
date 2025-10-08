package az4;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f10486d;

    /* renamed from: e, reason: collision with root package name */
    public int f10487e;

    /* renamed from: f, reason: collision with root package name */
    public int f10488f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f10489g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f10490h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f10491i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f10492m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ yo.c f10493n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, d dVar, String str2, yo.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f10490h = str;
        this.f10491i = dVar;
        this.f10492m = str2;
        this.f10493n = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f10490h, this.f10491i, this.f10492m, this.f10493n, continuation);
        cVar.f10489g = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01a6 -> B:54:0x01a9). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: az4.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
