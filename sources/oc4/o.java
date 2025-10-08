package oc4;

import com.tencent.mm.sdk.platformtools.m2;
import gl.p0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f317891d;

    /* renamed from: e */
    public final /* synthetic */ String f317892e;

    /* renamed from: f */
    public final /* synthetic */ x f317893f;

    /* renamed from: g */
    public final /* synthetic */ rr4.e f317894g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, x xVar, rr4.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f317892e = str;
        this.f317893f = xVar;
        this.f317894g = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f317892e, this.f317893f, this.f317894g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317891d;
        f0 f0Var = f0.f319900a;
        if (i16 != 0) {
            if (i16 == 1) {
                ResultKt.throwOnFailure(obj);
            }
            if (i16 == 2) {
                ResultKt.throwOnFailure(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        rc4.e eVar = rc4.e.f344350a;
        String str = this.f317892e;
        p0 p0VarD = eVar.d(str);
        rr4.e eVar2 = this.f317894g;
        x xVar = this.f317893f;
        if (p0VarD == null) {
            m2.e(xVar.f317919d, "getBackgroundVideoBasicInfo >> workTagId: " + str + ", is not find", null);
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            n nVar = new n(eVar2, null);
            this.f317891d = 2;
            return kotlinx.coroutines.l.g(f3Var, nVar, this) == aVar ? aVar : f0Var;
        }
        m2.j(xVar.f317919d, "getBackgroundVideoBasicInfo >> workTagId: " + str + ", is find", null);
        int i17 = p0VarD.field_work_type;
        String field_work_id = p0VarD.field_work_id;
        kotlin.jvm.internal.o.f(field_work_id, "field_work_id");
        long j16 = p0VarD.field_confirm_remux_time_stamp;
        String field_output_video_path = p0VarD.field_output_video_path;
        kotlin.jvm.internal.o.f(field_output_video_path, "field_output_video_path");
        String field_output_thumb_path = p0VarD.field_output_thumb_path;
        kotlin.jvm.internal.o.f(field_output_thumb_path, "field_output_thumb_path");
        sr4.a aVar2 = new sr4.a(i17, field_work_id, j16, field_output_video_path, field_output_thumb_path, 0, 0L, 0, null, 480, null);
        o0 o0Var2 = p1.f293214a;
        f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
        m mVar = new m(eVar2, aVar2, null);
        this.f317891d = 1;
        return kotlinx.coroutines.l.g(f3Var2, mVar, this) == aVar ? aVar : f0Var;
    }
}
