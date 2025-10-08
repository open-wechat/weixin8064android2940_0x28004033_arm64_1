package rq2;

import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;

/* loaded from: classes11.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o f348551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(o oVar) {
        super(1);
        this.f348551d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).intValue();
        boolean zIsBackground = ProcessExplicitBackgroundOwner.INSTANCE.isBackground();
        o oVar = this.f348551d;
        if (zIsBackground || ProcessDeepBackgroundOwner.INSTANCE.isBackground() || oVar.f348600s) {
            oVar.a(0L, g0.f348571e);
        } else {
            oVar.a(oVar.f348583b, g0.f348570d);
        }
        return oh5.f0.f319900a;
    }
}
