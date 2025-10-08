package cb4;

import com.tencent.tav.codec.DefaultDecoderFactory;
import com.tencent.tav.codec.IDecoderFactory;
import com.tencent.tav.codec.IMediaCodec;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes13.dex */
public final class e implements IDecoderFactory {

    /* renamed from: a, reason: collision with root package name */
    public boolean f21826a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f21827b;

    /* renamed from: c, reason: collision with root package name */
    public final DefaultDecoderFactory f21828c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f21829d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f21830e;

    /* renamed from: f, reason: collision with root package name */
    public int f21831f;

    /* renamed from: g, reason: collision with root package name */
    public int f21832g;

    public e(boolean z16, boolean z17, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? false : z17;
        this.f21826a = z16;
        this.f21827b = z17;
        this.f21828c = new DefaultDecoderFactory();
        this.f21829d = true;
        this.f21830e = true;
    }

    @Override // com.tencent.tav.codec.IDecoderFactory
    public IMediaCodec createAudioDecoder(String mime, String scene) throws Exception {
        o.g(mime, "mime");
        o.g(scene, "scene");
        if (this.f21829d && i0.w(mime, "audio/pcm", false)) {
            this.f21831f = 3;
            return new a();
        }
        if (this.f21827b) {
            this.f21831f = 1;
            return new a();
        }
        try {
            IMediaCodec iMediaCodecCreateAudioDecoder = this.f21828c.createAudioDecoder(mime, scene);
            o.f(iMediaCodecCreateAudioDecoder, "createAudioDecoder(...)");
            return iMediaCodecCreateAudioDecoder;
        } catch (Exception e16) {
            if (!this.f21830e) {
                throw e16;
            }
            this.f21831f = 2;
            return new a();
        }
    }

    @Override // com.tencent.tav.codec.IDecoderFactory
    public IMediaCodec createVideoDecoder(String mime) throws Exception {
        o.g(mime, "mime");
        if (this.f21826a) {
            this.f21832g = 1;
            return new l();
        }
        try {
            IMediaCodec iMediaCodecCreateVideoDecoder = this.f21828c.createVideoDecoder(mime);
            o.f(iMediaCodecCreateVideoDecoder, "createVideoDecoder(...)");
            return iMediaCodecCreateVideoDecoder;
        } catch (Exception e16) {
            if (!this.f21830e) {
                throw e16;
            }
            this.f21832g = 2;
            return new l();
        }
    }
}
