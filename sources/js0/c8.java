package js0;

import android.content.ContentValues;
import com.google.android.gms.wearable.WearableStatusCodes;
import gl.ab;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f283445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283446f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g8 f283447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(int i16, int i17, g8 g8Var, Continuation continuation) {
        super(2, continuation);
        this.f283445e = i16;
        this.f283446f = i17;
        this.f283447g = g8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c8(this.f283445e, this.f283446f, this.f283447g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283444d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ts0.d dVar = ts0.d.f366763a;
            int i17 = this.f283446f;
            int i18 = this.f283445e;
            ab abVarC = dVar.c(i18, i17);
            if (abVarC == null) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f283447g.f283510d, "updateWorkTimeOut get info is null, " + i18, null);
                return f0Var;
            }
            u5.w.c(com.tencent.mm.sdk.platformtools.a3.f181960a).b(abVarC.field_work_id);
            ss0.m.f358584a.a(abVarC.field_work_id);
            ht4.i0 i0VarA = dVar.a();
            lt4.i0 i0Var = ab.f248292y;
            ContentValues contentValues = new ContentValues();
            contentValues.put("work_type", Integer.valueOf(WearableStatusCodes.DATA_ITEM_TOO_LARGE));
            lt4.h0 h0VarI = ab.C.i(Integer.valueOf(i18));
            lt4.c1 c1VarJ = ab.f248292y.j(contentValues);
            c1VarJ.b(h0VarI);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TemplateBackgroundVideoInfoStorageManager", "updateWorkTypeBySnsLocalId >> workType: 4003, result: " + c1VarJ.a().f(i0VarA), null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            b8 b8Var = new b8(abVarC, null);
            this.f283444d = 1;
            if (kotlinx.coroutines.l.g(f3Var, b8Var, this) == aVar) {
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
