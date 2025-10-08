package o8;

import android.media.MediaCodec;
import com.google.android.exoplayer2.Format;
import j9.d0;

/* loaded from: classes13.dex */
public class b extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public final String f317261d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f317262e;

    /* renamed from: f, reason: collision with root package name */
    public final String f317263f;

    /* renamed from: g, reason: collision with root package name */
    public final String f317264g;

    public b(Format format, Throwable th6, boolean z16, int i16) {
        super("Decoder init failed: [" + i16 + "], " + format, th6);
        this.f317261d = format.f25709i;
        this.f317262e = z16;
        this.f317263f = null;
        this.f317264g = "com.google.android.exoplayer.MediaCodecTrackRenderer_" + (i16 < 0 ? "neg_" : "") + Math.abs(i16);
    }

    public b(Format format, Throwable th6, boolean z16, String str) {
        super("Decoder init failed: " + str + ", " + format, th6);
        this.f317261d = format.f25709i;
        this.f317262e = z16;
        this.f317263f = str;
        String diagnosticInfo = null;
        if (d0.f278579a >= 21 && (th6 instanceof MediaCodec.CodecException)) {
            diagnosticInfo = ((MediaCodec.CodecException) th6).getDiagnosticInfo();
        }
        this.f317264g = diagnosticInfo;
    }
}
