package p23;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub;

/* loaded from: classes8.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MBSurfaceStub f323849f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r0 r0Var, int i16, MBSurfaceStub mBSurfaceStub) {
        super(0);
        this.f323847d = r0Var;
        this.f323848e = i16;
        this.f323849f = mBSurfaceStub;
    }

    @Override // di5.a
    public Object invoke() {
        j23.c0 c0Var;
        MBBuildConfig mBBuildConfig = this.f323847d.f323885f;
        MBSurfaceStub mBSurfaceStub = this.f323849f;
        if (mBBuildConfig != null && (c0Var = mBBuildConfig.f139136p) != null) {
            c0Var.j7(this.f323848e, mBSurfaceStub);
        }
        TextureView textureView = mBSurfaceStub.f139421d;
        if (textureView != null) {
            mBSurfaceStub.removeView(textureView);
        }
        mBSurfaceStub.f139421d = null;
        SurfaceTexture surfaceTexture = mBSurfaceStub.f139422e;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        return oh5.f0.f319900a;
    }
}
