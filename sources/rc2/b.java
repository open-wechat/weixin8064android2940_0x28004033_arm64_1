package rc2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.view.ab;
import com.tencent.mm.plugin.finder.live.view.wb;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wb f344153e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f0 f0Var, wb wbVar) {
        super(1);
        this.f344152d = f0Var;
        this.f344153e = wbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        f0 f0Var = this.f344152d;
        if (iIntValue <= 0) {
            f0.T(f0Var, 2, this.f344153e);
        } else {
            wb wbVar = this.f344153e;
            ab abVar = (ab) ((oh5.n) f0Var.X).getValue();
            yk2.a aVar = f0Var.I;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            abVar.V(7, iIntValue, aVar, wbVar, new c0(f0Var));
        }
        return oh5.f0.f319900a;
    }
}
