package p23;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.plugin.magicbrush.view.MBSurfaceStub;
import java.util.Collection;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323775d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(r0 r0Var) {
        super(0);
        this.f323775d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323775d;
        Collection<MBSurfaceStub> collectionValues = r0Var.f323889j.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (MBSurfaceStub mBSurfaceStub : collectionValues) {
            TextureView textureView = mBSurfaceStub.f139421d;
            if (textureView != null) {
                mBSurfaceStub.removeView(textureView);
            }
            mBSurfaceStub.f139421d = null;
            SurfaceTexture surfaceTexture = mBSurfaceStub.f139422e;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
        r0Var.f323889j.clear();
        HashMap map = r0Var.f323890k;
        Collection<c43.g> collectionValues2 = map.values();
        kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
        for (c43.g gVar : collectionValues2) {
            gVar.f19524e.post(new c43.a(gVar));
        }
        map.clear();
        return oh5.f0.f319900a;
    }
}
