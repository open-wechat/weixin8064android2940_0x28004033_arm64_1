package p23;

import android.view.TextureView;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub;

/* loaded from: classes8.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MBSurfaceStub f323827f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r0 r0Var, int i16, MBSurfaceStub mBSurfaceStub) {
        super(0);
        this.f323825d = r0Var;
        this.f323826e = i16;
        this.f323827f = mBSurfaceStub;
    }

    @Override // di5.a
    public Object invoke() {
        j23.c0 c0Var;
        r0 r0Var = this.f323825d;
        MBBuildConfig mBBuildConfig = r0Var.f323885f;
        MBSurfaceStub mBSurfaceStub = this.f323827f;
        if (mBBuildConfig != null && (c0Var = mBBuildConfig.f139136p) != null) {
            c0Var.z6(this.f323826e, mBSurfaceStub);
        }
        MBBuildConfig mBBuildConfig2 = r0Var.f323885f;
        boolean z16 = mBBuildConfig2 != null ? mBBuildConfig2.f139141u : false;
        if (mBSurfaceStub.f139421d == null) {
            TextureView textureView = new TextureView(mBSurfaceStub.getContext());
            textureView.setOpaque(false);
            textureView.setSurfaceTextureListener(mBSurfaceStub);
            mBSurfaceStub.f139421d = textureView;
            if (z16) {
                mBSurfaceStub.setBackgroundColor(-16777216);
            }
            mBSurfaceStub.addView(mBSurfaceStub.f139421d);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                mBSurfaceStub.setContentDescription("MBView");
                TextureView textureView2 = mBSurfaceStub.f139421d;
                if (textureView2 != null) {
                    textureView2.setContentDescription("MBTextureView");
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
