package ry;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.x5;
import gu.g2;
import iu.j;
import jy.c;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a extends ny.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String name) {
        super(name);
        o.g(name, "name");
    }

    @Override // jy.b
    public void b(np.a context, x5 jumpInfo, c callback) {
        o.g(context, "context");
        o.g(jumpInfo, "jumpInfo");
        o.g(callback, "callback");
        try {
            ((g2) ((j) n0.c(j.class))).da(context.f313045a, jumpInfo);
            callback.c();
        } catch (Exception e16) {
            m2.e("ECS_O.NativeHandler.Live", "handle error: " + e16.getMessage(), null);
            callback.b("handle error");
        }
    }
}
