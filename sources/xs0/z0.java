package xs0;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;
import ls0.l7;

/* loaded from: classes6.dex */
public final class z0 implements TextureView.SurfaceTextureListener {

    /* renamed from: d */
    public final /* synthetic */ b2 f427492d;

    public z0(b2 b2Var) {
        this.f427492d = b2Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "onSurfaceTextureAvailable() called with: surface = " + surface + ", width = " + i16 + ", height = " + i17, null);
        Activity context = this.f427492d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).d4(new Surface(surface));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "onSurfaceTextureDestroyed: ", null);
        Activity context = this.f427492d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class))).d4(null);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        l7 l7Var;
        kotlin.jvm.internal.o.g(surface, "surface");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Template.TemplateControlUIC", "onSurfaceTextureSizeChanged() called with: surface = " + surface + ", width = " + i16 + ", height = " + i17, null);
        Activity context = this.f427492d.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MaasSdkUIC maasSdkUIC = (MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class));
        com.tencent.mm.sdk.platformtools.m2.j("MaasMultiTemplate.MaasSdkUIC", "notifySurfaceChanged() called with: format = 1, width = " + i16 + ", height = " + i17, null);
        if (!maasSdkUIC.B || (l7Var = maasSdkUIC.f65677d) == null) {
            return;
        }
        l7Var.f299793a.notifySurfaceChanged(1, i16, i17);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
