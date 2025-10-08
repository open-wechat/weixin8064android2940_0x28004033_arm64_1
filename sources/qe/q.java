package qe;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f335827a = new q();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f335828b = oh5.h.a(p.f335826d);

    public final r4 a() {
        return (r4) ((oh5.n) f335828b).getValue();
    }

    public final void b(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        a().putInt("SwitchRenderLogic#".concat(appId), i16);
    }

    public final void c(int i16) {
        m2.j("SwitchRenderLogic", "setDeafultMode:" + i16, null);
        a().putInt("SwitchRenderLogic#Default", i16);
    }
}
