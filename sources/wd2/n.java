package wd2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import qb2.nc;
import wq4.a04;
import wq4.jp1;
import wq4.u74;

/* loaded from: classes3.dex */
public final class n extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public long f390970d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f390971e;

    /* renamed from: f, reason: collision with root package name */
    public u74 f390972f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        a04 a04Var;
        a04 a04Var2;
        a04 a04Var3;
        jp1 jp1Var;
        tb2.e eVar = tb2.e.f363001m;
        boolean z16 = false;
        long j16 = 0;
        long j17 = (eVar == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
        qb2.k4 k4VarA = qb2.k4.A.a(getIntent());
        u74 u74Var = null;
        if (k4VarA == null && j17 != 0) {
            nc ncVar = nc.f334681a;
            xd2.n nVar = nc.D;
            k4VarA = nVar != null ? nVar.f422710f : null;
        }
        if (k4VarA != null && (a04Var3 = k4VarA.f334560z) != null) {
            j16 = a04Var3.getLong(17);
        }
        this.f390970d = j16;
        if (k4VarA != null && (a04Var2 = k4VarA.f334560z) != null) {
            z16 = a04Var2.getBoolean(19);
        }
        this.f390971e = z16;
        if (k4VarA != null && (a04Var = k4VarA.f334560z) != null) {
            u74Var = (u74) a04Var.getCustom(18);
        }
        this.f390972f = u74Var;
    }
}
