package xk2;

import com.tencent.mm.ui.MMActivity;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import qb2.d4;
import wq4.ts5;
import zd2.v0;

/* loaded from: classes3.dex */
public final class c extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f424411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f424412e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tb2.e f424413f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ts5 f424414g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, tb2.e eVar2, ts5 ts5Var, Continuation continuation) {
        super(2, continuation);
        this.f424412e = eVar;
        this.f424413f = eVar2;
        this.f424414g = ts5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f424412e, this.f424413f, this.f424414g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424411d;
        if (i16 != 0) {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        d4 d4Var = d4.f334257a;
        MMActivity mMActivity = (MMActivity) this.f424412e.f424420a;
        tb2.e eVar = this.f424413f;
        ts5 ts5Var = this.f424414g;
        long j16 = ts5Var.getLong(3);
        long j17 = ts5Var.getLong(2);
        String string = ts5Var.getString(4);
        String str = string == null ? "" : string;
        tb2.e eVar2 = this.f424413f;
        byte[] bArr = ((zd2.x0) eVar2.a(zd2.x0.class)).f444314n;
        String string2 = ts5Var.getString(6);
        String str2 = string2 != null ? string2 : "";
        String str3 = ((v0) eVar2.a(v0.class)).f444126b5;
        this.f424411d = 1;
        Object objH = d4Var.h(mMActivity, eVar, true, true, j16, j17, str, bArr, str2, null, 3, str3, (4096 & 4096) != 0 ? Boolean.TRUE : null, this);
        return objH == aVar ? aVar : objH;
    }
}
