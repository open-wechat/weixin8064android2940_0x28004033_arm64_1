package com.tencent.mm.zoomimage.subsampling.internal;

import android.graphics.BitmapRegionDecoder;
import android.os.Build;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes7.dex */
public final class d implements va5.h {

    /* renamed from: d */
    public final va5.k f201551d;

    /* renamed from: e */
    public final va5.f f201552e;

    /* renamed from: f */
    public final oh5.g f201553f;

    /* renamed from: g */
    public BufferedInputStream f201554g;

    /* renamed from: h */
    public BitmapRegionDecoder f201555h;

    /* renamed from: i */
    public final oh5.g f201556i;

    public d(va5.k subsamplingImage, va5.f imageSource, va5.c cVar) {
        kotlin.jvm.internal.o.g(subsamplingImage, "subsamplingImage");
        kotlin.jvm.internal.o.g(imageSource, "imageSource");
        this.f201551d = subsamplingImage;
        this.f201552e = imageSource;
        this.f201553f = oh5.h.a(new b(this));
        this.f201556i = oh5.h.a(new c(cVar, this));
    }

    public void a() throws Throwable {
        Object objM311constructorimpl;
        BitmapRegionDecoder bitmapRegionDecoderNewInstance;
        if (this.f201554g == null || this.f201555h == null) {
            z7 z7VarA = z7.a(((va5.b) this.f201552e).f380699a);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            InputStream inputStreamE = w6.E(z7VarA, a3.f199467a.o(z7VarA, null));
            kotlin.jvm.internal.o.f(inputStreamE, "openRead(...)");
            BufferedInputStream bufferedInputStream = inputStreamE instanceof BufferedInputStream ? (BufferedInputStream) inputStreamE : new BufferedInputStream(inputStreamE, 8192);
            this.f201554g = bufferedInputStream;
            try {
                Result.Companion companion = Result.INSTANCE;
                if (Build.VERSION.SDK_INT >= 31) {
                    bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(bufferedInputStream);
                    kotlin.jvm.internal.o.d(bitmapRegionDecoderNewInstance);
                } else {
                    bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance((InputStream) bufferedInputStream, false);
                    kotlin.jvm.internal.o.d(bitmapRegionDecoderNewInstance);
                }
                objM311constructorimpl = Result.m311constructorimpl(bitmapRegionDecoderNewInstance);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (!Result.m317isFailureimpl(objM311constructorimpl)) {
                ResultKt.throwOnFailure(objM311constructorimpl);
                this.f201555h = (BitmapRegionDecoder) objM311constructorimpl;
                return;
            }
            try {
                bufferedInputStream.close();
            } catch (RuntimeException e16) {
                throw e16;
            } catch (Exception unused) {
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            kotlin.jvm.internal.o.d(thM314exceptionOrNullimpl);
            throw thM314exceptionOrNullimpl;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        BitmapRegionDecoder bitmapRegionDecoder = this.f201555h;
        if (bitmapRegionDecoder != null) {
            bitmapRegionDecoder.recycle();
        }
        BufferedInputStream bufferedInputStream = this.f201554g;
        if (bufferedInputStream != null) {
            try {
                bufferedInputStream.close();
            } catch (RuntimeException e16) {
                throw e16;
            } catch (Exception unused) {
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f201551d, dVar.f201551d) && kotlin.jvm.internal.o.b(this.f201552e, dVar.f201552e);
    }

    public int hashCode() {
        return (this.f201551d.hashCode() * 31) + this.f201552e.hashCode();
    }

    public String toString() {
        return "AndroidRegionDecoder(subsamplingImage=" + this.f201551d + ", imageSource=" + this.f201552e + ')';
    }
}
