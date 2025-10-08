package rc4;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import gl.p0;
import ht4.i0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f344349d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f344349d = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f344349d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d dVar = (d) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        dVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i0 i0VarA = e.f344350a.a();
        p0 p0Var = this.f344349d;
        lt4.i0 i0Var = p0.R;
        m2.j("MicroMsg\uff0cBackgroundVideoInfoStorageManager", "insertVideoInfo result >> workTagId: " + this.f344349d.field_work_id + ", result: " + new it4.c(p0Var, true, null, null, "MicroMsg.SDK.BaseBackgroundVideoInfo").a(i0VarA), null);
        return f0.f319900a;
    }
}
