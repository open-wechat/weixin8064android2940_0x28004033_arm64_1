package my;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.na;
import f12.y0;
import gf5.x5;
import kotlin.jvm.internal.o;
import m00.i0;

/* loaded from: classes7.dex */
public final class a extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, jy.c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        m2.j("ECS_O.NativeHandler.FinderLotteryCompleteRecord", "handle FinderLotteryCompleteRecord jump", null);
        i0 i0Var = (i0) n0.c(i0.class);
        Context context2 = context.f313045a;
        ((y0) i0Var).getClass();
        o.g(context2, "context");
        ((j0) ((na) n0.c(na.class))).jd(context2, null, true);
        callback.c();
    }
}
