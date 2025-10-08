package oc4;

import android.content.ContentValues;
import com.google.android.gms.wearable.WearableStatusCodes;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import gl.p0;
import ht4.i0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import lt4.c1;
import lt4.h0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f317904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f317905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f317906f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f317907g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(int i16, int i17, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f317905e = i16;
        this.f317906f = i17;
        this.f317907g = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f317905e, this.f317906f, this.f317907g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317904d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rc4.e eVar = rc4.e.f344350a;
            int i17 = this.f317906f;
            int i18 = this.f317905e;
            p0 p0VarC = eVar.c(i18, i17);
            if (p0VarC == null) {
                m2.j(this.f317907g.f317919d, "updateWorkTimeOut get info is null, " + i18, null);
                return f0Var;
            }
            u5.w.c(a3.f181960a).b(p0VarC.field_work_id);
            sc4.a.f354773a.a(p0VarC.field_work_id);
            i0 i0VarA = eVar.a();
            lt4.i0 i0Var = p0.R;
            ContentValues contentValues = new ContentValues();
            contentValues.put("work_type", Integer.valueOf(WearableStatusCodes.DATA_ITEM_TOO_LARGE));
            h0 h0VarI = p0.V.i(Integer.valueOf(i18));
            c1 c1VarJ = p0.R.j(contentValues);
            c1VarJ.b(h0VarI);
            m2.j("MicroMsg\uff0cBackgroundVideoInfoStorageManager", "updateWorkTypeBySnsLocalId >> workType: 4003, result: " + c1VarJ.a().f(i0VarA), null);
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            s sVar = new s(p0VarC, null);
            this.f317904d = 1;
            if (kotlinx.coroutines.l.g(f3Var, sVar, this) == aVar) {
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
