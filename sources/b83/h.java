package b83;

import android.graphics.SurfaceTexture;
import com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class h extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f13055e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ VideoView f13056f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, j jVar, VideoView videoView) {
        super(1);
        this.f13054d = str;
        this.f13055e = jVar;
        this.f13056f = videoView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture it = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("onFirstFrame ");
        String str = this.f13054d;
        sb6.append(str);
        sb6.append(' ');
        sb6.append(it);
        m2.j("MicroMsg.MTR.RenderTargetHolder", sb6.toString(), null);
        j jVar = this.f13055e;
        di5.a aVar = (di5.a) jVar.f13060f.get(str);
        if (aVar != null) {
            aVar.invoke();
        }
        jVar.f13060f.remove(str);
        this.f13056f.setOnSurfaceTextureUpdate(g.f13053d);
        return f0.f319900a;
    }
}
