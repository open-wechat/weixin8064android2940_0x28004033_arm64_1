package f95;

import android.media.MediaFormat;
import android.os.Handler;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.decoder.EncoderWriter;
import d95.n;
import d95.u;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b implements n {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f227556a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f227557b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f227558c;

    /* renamed from: d, reason: collision with root package name */
    public final String f227559d;

    public b(boolean z16, Handler codecHandler, di5.a qosGetter) {
        o.g(codecHandler, "codecHandler");
        o.g(qosGetter, "qosGetter");
        this.f227556a = z16;
        this.f227557b = codecHandler;
        this.f227558c = qosGetter;
        this.f227559d = z16 ? "video/hevc" : "video/avc";
    }

    @Override // d95.n
    public d95.a a(boolean z16) {
        u uVar = (u) this.f227558c.invoke();
        String str = this.f227559d;
        if (uVar == null) {
            m2.e("MicroMsg.HW.ILinkVoIPEncodeConfigProviderImpl", "getCodecConfig: get qos params null", null);
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, 0, 0);
            o.f(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
            return new d95.a(true, str, mediaFormatCreateVideoFormat);
        }
        m2.j("MicroMsg.HW.ILinkVoIPEncodeConfigProviderImpl", "getCodecConfig: qos " + uVar, null);
        int i16 = uVar.f209347a;
        MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat(str, i16, uVar.f209348b);
        o.f(mediaFormatCreateVideoFormat2, "createVideoFormat(...)");
        mediaFormatCreateVideoFormat2.setInteger("color-format", EncoderWriter.OUTPUT_VIDEO_COLOR_FORMAT);
        mediaFormatCreateVideoFormat2.setInteger("stride", i16);
        boolean z17 = this.f227556a;
        short s16 = uVar.f209349c;
        if (z16 || z17) {
            mediaFormatCreateVideoFormat2.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, s16 * 1000);
        } else {
            mediaFormatCreateVideoFormat2.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, s16 * 1200);
        }
        mediaFormatCreateVideoFormat2.setInteger("frame-rate", uVar.f209350d);
        mediaFormatCreateVideoFormat2.setInteger("i-frame-interval", 160);
        if (!z17) {
            mediaFormatCreateVideoFormat2.setInteger(Scopes.PROFILE, z16 ? 8 : 1);
            mediaFormatCreateVideoFormat2.setInteger(oa.b.LEVEL, 256);
        }
        mediaFormatCreateVideoFormat2.setInteger("bitrate-mode", 2);
        return new d95.a(true, str, mediaFormatCreateVideoFormat2);
    }

    @Override // d95.n
    public Handler b() {
        return this.f227557b;
    }

    @Override // d95.n
    public int c() {
        return 1;
    }
}
