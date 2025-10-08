package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f355981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f355982e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f355983f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f355984g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ArrayList f355985h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ArrayList f355986i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(m1 m1Var, String str, long j16, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Continuation continuation) {
        super(2, continuation);
        this.f355981d = m1Var;
        this.f355982e = str;
        this.f355983f = j16;
        this.f355984g = arrayList;
        this.f355985h = arrayList2;
        this.f355986i = arrayList3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f355981d, this.f355982e, this.f355983f, this.f355984g, this.f355985h, this.f355986i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m1 m1Var = this.f355981d;
        m1.a(m1Var);
        rg1.m mVar = new rg1.m();
        vg1.g gVar = vg1.g.f381517a;
        String str = this.f355982e;
        boolean zB = gVar.b(str);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zB) {
            com.tencent.wechat.aff.migration.a aVar2 = m1Var.f355887d;
            if (aVar2 != null) {
                aVar2.a(this.f355983f, 0L, new ArrayList());
            }
            return f0Var;
        }
        String str2 = m1Var.f355884a;
        StringBuilder sb6 = new StringBuilder("[filterRestoreMediaAsync] taskId=");
        long j16 = this.f355983f;
        sb6.append(j16);
        sb6.append(", convId=");
        sb6.append(str);
        sb6.append(", scopeTimer_step1=");
        sb6.append(mVar);
        m2.j(str2, sb6.toString(), null);
        oh5.l lVarF = gVar.f(str, this.f355984g, this.f355985h, this.f355986i);
        long jLongValue = ((Number) lVarF.f319907d).longValue();
        ArrayList arrayList = (ArrayList) lVarF.f319908e;
        m2.j(m1Var.f355884a, "[filterRestoreMediaAsync] taskId=" + j16 + ", convId=" + str + ", scopeTimer_step2=" + mVar, null);
        com.tencent.wechat.aff.migration.a aVar3 = m1Var.f355887d;
        if (aVar3 != null) {
            aVar3.a(this.f355983f, jLongValue, arrayList);
        }
        return f0Var;
    }
}
