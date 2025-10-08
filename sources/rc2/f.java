package rc2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.view.ab;
import com.tencent.mm.plugin.finder.live.view.wb;

/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344194d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wb f344195e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(f0 f0Var, wb wbVar) {
        super(2);
        this.f344194d = f0Var;
        this.f344195e = wbVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        f0 f0Var = this.f344194d;
        ab abVar = (ab) ((oh5.n) f0Var.X).getValue();
        yk2.a aVar = f0Var.I;
        if (aVar != null) {
            abVar.V(iIntValue, iIntValue2, aVar, this.f344195e, null);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }
}
