package br3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public class e implements i {

    /* renamed from: a, reason: collision with root package name */
    public final int f17511a;

    /* renamed from: b, reason: collision with root package name */
    public final short f17512b;

    /* renamed from: c, reason: collision with root package name */
    public final short f17513c;

    /* renamed from: d, reason: collision with root package name */
    public final short f17514d;

    /* renamed from: e, reason: collision with root package name */
    public final l[] f17515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f17516f;

    /* JADX WARN: Multi-variable type inference failed */
    public e(f fVar) {
        this.f17516f = fVar;
        c();
        c();
        e(d() + 12);
        this.f17511a = b();
        e(d() + 4 + 6);
        this.f17512b = c();
        int iC = c();
        this.f17513c = iC;
        this.f17514d = c();
        this.f17515e = new l[iC];
        for (int i16 = 0; i16 < this.f17513c; i16++) {
            this.f17515e[i16] = new a(this, fVar, this.f17511a + (this.f17512b * i16));
        }
    }

    public int a(byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("readBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        f fVar = this.f17516f;
        int length = f.a(fVar).length - fVar.f17518c;
        if (length < 1) {
            SnsMethodCalculate.markEndTimeMs("readBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
            return length;
        }
        int iMin = Math.min(length, bArr.length);
        System.arraycopy(f.a(fVar), fVar.f17518c, bArr, 0, iMin);
        fVar.f17518c += iMin;
        SnsMethodCalculate.markEndTimeMs("readBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        return iMin;
    }

    public int b() {
        SnsMethodCalculate.markStartTimeMs("readInt", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        byte[] bArr = new byte[4];
        a(bArr);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        SnsMethodCalculate.markStartTimeMs("bytes2int", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(byteOrder);
        int i16 = byteBufferWrap.getInt();
        SnsMethodCalculate.markEndTimeMs("bytes2int", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        SnsMethodCalculate.markEndTimeMs("readInt", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        return i16;
    }

    public short c() {
        SnsMethodCalculate.markStartTimeMs("readShort", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        byte[] bArr = new byte[2];
        a(bArr);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        SnsMethodCalculate.markStartTimeMs("bytes2short", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(byteOrder);
        short s16 = byteBufferWrap.getShort();
        SnsMethodCalculate.markEndTimeMs("bytes2short", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        SnsMethodCalculate.markEndTimeMs("readShort", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        return s16;
    }

    public int d() {
        SnsMethodCalculate.markStartTimeMs("seek", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        int i16 = this.f17516f.f17518c;
        SnsMethodCalculate.markEndTimeMs("seek", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        return i16;
    }

    public void e(int i16) {
        SnsMethodCalculate.markStartTimeMs("seek", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
        f fVar = this.f17516f;
        int length = f.a(fVar).length;
        fVar.f17518c = i16;
        SnsMethodCalculate.markEndTimeMs("seek", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl$ELFHeaderImpl");
    }
}
