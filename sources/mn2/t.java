package mn2;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.Surface;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.xeffect.VLogDirector;
import java.util.List;
import ph5.b0;
import wm4.k4;

/* loaded from: classes13.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public int f305986a;

    /* renamed from: b, reason: collision with root package name */
    public int f305987b;

    /* renamed from: d, reason: collision with root package name */
    public um0.h f305989d;

    /* renamed from: e, reason: collision with root package name */
    public HandlerThread f305990e;

    /* renamed from: f, reason: collision with root package name */
    public q3 f305991f;

    /* renamed from: g, reason: collision with root package name */
    public di5.l f305992g;

    /* renamed from: h, reason: collision with root package name */
    public Surface f305993h;

    /* renamed from: i, reason: collision with root package name */
    public SurfaceTexture f305994i;

    /* renamed from: j, reason: collision with root package name */
    public lm0.c f305995j;

    /* renamed from: l, reason: collision with root package name */
    public r64.a f305997l;

    /* renamed from: m, reason: collision with root package name */
    public lm0.c f305998m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f305999n;

    /* renamed from: o, reason: collision with root package name */
    public di5.p f306000o;

    /* renamed from: p, reason: collision with root package name */
    public volatile long f306001p;

    /* renamed from: c, reason: collision with root package name */
    public final String f305988c = "MicroMsg.TPTrackThumbRenderer@" + hashCode();

    /* renamed from: k, reason: collision with root package name */
    public VLogDirector f305996k = new VLogDirector();

    static {
        k4.R.b();
    }

    public t(int i16, int i17) {
        this.f305986a = i16;
        this.f305987b = i17;
    }

    public static final void a(t tVar, long j16) {
        int i16;
        int i17;
        tVar.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j17 = j16 / 1000000;
        if (Math.abs(j17 - tVar.f306001p) > 100) {
            return;
        }
        m2.j(tVar.f305988c, "renderFrame " + j17 + ' ' + j16, null);
        lm0.c cVar = tVar.f305995j;
        int i18 = cVar != null ? cVar.f298746e : 0;
        if (i18 <= 0) {
            return;
        }
        r64.a aVar = tVar.f305997l;
        int i19 = aVar != null ? aVar.f342886v : 0;
        int i26 = aVar != null ? aVar.f342887w : 0;
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.f342875k) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            i17 = 0;
        } else {
            if (numValueOf != null && numValueOf.intValue() == 90) {
                i16 = 1;
            } else if (numValueOf != null && numValueOf.intValue() == 180) {
                i16 = 2;
            } else {
                if (numValueOf != null && numValueOf.intValue() == 270) {
                    i16 = 3;
                }
                i17 = 0;
            }
            i17 = i16;
        }
        if (i19 <= 0 || i26 <= 0) {
            return;
        }
        qa5.f fVar = new qa5.f(i18, i19, i26, true, i17);
        fVar.f334107g.setEmpty();
        fVar.f334108h.set(0, 0, i19, i26);
        l65.p.a(fVar.f334108h, new Rect(0, 0, tVar.f305986a, tVar.f305987b));
        List listC = b0.c(fVar);
        lm0.c cVar2 = tVar.f305998m;
        int i27 = cVar2 != null ? cVar2.f298746e : 0;
        if (i27 <= 0) {
            return;
        }
        if (tVar.f305999n) {
            GLES20.glBindTexture(3553, i27);
            GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, tVar.f305986a, tVar.f305987b, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
            GLES20.glBindTexture(3553, 0);
        }
        tVar.f305996k.d(listC, i27, j17);
        if (tVar.f306000o != null) {
            Bitmap bitmapT = um0.i.f374260a.t(i27, tVar.f305986a, tVar.f305987b);
            di5.p pVar = tVar.f306000o;
            if (pVar != null) {
                pVar.invoke(bitmapT, Long.valueOf(tVar.f306001p));
            }
        }
        um0.h hVar = tVar.f305989d;
        if (hVar != null) {
            um0.i.f374260a.v(hVar.f374256a, hVar.f374257b);
        }
        tVar.f305999n = false;
        m2.j(tVar.f305988c, "renderFrame cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }

    public final void b(final di5.a call) {
        q3 q3Var;
        kotlin.jvm.internal.o.g(call, "call");
        HandlerThread handlerThread = this.f305990e;
        boolean z16 = false;
        if (handlerThread != null && handlerThread.isAlive()) {
            z16 = true;
        }
        if (!z16 || (q3Var = this.f305991f) == null) {
            return;
        }
        q3Var.post(new Runnable(call) { // from class: mn2.r

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f305984d;

            {
                kotlin.jvm.internal.o.g(call, "function");
                this.f305984d = call;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f305984d.invoke();
            }
        });
    }
}
