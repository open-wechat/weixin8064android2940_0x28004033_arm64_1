package c85;

import a85.o;
import a85.v;
import android.media.MediaFormat;
import android.os.Handler;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tav.decoder.EncoderWriter;

/* loaded from: classes13.dex */
public final class b implements o {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f20906a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f20907b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f20908c;

    /* renamed from: d, reason: collision with root package name */
    public final String f20909d;

    public b(boolean z16, Handler codecHandler, di5.a qosGetter) {
        kotlin.jvm.internal.o.g(codecHandler, "codecHandler");
        kotlin.jvm.internal.o.g(qosGetter, "qosGetter");
        this.f20906a = z16;
        this.f20907b = codecHandler;
        this.f20908c = qosGetter;
        this.f20909d = z16 ? "video/hevc" : "video/avc";
    }

    @Override // a85.o
    public a85.a a(boolean z16) {
        v vVar = (v) this.f20908c.invoke();
        String str = this.f20909d;
        if (vVar == null) {
            n85.c.f309425a.e("MicroMsg.HW.ILinkVoIPEncodeConfigProviderImpl", "getCodecConfig: get qos params null", new Object[0]);
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, 0, 0);
            kotlin.jvm.internal.o.f(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
            return new a85.a(true, str, mediaFormatCreateVideoFormat);
        }
        n85.c.f309425a.i("MicroMsg.HW.ILinkVoIPEncodeConfigProviderImpl", "getCodecConfig: qos " + vVar, new Object[0]);
        int i16 = vVar.f1630a;
        MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat(str, i16, vVar.f1631b);
        kotlin.jvm.internal.o.f(mediaFormatCreateVideoFormat2, "createVideoFormat(...)");
        mediaFormatCreateVideoFormat2.setInteger("color-format", EncoderWriter.OUTPUT_VIDEO_COLOR_FORMAT);
        mediaFormatCreateVideoFormat2.setInteger("stride", i16);
        boolean z17 = this.f20906a;
        short s16 = vVar.f1632c;
        if (z16 || z17) {
            mediaFormatCreateVideoFormat2.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, s16 * 1000);
        } else {
            mediaFormatCreateVideoFormat2.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, s16 * 1200);
        }
        mediaFormatCreateVideoFormat2.setInteger("frame-rate", vVar.f1633d);
        mediaFormatCreateVideoFormat2.setInteger("i-frame-interval", 160);
        mediaFormatCreateVideoFormat2.setInteger("video-qp-i-min", 22);
        if (!z17) {
            mediaFormatCreateVideoFormat2.setInteger(Scopes.PROFILE, z16 ? 8 : 1);
            mediaFormatCreateVideoFormat2.setInteger(oa.b.LEVEL, 256);
        }
        mediaFormatCreateVideoFormat2.setInteger("bitrate-mode", 2);
        return new a85.a(true, str, mediaFormatCreateVideoFormat2);
    }

    @Override // a85.o
    public Handler b() {
        return this.f20907b;
    }

    @Override // a85.o
    public int c() {
        return 1;
    }
}
