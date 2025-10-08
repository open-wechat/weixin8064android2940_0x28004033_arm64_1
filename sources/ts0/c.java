package ts0;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import gl.ab;
import ht4.i0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab f366762d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ab abVar, Continuation continuation) {
        super(2, continuation);
        this.f366762d = abVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f366762d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i0 i0VarA = d.f366763a.a();
        ab abVar = this.f366762d;
        lt4.i0 i0Var = ab.f248292y;
        m2.j("MicroMsg.TemplateBackgroundVideoInfoStorageManager", "insertVideoInfo result >> workTagId: " + this.f366762d.field_work_id + ", result: " + new it4.c(abVar, true, null, null, "MicroMsg.SDK.BaseTemplateBackgroundVideoInfo").a(i0VarA), null);
        return f0.f319900a;
    }
}
