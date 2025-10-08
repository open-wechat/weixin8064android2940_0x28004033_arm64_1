package com.tencent.mm.plugin.finder.view;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.mm.plugin.finder.storage.c70;
import java.io.IOException;

/* loaded from: classes13.dex */
public final class ok implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qk f124749d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f124750e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f124751f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f124752g;

    public ok(qk qkVar, SurfaceTexture surfaceTexture, di5.l lVar, di5.a aVar) {
        this.f124749d = qkVar;
        this.f124750e = surfaceTexture;
        this.f124751f = lVar;
        this.f124752g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        MediaCodec mediaCodecCreateDecoderByType;
        MediaFormat mediaFormat;
        qk qkVar = this.f124749d;
        if (qkVar.f124851g != null) {
            qkVar.d();
        }
        String strConcat = "[createDecoder] before create, mime:".concat(qkVar.c());
        String str = qkVar.f124847c;
        com.tencent.mm.sdk.platformtools.m2.j(str, strConcat, null);
        try {
            mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(qkVar.c());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, String.valueOf(e16.getMessage()), null);
            if (kotlin.jvm.internal.o.b(qkVar.c(), "video/dolby-vision") && ((Boolean) ((o32.g) ((oh5.n) c70.D).getValue()).p()).booleanValue()) {
                qkVar.f124853i = "video/hevc";
                mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(qkVar.c());
            } else {
                mediaCodecCreateDecoderByType = null;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "[createDecoder] after create, mime:".concat(qkVar.c()), null);
        qkVar.f124851g = mediaCodecCreateDecoderByType;
        qkVar.f124860p = false;
        if (mediaCodecCreateDecoderByType != null) {
            SurfaceTexture surfaceTexture = this.f124750e;
            mediaCodecCreateDecoderByType.setCallback(new mk(qkVar, this.f124751f));
            try {
                mediaFormat = qkVar.f124852h;
            } catch (Exception e17) {
                MediaFormat mediaFormat2 = qkVar.f124852h;
                if (mediaFormat2 == null) {
                    kotlin.jvm.internal.o.o("mediaFormat");
                    throw null;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, mediaFormat2.toString(), null);
                com.tencent.mm.sdk.platformtools.m2.n(str, e17, "configure", new Object[0]);
            }
            if (mediaFormat == null) {
                kotlin.jvm.internal.o.o("mediaFormat");
                throw null;
            }
            mediaCodecCreateDecoderByType.configure(mediaFormat, new Surface(surfaceTexture), (MediaCrypto) null, 0);
            qkVar.f124846b.post(new nk(this.f124752g));
        }
    }
}
