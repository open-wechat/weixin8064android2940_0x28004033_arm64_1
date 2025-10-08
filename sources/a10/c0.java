package a10;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class c0 extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s0 f354b;

    public c0(s0 s0Var) {
        this.f354b = s0Var;
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        m2.j("MicroMsg.FlutterEngineService", "onEnterBackground", null);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        m2.j("MicroMsg.FlutterEngineService", "onExitBackground", null);
        s0 s0Var = this.f354b;
        if (s0Var.f392o) {
            s0Var.ya();
        }
    }
}
