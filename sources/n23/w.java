package n23;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.b4;
import com.tencent.mm.plugin.magicbrush.core.MagicBrushServiceContextBase;
import com.tencent.mm.plugin.magicbrush.z3;
import j23.y;

/* loaded from: classes8.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicBrushServiceContextBase f308378d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(MagicBrushServiceContextBase magicBrushServiceContextBase) {
        super(0);
        this.f308378d = magicBrushServiceContextBase;
    }

    @Override // di5.a
    public Object invoke() {
        bv4.m mVarC = n0.c(b4.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        bv4.m mVarC2 = n0.c(z3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        return new t(this.f308378d, (y) mVarC, (j23.u) mVarC2);
    }
}
