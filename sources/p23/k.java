package p23;

import android.util.SparseIntArray;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323839e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f323840f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r0 r0Var, int i16, boolean z16) {
        super(0);
        this.f323838d = r0Var;
        this.f323839e = i16;
        this.f323840f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        j23.c0 c0Var;
        m2.j(this.f323838d.f323899t, "canvas view " + this.f323839e + " first frame rendered", null);
        MBBuildConfig mBBuildConfig = this.f323838d.f323885f;
        if (mBBuildConfig != null && (c0Var = mBBuildConfig.f139136p) != null) {
            c0Var.p(this.f323839e, this.f323840f);
        }
        MBBuildConfig mBBuildConfig2 = this.f323838d.f323885f;
        if (mBBuildConfig2 != null && mBBuildConfig2.f139138r != null) {
            int i16 = this.f323839e;
            boolean z16 = this.f323840f;
            m2.j("MicroMsg.MagicSclMBFrameBiz", "onCanvasViewFirstFrameRendered canvasId: " + i16 + ", surfaceReady:" + z16, null);
            if (!z16) {
                SparseIntArray sparseIntArray = t91.x0.M;
                synchronized (sparseIntArray) {
                    sparseIntArray.put(i16, 1);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
