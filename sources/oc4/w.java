package oc4;

import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.sdk.platformtools.a3;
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
public final class w extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f317915d;

    /* renamed from: e */
    public final /* synthetic */ String f317916e;

    /* renamed from: f */
    public final /* synthetic */ x f317917f;

    /* renamed from: g */
    public final /* synthetic */ int f317918g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(String str, x xVar, int i16, Continuation continuation) {
        super(2, continuation);
        this.f317916e = str;
        this.f317917f = xVar;
        this.f317918g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f317916e, this.f317917f, this.f317918g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317915d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rc4.e eVar = rc4.e.f344350a;
            String str = this.f317916e;
            p0 p0VarD = eVar.d(str);
            x xVar = this.f317917f;
            if (p0VarD == null) {
                m2.e(xVar.f317919d, "updateWorkTypeAndReportByUploadAction get info is null " + str, null);
                return f0Var;
            }
            int i17 = p0VarD.field_work_type;
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            m2.j(xVar.f317919d, "lastWorkType: " + i17 + ", " + str, null);
            int i18 = this.f317918g;
            if (i18 == 5) {
                u5.w.c(a3.f181960a).b(str);
                sc4.a.f354773a.a(p0VarD.field_work_id);
                f0Var2.f292775d = WearableStatusCodes.INVALID_TARGET_NODE;
            } else if (i18 == 6) {
                f0Var2.f292775d = i17 == 4001 ? WearableStatusCodes.ASSET_UNAVAILABLE : i17;
            } else if (i18 == 9) {
                f0Var2.f292775d = 4009;
            }
            m2.j(xVar.f317919d, "currentWorkType: " + f0Var2.f292775d + ", " + str, null);
            eVar.f(str, f0Var2.f292775d);
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            v vVar = new v(this.f317918g, this.f317916e, i17, f0Var2, null);
            this.f317915d = 1;
            if (kotlinx.coroutines.l.g(f3Var, vVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
