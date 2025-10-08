package o33;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.plugin.magicbrush.texture.IPCMBExternalInputData;
import com.tencent.mm.sdk.platformtools.z9;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class g extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f316334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f316335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f316336f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f316337g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f316338h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(int i16, int i17, int i18, String str, h hVar) {
        super(1);
        this.f316334d = i16;
        this.f316335e = i17;
        this.f316336f = i18;
        this.f316337g = str;
        this.f316338h = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        int i16 = this.f316335e;
        int i17 = this.f316334d;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i17, i16);
        }
        StringBuilder sb6 = new StringBuilder("get surfaceTexture, width:");
        sb6.append(i17);
        sb6.append(", height: ");
        sb6.append(i16);
        sb6.append(" start ipc registerSurface, id: ");
        int i18 = this.f316336f;
        sb6.append(i18);
        af0.c.b("MicroMsg.MBJsApiRegisterExternalTexture", sb6.toString(), new Object[0]);
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCMBExternalInputData(a43.l.f955e, i18, this.f316337g, new Surface(surfaceTexture)), b.class, new f(this.f316338h));
        return f0.f319900a;
    }
}
