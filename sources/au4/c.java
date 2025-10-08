package au4;

import com.tencent.mm.app.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes4.dex */
public final class c implements e {
    @Override // au4.e
    public boolean a() {
        return (a3.m() && b()) || (a3.v() && b()) || x.INSTANCE.f51246n;
    }

    public final boolean b() {
        String strL0 = x8.l0(a3.f181960a);
        m2.j("ForegroundCondition", "[existForegroundActivity] " + strL0, null);
        o.d(strL0);
        return (strL0.length() > 0) && n0.y(strL0, "com.tencent.mm", false);
    }
}
