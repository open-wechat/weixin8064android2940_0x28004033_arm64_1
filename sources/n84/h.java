package n84;

import android.content.Context;
import com.tencent.mm.plugin.ting.playapp.custom.TingCustomFlotBallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.unit_rc.WeakPtr;

/* loaded from: classes9.dex */
public final class h extends h84.g {
    public final g84.c A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g84.c playAppConfig) {
        super(playAppConfig.m());
        kotlin.jvm.internal.o.g(playAppConfig, "playAppConfig");
        this.A = playAppConfig;
    }

    @Override // h84.g
    public q74.a h2() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new TingCustomFlotBallView(context);
    }

    @Override // h84.g
    public String i2() {
        return this.A.n();
    }

    @Override // h84.g
    public int j2() {
        return this.A.l();
    }

    @Override // h84.a
    public void k() {
        this.A.k();
    }

    @Override // h84.g, h84.a
    public void o0(WeakPtr weakPtr) {
        super.o0(weakPtr);
    }
}
