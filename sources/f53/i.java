package f53;

import bv4.n0;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import ho4.j0;
import ho4.k0;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes3.dex */
public final class i implements a {

    /* renamed from: a, reason: collision with root package name */
    public final String f225999a;

    /* renamed from: b, reason: collision with root package name */
    public final ThumbPlayerViewContainer f226000b;

    /* renamed from: c, reason: collision with root package name */
    public d f226001c;

    /* renamed from: d, reason: collision with root package name */
    public e53.a f226002d;

    /* renamed from: e, reason: collision with root package name */
    public int f226003e;

    public i(String holderLabel, ThumbPlayerViewContainer videoView) {
        o.g(holderLabel, "holderLabel");
        o.g(videoView, "videoView");
        this.f225999a = holderLabel;
        this.f226000b = videoView;
        c cVar = c.f225988d;
    }

    public l a() {
        ThumbPlayerViewContainer thumbPlayerViewContainer = this.f226000b;
        return new l(Integer.valueOf(thumbPlayerViewContainer.getCurrentPosition()), Integer.valueOf(thumbPlayerViewContainer.getDuration()));
    }

    public final void b(String str, Object... objArr) {
        m2.j("MediaGallery.TPVideoStateController", str + ("{holder@" + this.f225999a + '}'), Arrays.copyOf(objArr, objArr.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(d53.c r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto Lb
            java.lang.String r7 = "setDataSource return, disposal"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r6.b(r7, r0)
            return
        Lb:
            e53.a r1 = r6.f226002d
            com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer r2 = r6.f226000b
            if (r1 == 0) goto L50
            java.lang.String r1 = "videoView"
            kotlin.jvm.internal.o.g(r2, r1)
            r1 = 24
            boolean r1 = eo.h.c(r1)
            r3 = 1
            if (r1 == 0) goto L36
            java.lang.Class<iw1.e0> r1 = iw1.e0.class
            bv4.m r1 = bv4.n0.c(r1)
            iw1.e0 r1 = (iw1.e0) r1
            iw1.d0 r4 = iw1.d0.clicfg_c2c_video_dolby_play_enable
            v55.y r5 = v55.y.RepairerConfig_Media_PlayDolbyVideo_Int
            oy1.e r1 = (oy1.e) r1
            int r1 = r1.ya(r4, r5, r3)
            if (r1 != r3) goto L36
            r1 = r3
            goto L37
        L36:
            r1 = r0
        L37:
            r2.setDolbyEnable(r1)
            r1 = 23
            boolean r1 = eo.h.a(r1)
            if (r1 == 0) goto L45
            r2.setAutoFixRotation(r3)
        L45:
            boolean r1 = r7.f208202e
            if (r1 == 0) goto L4d
            r2.h()
            goto L50
        L4d:
            r2.i()
        L50:
            f53.c r1 = f53.c.f225988d
            r6.g(r1)
            java.lang.String r1 = r2.getF164603m()
            java.lang.String r7 = r7.f208200c
            boolean r1 = kotlin.jvm.internal.o.b(r1, r7)
            if (r1 == 0) goto L81
            boolean r1 = r2.isInitialized()
            if (r1 == 0) goto L81
            boolean r1 = r2.e()
            if (r1 == 0) goto L81
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "setDataSource return, same ready path: "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r6.b(r7, r0)
            return
        L81:
            r2.stop()
            r2.setVideoPath(r7)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "setDataSource set new path: "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r6.b(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f53.i.c(d53.c):void");
    }

    public void d() {
        ThumbPlayerViewContainer thumbPlayerViewContainer = this.f226000b;
        if (thumbPlayerViewContainer.isPlaying()) {
            b("tryPause, set currPlayTimeMs:" + this.f226003e, new Object[0]);
            this.f226003e = thumbPlayerViewContainer.getCurrentPosition();
            thumbPlayerViewContainer.pause();
            g(c.f225991g);
        }
    }

    public void e() {
        f fVar = new f(this);
        ThumbPlayerViewContainer videoView = this.f226000b;
        videoView.setOneTimeVideoTextureUpdateCallback(fVar);
        boolean z16 = false;
        if (!videoView.isInitialized() || !videoView.e()) {
            b("tryStart, wait video", new Object[0]);
            videoView.setVideoCallback(new h(this));
            return;
        }
        b("tryStart, video is ready", new Object[0]);
        videoView.setVideoCallback(new g(this));
        videoView.f(this.f226003e);
        e53.a aVar = this.f226002d;
        if (aVar != null) {
            y15.d dVar = (y15.d) aVar;
            o.g(videoView, "videoView");
            j0 j0Var = dVar.f428749a;
            if (j0Var != null) {
                ((k0) n0.c(k0.class)).nh(j0Var);
            }
            if (!videoView.getF164616z()) {
                j0 j0VarIg = ((k0) n0.c(k0.class)).ig(ho4.i.f263799c, new y15.a(new WeakReference(videoView)));
                dVar.f428749a = j0VarIg;
                if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
                    z16 = true;
                }
                videoView.setMute(true ^ z16);
            }
        }
        videoView.start();
        g(c.f225989e);
    }

    public void f() {
        this.f226003e = 0;
        ThumbPlayerViewContainer videoView = this.f226000b;
        videoView.stop();
        e53.a aVar = this.f226002d;
        if (aVar != null) {
            y15.d dVar = (y15.d) aVar;
            o.g(videoView, "videoView");
            j0 j0Var = dVar.f428749a;
            if (j0Var != null) {
                ((k0) n0.c(k0.class)).nh(j0Var);
            }
            dVar.f428749a = null;
        }
        g(c.f225992h);
    }

    public final void g(c cVar) {
        b("notify uiListener, onStateChanged:" + cVar.name(), new Object[0]);
        d dVar = this.f226001c;
        if (dVar != null) {
            dVar.z(cVar);
        }
    }
}
