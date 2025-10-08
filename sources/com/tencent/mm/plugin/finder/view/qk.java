package com.tencent.mm.plugin.finder.view;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.HandlerThread;
import android.view.TextureView;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes13.dex */
public final class qk {

    /* renamed from: a, reason: collision with root package name */
    public final String f124845a;

    /* renamed from: b, reason: collision with root package name */
    public final TextureView f124846b;

    /* renamed from: c, reason: collision with root package name */
    public final String f124847c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f124848d;

    /* renamed from: e, reason: collision with root package name */
    public fo.c f124849e;

    /* renamed from: f, reason: collision with root package name */
    public fo.c f124850f;

    /* renamed from: g, reason: collision with root package name */
    public MediaCodec f124851g;

    /* renamed from: h, reason: collision with root package name */
    public MediaFormat f124852h;

    /* renamed from: i, reason: collision with root package name */
    public String f124853i;

    /* renamed from: j, reason: collision with root package name */
    public HandlerThread f124854j;

    /* renamed from: k, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.q3 f124855k;

    /* renamed from: l, reason: collision with root package name */
    public long f124856l;

    /* renamed from: m, reason: collision with root package name */
    public long f124857m;

    /* renamed from: n, reason: collision with root package name */
    public long f124858n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f124859o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f124860p;

    /* renamed from: q, reason: collision with root package name */
    public di5.a f124861q;

    public qk(String path, TextureView textureView) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(textureView, "textureView");
        this.f124845a = path;
        this.f124846b = textureView;
        this.f124847c = "Finder.FinderVideoFrameSeeker";
        this.f124848d = new Object();
        this.f124856l = -1L;
        this.f124857m = -1L;
        this.f124858n = -1L;
    }

    public final fo.c a() {
        fo.c cVar = this.f124849e;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.o.o("extractor");
        throw null;
    }

    public final fo.c b() {
        fo.c cVar = this.f124850f;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.o.o("frameFlagExtractor");
        throw null;
    }

    public final String c() {
        String str = this.f124853i;
        if (str != null) {
            return str;
        }
        kotlin.jvm.internal.o.o("mime");
        throw null;
    }

    public final void d() {
        MediaCodec mediaCodec = this.f124851g;
        if (mediaCodec != null) {
            mediaCodec.stop();
        }
        MediaCodec mediaCodec2 = this.f124851g;
        if (mediaCodec2 != null) {
            mediaCodec2.release();
        }
        this.f124851g = null;
        this.f124860p = false;
        synchronized (this.f124848d) {
            this.f124848d.notify();
        }
    }

    public final void e(di5.a onTextureReady, di5.a onTextureDestroy, di5.l onSeekFrame) throws IOException {
        kotlin.jvm.internal.o.g(onTextureReady, "onTextureReady");
        kotlin.jvm.internal.o.g(onTextureDestroy, "onTextureDestroy");
        kotlin.jvm.internal.o.g(onSeekFrame, "onSeekFrame");
        String str = "FinderVideoFrameSeeker_renderThread" + hashCode();
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(str, -2);
        this.f124854j = handlerThreadA;
        handlerThreadA.start();
        HandlerThread handlerThread = this.f124854j;
        if (handlerThread == null) {
            kotlin.jvm.internal.o.o("ht");
            throw null;
        }
        this.f124855k = new com.tencent.mm.sdk.platformtools.q3(handlerThread.getLooper());
        this.f124849e = new fo.c();
        this.f124850f = new fo.c();
        String str2 = this.f124845a;
        RandomAccessFile randomAccessFileC = com.tencent.mm.vfs.w6.C(str2, false);
        FileDescriptor fd6 = randomAccessFileC.getFD();
        if (vn.v1.f384936d.f384882a == 1) {
            a().j(fd6, 0L, com.tencent.mm.vfs.w6.l(str2));
            b().j(fd6, 0L, com.tencent.mm.vfs.w6.l(str2));
        } else {
            a().f232252a.setDataSource(fd6);
            b().f232252a.setDataSource(fd6);
        }
        randomAccessFileC.close();
        int iD = a().d();
        int i17 = 0;
        while (true) {
            if (i17 >= iD) {
                break;
            }
            MediaFormat mediaFormatE = a().e(i17);
            kotlin.jvm.internal.o.f(mediaFormatE, "getTrackFormat(...)");
            this.f124852h = mediaFormatE;
            String string = mediaFormatE.getString("mime");
            kotlin.jvm.internal.o.d(string);
            this.f124853i = string;
            if (wk5.i0.w(c(), "video/", false)) {
                a().i(i17);
                b().i(i17);
                break;
            }
            i17++;
        }
        this.f124861q = onTextureDestroy;
        this.f124846b.setSurfaceTextureListener(new pk(this, onSeekFrame, onTextureReady));
    }
}
