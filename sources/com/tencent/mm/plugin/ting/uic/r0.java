package com.tencent.mm.plugin.ting.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r0 extends z {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.plugin.ting.uic.z, com.tencent.mm.plugin.ting.uic.i
    public Object d(boolean z16, boolean z17, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        m2.j("MicroMsg.TingRadioChannelFloatBallAnimationUIC", "exitWithAnimation backClose: " + z16, null);
        zs4.b.g(new q0(z16, this, z17, nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }
}
