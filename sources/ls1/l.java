package ls1;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.util.Properties;

/* loaded from: classes9.dex */
public class l {

    /* renamed from: c, reason: collision with root package name */
    public static final yj.p f300232c = new yj.p(38650);

    /* renamed from: a, reason: collision with root package name */
    public final Properties f300233a = new Properties();

    /* renamed from: b, reason: collision with root package name */
    public byte[] f300234b;

    public void a(byte[] bArr) throws IOException {
        if (bArr == null) {
            m2.s("MicroMsg.Channel.GameComment", "decode, data is null", null);
            return;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        yj.p pVar = f300232c;
        byte[] bArr2 = new byte[2];
        byteBufferWrap.get(bArr2);
        if (!pVar.equals(new yj.p(bArr2))) {
            m2.e("MicroMsg.Channel.GameComment", "decode, unknow protocol", null);
        }
        if (bArr.length - 2 <= 2) {
            m2.e("MicroMsg.Channel.GameComment", "decode, data.length - headLength <= 2", null);
            return;
        }
        byte[] bArr3 = new byte[2];
        byteBufferWrap.get(bArr3);
        int i16 = ((bArr3[1] << 8) & 65280) + (bArr3[0] & 255);
        if ((bArr.length - 2) - 2 < i16) {
            m2.e("MicroMsg.Channel.GameComment", "decode, cooment content is empty", null);
            return;
        }
        byte[] bArr4 = new byte[i16];
        byteBufferWrap.get(bArr4);
        try {
            this.f300233a.load(new InputStreamReader(new ByteArrayInputStream(bArr4), rv.f32703b));
        } catch (IOException unused) {
        }
        int length = ((bArr.length - 2) - i16) - 2;
        if (length > 0) {
            byte[] bArr5 = new byte[length];
            this.f300234b = bArr5;
            byteBufferWrap.get(bArr5);
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("GameComment [p=");
        sb6.append(this.f300233a);
        sb6.append(", otherData=");
        byte[] bArr = this.f300234b;
        sb6.append(bArr == null ? "" : new String(bArr));
        sb6.append("]");
        return sb6.toString();
    }
}
