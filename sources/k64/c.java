package k64;

import com.tencent.mm.plugin.appbrand.service.n4;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.k;
import oh5.f0;
import vh5.l;

/* loaded from: classes3.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f286615d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f286616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f286617f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f286618g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n4 f286619h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, String str, n4 n4Var, Continuation continuation) {
        super(2, continuation);
        this.f286617f = dVar;
        this.f286618g = str;
        this.f286619h = n4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f286617f, this.f286618g, this.f286619h, continuation);
        cVar.f286616e = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((k) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e7 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k64.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
