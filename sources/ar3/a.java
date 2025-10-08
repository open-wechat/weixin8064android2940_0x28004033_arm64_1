package ar3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import io.flutter.embedding.android.KeyboardMap;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public abstract class a {
    public static void a(ByteBuffer byteBuffer, long j16) {
        SnsMethodCalculate.markStartTimeMs("position", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        SnsMethodCalculate.markStartTimeMs("ensureUInt", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Unsigned");
        if (j16 < 0 || j16 > 2147483647L) {
            ArithmeticException arithmeticException = new ArithmeticException("unsigned integer overflow");
            SnsMethodCalculate.markEndTimeMs("ensureUInt", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Unsigned");
            throw arithmeticException;
        }
        SnsMethodCalculate.markEndTimeMs("ensureUInt", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Unsigned");
        SnsMethodCalculate.markStartTimeMs("position", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        byteBuffer.position((int) j16);
        SnsMethodCalculate.markEndTimeMs("position", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        SnsMethodCalculate.markEndTimeMs("position", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
    }

    public static short b(ByteBuffer byteBuffer) {
        SnsMethodCalculate.markStartTimeMs("readUByte", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        short s16 = (short) (byteBuffer.get() & 255);
        SnsMethodCalculate.markEndTimeMs("readUByte", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        return s16;
    }

    public static long c(ByteBuffer byteBuffer) {
        SnsMethodCalculate.markStartTimeMs("readUInt", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        long j16 = byteBuffer.getInt() & KeyboardMap.kValueMask;
        SnsMethodCalculate.markEndTimeMs("readUInt", "com.tencent.mm.plugin.sns.ad.device.utils.ua.dex.Buffers");
        return j16;
    }
}
