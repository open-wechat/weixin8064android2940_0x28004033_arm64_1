package xx;

import com.tencent.mm.feature.ecs.gift.ui.EcsGiftSendThanksLogicUI;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EcsGiftSendThanksLogicUI f428160d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f428161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f428162f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(EcsGiftSendThanksLogicUI ecsGiftSendThanksLogicUI, String str, String str2) {
        super(1);
        this.f428160d = ecsGiftSendThanksLogicUI;
        this.f428161e = str;
        this.f428162f = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        x0 x0VarB = us4.m.b(this.f428160d);
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(x0VarB, b0.f293133a, null, new o(zBooleanValue, this.f428161e, this.f428160d, this.f428162f, null), 2, null);
        return f0.f319900a;
    }
}
