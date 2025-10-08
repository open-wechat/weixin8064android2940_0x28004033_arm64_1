package gc5;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class o0 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r0 f237404a;

    public o0(r0 r0Var) {
        this.f237404a = r0Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        m2.j("MicroMsg.WxFileDecodeQueue", "onEnterForeground", null);
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        m2.j("MicroMsg.WxFileDecodeQueue", "onExitForeground", null);
        this.f237404a.e();
    }
}
