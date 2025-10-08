package xm2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.pg;

/* loaded from: classes2.dex */
public final class g7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j7 f424923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f424924e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(j7 j7Var, AppCompatActivity appCompatActivity) {
        super(1);
        this.f424923d = j7Var;
        this.f424924e = appCompatActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb6 = new StringBuilder("$");
        j7 j7Var = this.f424923d;
        sb6.append(j7Var.m0());
        sb6.append(" onFeedSelect ");
        sb6.append(j7Var.f425009z);
        sb6.append(" -> ");
        sb6.append(iIntValue);
        sb6.append('.');
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoCore", sb6.toString(), null);
        if (j7Var.f425009z != iIntValue) {
            AppCompatActivity appCompatActivity = this.f424924e;
            kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type android.app.Activity");
            if (!((pg) d05.z.f207384a.a(appCompatActivity).a(pg.class)).f127401p) {
                pg.f127391z = false;
                com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "resumeFromClickFloatBallAndBack:false", null);
            }
        }
        j7Var.L();
        j7Var.f425009z = iIntValue;
        return oh5.f0.f319900a;
    }
}
