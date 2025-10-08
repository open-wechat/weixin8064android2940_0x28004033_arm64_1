package sr2;

import com.tencent.mm.plugin.voip.model.l3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class a implements l3 {

    /* renamed from: d, reason: collision with root package name */
    public final String f358298d;

    public a(String engineId) {
        kotlin.jvm.internal.o.g(engineId, "engineId");
        this.f358298d = engineId;
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void I(boolean z16) {
        m2.j("MicroMsg.ClearFlutterEngineOnShutdown", "onShutDown: " + z16 + ", engineId=" + this.f358298d, null);
        b0.f358301d.f();
    }
}
