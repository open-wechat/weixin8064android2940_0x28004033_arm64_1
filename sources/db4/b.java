package db4;

import aw0.b2;
import com.tencent.mm.plugin.vlog.model.w;
import com.tencent.tav.core.ExportRuntimeException;
import com.tencent.tav.decoder.AssetWriterAudioEncoder;
import com.tencent.tav.decoder.AssetWriterVideoEncoder;
import com.tencent.tav.decoder.IEncoderFactory;
import com.tencent.tav.decoder.MediaCodecAssetWriterVideoEncoder;
import com.tencent.tav.decoder.MediaCodecAudioEncoder;

/* loaded from: classes13.dex */
public final class b implements IEncoderFactory {

    /* renamed from: a, reason: collision with root package name */
    public boolean f209833a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f209834b;

    /* renamed from: c, reason: collision with root package name */
    public b2 f209835c;

    /* renamed from: d, reason: collision with root package name */
    public int f209836d;

    public b(boolean z16, boolean z17, b2 b2Var) {
        this.f209833a = z16;
        this.f209834b = z17;
        this.f209835c = b2Var;
    }

    @Override // com.tencent.tav.decoder.IEncoderFactory
    public AssetWriterAudioEncoder getAudioEncoder() {
        if (!this.f209834b) {
            try {
                return new MediaCodecAudioEncoder();
            } catch (Exception unused) {
                this.f209836d = 2;
                return new a();
            }
        }
        try {
            this.f209836d = 1;
            return new a();
        } catch (ExportRuntimeException unused2) {
            this.f209836d = 3;
            return new MediaCodecAudioEncoder();
        }
    }

    @Override // com.tencent.tav.decoder.IEncoderFactory
    public AssetWriterVideoEncoder getVideoEncoder() {
        return this.f209833a ? new w(this.f209835c) : new MediaCodecAssetWriterVideoEncoder();
    }
}
