package ml3;

import com.tencent.mm.plugin.repairer.ui.monitor.RepairerMonitorUI;

/* loaded from: classes6.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMonitorUI f305809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(RepairerMonitorUI repairerMonitorUI) {
        super(0);
        this.f305809d = repairerMonitorUI;
    }

    @Override // di5.a
    public Object invoke() {
        return new kl3.b(new kl3.f(this.f305809d));
    }
}
