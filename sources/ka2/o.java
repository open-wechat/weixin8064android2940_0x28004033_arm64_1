package ka2;

import android.content.res.Resources;
import java.util.HashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f287966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f287967e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f287968f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ HashMap f287969g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(m82.h hVar, Continuation continuation, c0 c0Var, w wVar, HashMap map) {
        super(2, continuation);
        this.f287966d = hVar;
        this.f287967e = c0Var;
        this.f287968f = wVar;
        this.f287969g = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f287966d, continuation, this.f287967e, this.f287968f, this.f287969g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        o oVar = (o) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        oVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ka2.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
