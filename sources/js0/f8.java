package js0;

import com.google.android.gms.wearable.WearableStatusCodes;
import gl.ab;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class f8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f283494d;

    /* renamed from: e */
    public final /* synthetic */ String f283495e;

    /* renamed from: f */
    public final /* synthetic */ g8 f283496f;

    /* renamed from: g */
    public final /* synthetic */ int f283497g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(String str, g8 g8Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f283495e = str;
        this.f283496f = g8Var;
        this.f283497g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f8(this.f283495e, this.f283496f, this.f283497g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283494d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ts0.d dVar = ts0.d.f366763a;
            String str = this.f283495e;
            ab abVarD = dVar.d(str);
            g8 g8Var = this.f283496f;
            if (abVarD == null) {
                com.tencent.mm.sdk.platformtools.m2.e(g8Var.f283510d, "updateWorkTypeAndReportByUploadAction get info is null " + str, null);
                return f0Var;
            }
            int i17 = abVarD.field_work_type;
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            com.tencent.mm.sdk.platformtools.m2.j(g8Var.f283510d, "lastWorkType: " + i17 + ", " + str, null);
            int i18 = this.f283497g;
            if (i18 == 5) {
                u5.w.c(com.tencent.mm.sdk.platformtools.a3.f181960a).b(str);
                ss0.m.f358584a.a(abVarD.field_work_id);
                f0Var2.f292775d = WearableStatusCodes.INVALID_TARGET_NODE;
            } else if (i18 == 6) {
                f0Var2.f292775d = i17 == 4001 ? WearableStatusCodes.ASSET_UNAVAILABLE : i17;
            } else if (i18 == 9) {
                f0Var2.f292775d = 4009;
            }
            com.tencent.mm.sdk.platformtools.m2.j(g8Var.f283510d, "currentWorkType: " + f0Var2.f292775d + ", " + str, null);
            dVar.e(str, f0Var2.f292775d);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            e8 e8Var = new e8(this.f283497g, this.f283495e, i17, f0Var2, null);
            this.f283494d = 1;
            if (kotlinx.coroutines.l.g(f3Var, e8Var, this) == aVar) {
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
