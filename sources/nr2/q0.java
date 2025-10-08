package nr2;

import android.content.Context;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.thumbplayer.api.ITPPlayer;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.TextureRegistry;
import java.util.HashMap;
import java.util.Objects;

/* loaded from: classes14.dex */
public class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f313485a;

    /* renamed from: b, reason: collision with root package name */
    public final String f313486b;

    /* renamed from: c, reason: collision with root package name */
    public String f313487c;

    /* renamed from: f, reason: collision with root package name */
    public s0 f313490f;

    /* renamed from: g, reason: collision with root package name */
    public Surface f313491g;

    /* renamed from: h, reason: collision with root package name */
    public final TextureRegistry.SurfaceTextureEntry f313492h;

    /* renamed from: j, reason: collision with root package name */
    public final EventChannel f313494j;

    /* renamed from: k, reason: collision with root package name */
    public final MethodChannel.Result f313495k;

    /* renamed from: d, reason: collision with root package name */
    public boolean f313488d = false;

    /* renamed from: e, reason: collision with root package name */
    public String f313489e = "";

    /* renamed from: i, reason: collision with root package name */
    public final x0 f313493i = new x0();

    /* renamed from: l, reason: collision with root package name */
    public boolean f313496l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f313497m = false;

    /* renamed from: n, reason: collision with root package name */
    public final q3 f313498n = new g0(this);

    public q0(Context context, EventChannel eventChannel, TextureRegistry.SurfaceTextureEntry surfaceTextureEntry, String str, MethodChannel.Result result) {
        this.f313486b = "";
        this.f313487c = "";
        this.f313485a = context;
        this.f313494j = eventChannel;
        this.f313492h = surfaceTextureEntry;
        this.f313495k = result;
        this.f313486b = str;
        this.f313487c = str;
        eventChannel.setStreamHandler(new h0(this));
        HashMap map = new HashMap();
        map.put("textureId", Long.valueOf(surfaceTextureEntry.id()));
        result.success(map);
    }

    public void a() {
        if (this.f313496l) {
            v vVar = (v) this.f313490f;
            Objects.toString(vVar.f313511c);
            e4 e4Var = vVar.f313522n;
            if (e4Var != null) {
                e4Var.d();
            }
            ITPPlayer iTPPlayer = vVar.f313511c;
            if (iTPPlayer != null) {
                iTPPlayer.stop();
            }
        }
        this.f313492h.release();
        this.f313494j.setStreamHandler(null);
        Surface surface = this.f313491g;
        if (surface != null && surface.isValid()) {
            this.f313491g.release();
        }
        s0 s0Var = this.f313490f;
        if (s0Var != null) {
            v vVar2 = (v) s0Var;
            Objects.toString(vVar2.f313511c);
            ITPPlayer iTPPlayer2 = vVar2.f313511c;
            if (iTPPlayer2 != null) {
                iTPPlayer2.setSurface(null);
            }
            ITPPlayer iTPPlayer3 = vVar2.f313511c;
            if (iTPPlayer3 != null) {
                iTPPlayer3.release();
            }
        }
    }

    public String b() {
        s0 s0Var = this.f313490f;
        return s0Var != null ? ((v) s0Var).f313512d : "";
    }

    public void c() {
        m2.j("MicroMsg.FlutterVideoPlayerPlugin", "VideoPlayer pause %s", Integer.valueOf(hashCode()));
        v vVar = (v) this.f313490f;
        Objects.toString(vVar.f313511c);
        ITPPlayer iTPPlayer = vVar.f313511c;
        if (iTPPlayer != null) {
            iTPPlayer.pause();
        }
        ITPPlayer iTPPlayer2 = vVar.f313511c;
        if (iTPPlayer2 != null) {
            iTPPlayer2.pauseDownload();
        }
    }

    public void d(int i16) {
        m2.j("MicroMsg.FlutterVideoPlayerPlugin", "VideoPlayer seekTo %s", Integer.valueOf(hashCode()));
        v vVar = (v) this.f313490f;
        String str = "video_status seek " + vVar.f313511c + ", state: " + vVar.f313518j;
        String str2 = vVar.f313509a;
        m2.j(str2, str, null);
        if (vVar.f313518j < 4) {
            m2.e(str2, "video_status wrong seek", null);
            return;
        }
        ITPPlayer iTPPlayer = vVar.f313511c;
        if (iTPPlayer != null) {
            iTPPlayer.resumeDownload();
        }
        ITPPlayer iTPPlayer2 = vVar.f313511c;
        if (iTPPlayer2 != null) {
            iTPPlayer2.seekTo(i16, 3);
        }
    }
}
