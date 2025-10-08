package o65;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import com.tencent.mm.xeffect.VLogDirector;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.tav.coremedia.TextureInfo;
import com.tencent.tav.decoder.RenderContext;
import com.tencent.tavkit.ciimage.CIContext;
import com.tencent.tavkit.ciimage.TAVGLUtils;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public abstract class w {

    /* renamed from: c */
    public int f316958c;

    /* renamed from: d */
    public int f316959d;

    /* renamed from: e */
    public boolean f316960e;

    /* renamed from: f */
    public RenderContext f316961f;

    /* renamed from: g */
    public Surface f316962g;

    /* renamed from: h */
    public y f316963h;

    /* renamed from: i */
    public TextureInfo f316964i;

    /* renamed from: j */
    public volatile boolean f316965j;

    /* renamed from: k */
    public volatile boolean f316966k;

    /* renamed from: l */
    public Handler f316967l;

    /* renamed from: m */
    public HandlerThread f316968m;

    /* renamed from: o */
    public volatile boolean f316970o;

    /* renamed from: p */
    public di5.l f316971p;

    /* renamed from: q */
    public di5.l f316972q;

    /* renamed from: s */
    public long f316974s;

    /* renamed from: a */
    public final VLogDirector f316956a = new VLogDirector();

    /* renamed from: b */
    public EffectManager f316957b = new EffectManager();

    /* renamed from: n */
    public final ArrayList f316969n = new ArrayList();

    /* renamed from: r */
    public final x f316973r = new x();

    public abstract List a(long j16);

    public void b() {
        r65.b.e(c(), "destroyEGL", new Object[0]);
        this.f316966k = true;
        synchronized (this.f316969n) {
            this.f316969n.clear();
        }
        this.f316965j = false;
        Handler handler = this.f316967l;
        HandlerThread handlerThread = this.f316968m;
        this.f316968m = null;
        this.f316967l = null;
        if (handler != null) {
            handler.post(new q(this, handlerThread));
        }
    }

    public abstract String c();

    public void d() {
        r65.b.c(c(), "initEGL", new Object[0]);
        this.f316966k = false;
        x xVar = this.f316973r;
        xVar.getClass();
        xVar.f316978c = System.currentTimeMillis();
        HandlerThread handlerThread = new HandlerThread("EffectRenderView_EGLRenderThread");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f316967l = handler;
        this.f316968m = handlerThread;
        handler.post(new r(this));
    }

    public final void e(di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (this.f316967l != null) {
            HandlerThread handlerThread = this.f316968m;
            boolean z16 = false;
            if (handlerThread != null && handlerThread.isAlive()) {
                z16 = true;
            }
            if (z16 && !this.f316966k && this.f316965j) {
                Handler handler = this.f316967l;
                if (handler != null) {
                    handler.post(new u(callback));
                    return;
                }
                return;
            }
        }
        synchronized (this.f316969n) {
            this.f316969n.add(callback);
        }
    }

    public final void f() {
        r65.b.c(c(), "release", new Object[0]);
        this.f316957b.k();
        this.f316957b = new EffectManager();
    }

    public void g(long j16) {
        int i16;
        TextureInfo textureInfo;
        x xVar = this.f316973r;
        xVar.getClass();
        xVar.f316980e = System.currentTimeMillis();
        int i17 = this.f316958c;
        if (i17 <= 0 || (i16 = this.f316959d) <= 0) {
            r65.b.f(c(), "render with size error " + this.f316958c + ", " + this.f316959d, new Object[0]);
            this.f316973r.f316983h = true;
            return;
        }
        GLES20.glViewport(0, 0, i17, i16);
        this.f316956a.g(0, 0, this.f316958c, this.f316959d);
        VLogDirector vLogDirector = this.f316956a;
        int i18 = this.f316958c;
        int i19 = this.f316959d;
        vLogDirector.f201421c = i18;
        vLogDirector.f201422d = i19;
        vLogDirector.g(0, 0, i18, i19);
        if (this.f316960e || this.f316964i == null) {
            TextureInfo textureInfo2 = this.f316964i;
            if (textureInfo2 != null) {
                textureInfo2.release();
            }
            TextureInfo textureInfoNewTextureInfo = CIContext.newTextureInfo(this.f316958c, this.f316959d);
            this.f316964i = textureInfoNewTextureInfo;
            if (textureInfoNewTextureInfo != null) {
                GLES20.glBindTexture(3553, textureInfoNewTextureInfo.textureID);
                GLES20.glTexImage2D(3553, 0, NativeBitmapStruct.GLFormat.GL_RGBA, textureInfoNewTextureInfo.width, textureInfoNewTextureInfo.height, 0, NativeBitmapStruct.GLFormat.GL_RGBA, NativeBitmapStruct.GLType.GL_UNSIGNED_BYTE, null);
                GLES20.glBindTexture(3553, 0);
            }
            this.f316960e = false;
        }
        TextureInfo textureInfo3 = this.f316964i;
        int i26 = textureInfo3 != null ? textureInfo3.textureID : 0;
        if (i26 <= 0) {
            this.f316973r.f316985j = true;
            return;
        }
        List listA = a(j16);
        if (listA.isEmpty()) {
            this.f316973r.f316984i = true;
            return;
        }
        this.f316956a.d(listA, i26, j16);
        if (this.f316970o) {
            try {
                Bitmap bitmapSaveBitmap = TAVGLUtils.saveBitmap(this.f316964i);
                di5.l lVar = this.f316971p;
                if (lVar != null) {
                    lVar.invoke(bitmapSaveBitmap);
                }
            } catch (OutOfMemoryError e16) {
                r65.b.b(c(), "saveBitmap error: " + e16, new Object[0]);
                di5.l lVar2 = this.f316971p;
                if (lVar2 != null) {
                    lVar2.invoke(null);
                }
            }
            this.f316970o = false;
            this.f316971p = null;
        } else {
            y yVar = this.f316963h;
            if (yVar != null && (textureInfo = this.f316964i) != null && textureInfo.textureID > 0) {
                GLES20.glUseProgram(yVar.f316988c);
                RenderContext.checkEglError("glUseProgram");
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(textureInfo.textureType, textureInfo.textureID);
                GLES20.glUniform1i(yVar.f316991f, 0);
                yVar.f316987b.position(0);
                GLES20.glVertexAttribPointer(yVar.f316989d, 2, 5126, false, 0, (Buffer) yVar.f316987b);
                GLES20.glEnableVertexAttribArray(yVar.f316989d);
                yVar.f316986a.position(0);
                GLES20.glVertexAttribPointer(yVar.f316990e, 2, 5126, false, 0, (Buffer) yVar.f316986a);
                GLES20.glEnableVertexAttribArray(yVar.f316990e);
                GLES20.glDrawArrays(5, 0, 4);
                GLES20.glBindTexture(textureInfo.textureType, 0);
                GLES20.glDisableVertexAttribArray(yVar.f316989d);
                GLES20.glDisableVertexAttribArray(yVar.f316990e);
            }
            RenderContext renderContext = this.f316961f;
            if (renderContext != null) {
                renderContext.swapBuffers();
            }
        }
        di5.l lVar3 = this.f316972q;
        if (lVar3 != null) {
            lVar3.invoke(Long.valueOf(j16));
        }
        this.f316974s = j16;
        x xVar2 = this.f316973r;
        xVar2.f316982g++;
        xVar2.f316981f += System.currentTimeMillis() - xVar2.f316980e;
    }

    public final void h(di5.l callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f316970o = true;
        this.f316971p = callback;
        e(new s(this));
    }

    public final void i(int i16, int i17) {
        if (i16 != this.f316958c || i17 != this.f316959d) {
            this.f316960e = true;
        }
        this.f316958c = i16;
        this.f316959d = i17;
    }
}
