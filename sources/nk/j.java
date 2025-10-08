package nk;

import com.tencent.mm.audio.mix.jni.AudioFFmpegDecodeJni;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public class j implements l {

    /* renamed from: a, reason: collision with root package name */
    public int f312446a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f312447b = 0;

    /* renamed from: c, reason: collision with root package name */
    public AudioFFmpegDecodeJni f312448c;

    /* renamed from: d, reason: collision with root package name */
    public String f312449d;

    /* renamed from: e, reason: collision with root package name */
    public ByteBuffer f312450e;

    @Override // nk.l
    public byte[] a(byte[] bArr) {
        int iCeil = ((int) Math.ceil(((bArr.length / 2) / 2) * (this.f312447b / this.f312446a))) * 2 * 2;
        ByteBuffer byteBuffer = this.f312450e;
        if (byteBuffer == null || byteBuffer.capacity() < iCeil) {
            this.f312450e = ByteBuffer.allocateDirect(iCeil).order(ByteOrder.LITTLE_ENDIAN);
        }
        ByteBuffer byteBufferResamplePcm = this.f312448c.resamplePcm(this.f312449d, this.f312446a, this.f312447b, bArr, bArr.length, this.f312450e);
        this.f312450e = byteBufferResamplePcm;
        if (byteBufferResamplePcm != null) {
            byte[] bArr2 = new byte[byteBufferResamplePcm.remaining()];
            byteBufferResamplePcm.get(bArr2);
            return bArr2;
        }
        int i16 = uk.b.f373543a;
        m2.e("MicroMsg.Mix.FFmpegResampleAlgorithm", "Failed to resample", null);
        return bArr;
    }

    @Override // nk.l
    public boolean b(String str, int i16, int i17, int i18, int i19) {
        Object[] objArr = {Integer.valueOf(i16), Integer.valueOf(i18)};
        int i26 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.FFmpegResampleAlgorithm", "ffmpeg resample algorithm  sSample:%d, dSample:%d", objArr);
        this.f312446a = i16;
        this.f312447b = i18;
        this.f312449d = str;
        AudioFFmpegDecodeJni audioFFmpegDecodeJni = new AudioFFmpegDecodeJni();
        this.f312448c = audioFFmpegDecodeJni;
        audioFFmpegDecodeJni.initResample(str, i16, i18, 2, 2);
        return true;
    }

    @Override // nk.l
    public boolean release() {
        this.f312448c.clearResample(this.f312449d);
        return false;
    }
}
