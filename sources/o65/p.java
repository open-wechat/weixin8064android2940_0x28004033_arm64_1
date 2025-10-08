package o65;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import com.tencent.tav.decoder.RenderContext;

/* loaded from: classes13.dex */
public final class p extends w {
    public e A;

    /* renamed from: v */
    public SurfaceTexture f316942v;

    /* renamed from: w */
    public volatile boolean f316943w;

    /* renamed from: x */
    public long f316944x;

    /* renamed from: z */
    public boolean f316946z;

    /* renamed from: t */
    public final String f316940t = "EffectRenderController@" + hashCode();

    /* renamed from: u */
    public final f f316941u = new f(0, false, 0, 0, 0, 31, null);

    /* renamed from: y */
    public int f316945y = 1;

    public static final void j(final p pVar) {
        int i16;
        StringBuilder sb6 = new StringBuilder("createExternInputTexture, size:[");
        f fVar = pVar.f316941u;
        sb6.append(fVar.f316916c);
        sb6.append(", ");
        sb6.append(fVar.f316917d);
        sb6.append(']');
        String str = pVar.f316940t;
        r65.b.c(str, sb6.toString(), new Object[0]);
        int iCreateTexture = RenderContext.createTexture(36197);
        fVar.f316914a = iCreateTexture;
        fVar.f316915b = true;
        pVar.f316946z = false;
        SurfaceTexture surfaceTexture = new SurfaceTexture(iCreateTexture);
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: o65.g
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                p pVar2 = this.f316921d;
                String str2 = pVar2.f316940t;
                if (surfaceTexture2 != null) {
                    try {
                        surfaceTexture2.updateTexImage();
                    } catch (Exception unused) {
                        r65.b.b(str2, "updateTexImage error", new Object[0]);
                    }
                }
                if (!pVar2.f316946z) {
                    r65.b.c(str2, "onExternTextureInputUpdate", new Object[0]);
                    pVar2.f316946z = true;
                }
                pVar2.f316944x = (surfaceTexture2 != null ? surfaceTexture2.getTimestamp() : 0L) / 1000000;
                pVar2.e(new l(pVar2));
            }
        });
        int i17 = fVar.f316916c;
        if (i17 > 0 && (i16 = fVar.f316917d) > 0) {
            try {
                surfaceTexture.setDefaultBufferSize(i17, i16);
            } catch (Exception e16) {
                r65.b.d(str, e16, "setDefaultBufferSize error:" + e16.getMessage(), new Object[0]);
            }
        }
        pVar.f316942v = surfaceTexture;
        r65.d.b(new h(pVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x002a  */
    @Override // o65.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List a(long r11) {
        /*
            r10 = this;
            o65.f r11 = r10.f316941u
            int r1 = r11.f316914a
            r12 = 0
            if (r1 <= 0) goto L54
            int r2 = r11.f316916c
            if (r2 <= 0) goto L54
            int r3 = r11.f316917d
            if (r3 > 0) goto L10
            goto L54
        L10:
            int r0 = r11.f316918e
            r6 = 3
            r7 = 2
            r8 = 1
            if (r0 == 0) goto L2a
            r4 = 90
            if (r0 == r4) goto L28
            r4 = 180(0xb4, float:2.52E-43)
            if (r0 == r4) goto L26
            r4 = 270(0x10e, float:3.78E-43)
            if (r0 == r4) goto L24
            goto L2a
        L24:
            r5 = r6
            goto L2b
        L26:
            r5 = r7
            goto L2b
        L28:
            r5 = r8
            goto L2b
        L2a:
            r5 = r12
        L2b:
            qa5.f r9 = new qa5.f
            boolean r4 = r11.f316915b
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            com.tencent.mm.xeffect.LayoutInfo r11 = r9.f334109i
            int r0 = r10.f316958c
            int r0 = r0 / r7
            r11.f201415b = r0
            int r0 = r10.f316959d
            int r0 = r0 / r7
            r11.f201416c = r0
            int r0 = r10.f316945y
            if (r0 == r7) goto L47
            if (r0 == r6) goto L48
            r6 = r8
            goto L48
        L47:
            r6 = 4
        L48:
            r11.f201418e = r6
            if (r0 == r8) goto L4d
            r12 = r8
        L4d:
            r9.f334106f = r12
            java.util.List r11 = ph5.b0.c(r9)
            return r11
        L54:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "error externInput id:"
            r0.<init>(r1)
            int r1 = r11.f316914a
            r0.append(r1)
            java.lang.String r1 = " width:"
            r0.append(r1)
            int r1 = r11.f316916c
            r0.append(r1)
            java.lang.String r1 = " height:"
            r0.append(r1)
            int r11 = r11.f316917d
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            java.lang.Object[] r12 = new java.lang.Object[r12]
            java.lang.String r0 = r10.f316940t
            r65.b.f(r0, r11, r12)
            ph5.p0 r11 = ph5.p0.f327427d
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: o65.p.a(long):java.util.List");
    }

    @Override // o65.w
    public void b() {
        e(new i(this));
        super.b();
        r65.d.b(new j(this));
    }

    @Override // o65.w
    public String c() {
        return this.f316940t;
    }

    @Override // o65.w
    public void d() {
        super.d();
        e(new k(this));
    }

    @Override // o65.w
    public void g(long j16) {
        super.g(j16);
        if (this.f316958c > 0 && this.f316959d > 0) {
            r65.d.b(new m(this));
            return;
        }
        r65.b.f(this.f316940t, "render with size error " + this.f316958c + ", " + this.f316959d, new Object[0]);
    }

    public final void k(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        String str = this.f316940t;
        r65.b.c(str, "setInputBitmap: " + bitmap + ", size:[" + bitmap.getWidth() + ',' + bitmap.getHeight() + ']', new Object[0]);
        if (this.f316941u.f316914a > 0) {
            r65.b.c(str, "already set a inputTexture, will override the old one", new Object[0]);
            SurfaceTexture surfaceTexture = this.f316942v;
            if (surfaceTexture != null) {
                surfaceTexture.setOnFrameAvailableListener(null);
            }
        }
        this.f316944x = 0L;
        e(new n(this, bitmap));
    }

    public final void l(int i16, int i17, int i18) {
        String str = this.f316940t;
        r65.b.c(str, "setInputContentInfo, size:[" + i16 + ',' + i17 + "], rotate:" + i18, new Object[0]);
        f fVar = this.f316941u;
        fVar.f316916c = i16;
        fVar.f316917d = i17;
        fVar.f316918e = i18;
        try {
            SurfaceTexture surfaceTexture = this.f316942v;
            if (surfaceTexture != null) {
                surfaceTexture.setDefaultBufferSize(i16, i17);
            }
        } catch (Exception e16) {
            r65.b.d(str, e16, "setDefaultBufferSize error:" + e16.getMessage(), new Object[0]);
        }
    }

    public final void m(e eVar) {
        this.A = eVar;
        this.f316943w = true;
        if (!this.f316965j || this.f316941u.f316914a > 0) {
            return;
        }
        e(new o(this));
    }
}
