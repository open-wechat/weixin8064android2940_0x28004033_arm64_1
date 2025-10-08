package xm2;

import android.os.ConditionVariable;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes14.dex */
public final class p6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f425117d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(FinderThumbPlayerProxy finderThumbPlayerProxy) {
        super(0);
        this.f425117d = finderThumbPlayerProxy;
    }

    @Override // di5.a
    public Object invoke() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f425117d;
        o5 o5Var = finderThumbPlayerProxy.f122881q1;
        if (o5Var != null) {
            o5Var.a();
        }
        finderThumbPlayerProxy.f122881q1 = null;
        ConditionVariable conditionVariable = finderThumbPlayerProxy.f122883r1;
        if (conditionVariable == null) {
            return null;
        }
        conditionVariable.open();
        return oh5.f0.f319900a;
    }
}
