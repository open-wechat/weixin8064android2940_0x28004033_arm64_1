package bn3;

import com.tencent.mm.sdk.platformtools.l2;
import gj4.y2;

/* loaded from: classes.dex */
public final class i extends cn3.c {

    /* renamed from: e */
    public static final i f17132e = new i();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        l2.c(env.f247396a);
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return "openGpsSetting";
    }
}
