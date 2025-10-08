package dd0;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.LruCache;
import android.view.animation.LinearInterpolator;
import com.tencent.pigeon.flutter_pag.FlutterPAGInfo;
import com.tencent.pigeon.flutter_pag.PAGViewListenerApi;
import io.flutter.Log;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.view.TextureRegistry;
import java.util.LinkedList;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.libpag.PAGFile;
import org.libpag.PAGPlayer;
import org.libpag.PAGSurface;

/* loaded from: classes12.dex */
public final class t {
    public final LinkedList A;
    public final ValueAnimator.AnimatorUpdateListener B;
    public final Animator.AnimatorListener C;

    /* renamed from: a, reason: collision with root package name */
    public final Context f210172a;

    /* renamed from: b, reason: collision with root package name */
    public final TextureRegistry f210173b;

    /* renamed from: c, reason: collision with root package name */
    public final BinaryMessenger f210174c;

    /* renamed from: d, reason: collision with root package name */
    public final String f210175d;

    /* renamed from: e, reason: collision with root package name */
    public final LruCache f210176e;

    /* renamed from: f, reason: collision with root package name */
    public PAGPlayer f210177f;

    /* renamed from: g, reason: collision with root package name */
    public PAGFile f210178g;

    /* renamed from: h, reason: collision with root package name */
    public PAGSurface f210179h;

    /* renamed from: i, reason: collision with root package name */
    public FlutterPAGInfo f210180i;

    /* renamed from: j, reason: collision with root package name */
    public SurfaceTexture f210181j;

    /* renamed from: k, reason: collision with root package name */
    public TextureRegistry.SurfaceTextureEntry f210182k;

    /* renamed from: l, reason: collision with root package name */
    public final PAGViewListenerApi f210183l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f210184m;

    /* renamed from: n, reason: collision with root package name */
    public double f210185n;

    /* renamed from: o, reason: collision with root package name */
    public long f210186o;

    /* renamed from: p, reason: collision with root package name */
    public final ValueAnimator f210187p;

    /* renamed from: q, reason: collision with root package name */
    public long f210188q;

    /* renamed from: r, reason: collision with root package name */
    public int f210189r;

    /* renamed from: s, reason: collision with root package name */
    public int f210190s;

    /* renamed from: t, reason: collision with root package name */
    public double f210191t;

    /* renamed from: u, reason: collision with root package name */
    public final x0 f210192u;

    /* renamed from: v, reason: collision with root package name */
    public final th5.l f210193v;

    /* renamed from: w, reason: collision with root package name */
    public q2 f210194w;

    /* renamed from: x, reason: collision with root package name */
    public q2 f210195x;

    /* renamed from: y, reason: collision with root package name */
    public final LinkedList f210196y;

    /* renamed from: z, reason: collision with root package name */
    public final LinkedList f210197z;

    /* JADX WARN: Multi-variable type inference failed */
    public t(Context context, TextureRegistry textureRegistry, BinaryMessenger binaryMessenger, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(textureRegistry, "textureRegistry");
        kotlin.jvm.internal.o.g(binaryMessenger, "binaryMessenger");
        this.f210172a = context;
        this.f210173b = textureRegistry;
        this.f210174c = binaryMessenger;
        this.f210175d = "MicroMsg.FlutterPAGViewController@" + j16;
        this.f210176e = new LruCache(128);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        kotlin.jvm.internal.o.f(valueAnimatorOfFloat, "ofFloat(...)");
        this.f210187p = valueAnimatorOfFloat;
        this.f210191t = 1.0d;
        this.f210192u = y0.b();
        this.f210193v = ((b3) r3.a(null, 1, null)).plus(p1.f293216c.y(1));
        this.f210196y = new LinkedList();
        this.f210197z = new LinkedList();
        this.A = new LinkedList();
        f fVar = new f(this, j16);
        this.B = fVar;
        k kVar = new k(this, j16);
        this.C = kVar;
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(fVar);
        valueAnimatorOfFloat.addListener(kVar);
        this.f210183l = new PAGViewListenerApi(binaryMessenger, null, 2, 0 == true ? 1 : 0);
    }

    public final void a() {
        SurfaceTexture surfaceTexture = this.f210181j;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.f210181j = null;
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = this.f210182k;
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.release();
        }
        this.f210187p.cancel();
        kotlinx.coroutines.l.d(this.f210192u, this.f210193v, null, new n(this, null), 2, null);
        Log.i(this.f210175d, "release");
    }
}
