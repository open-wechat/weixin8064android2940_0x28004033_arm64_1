package br3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Arrays;

/* loaded from: classes11.dex */
public class f implements h {

    /* renamed from: b */
    public final byte[] f17517b;

    /* renamed from: c */
    public int f17518c = 0;

    /* renamed from: d */
    public final i f17519d;

    public f(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        this.f17517b = bArr;
        SnsMethodCalculate.markStartTimeMs("readBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl");
        int iMin = Math.min(bArr.length - this.f17518c, 16);
        System.arraycopy(bArr, this.f17518c, bArr2, 0, iMin);
        this.f17518c += iMin;
        SnsMethodCalculate.markEndTimeMs("readBytes", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl");
        if (iMin != 16) {
            throw new g("Error reading elf header (read " + iMin + "bytes, expected to read 16bytes).");
        }
        SnsMethodCalculate.markStartTimeMs("getMagicNumber", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl");
        byte[] bArr3 = {bArr2[0], bArr2[1], bArr2[2], bArr2[3]};
        SnsMethodCalculate.markEndTimeMs("getMagicNumber", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl");
        if (!Arrays.equals(bArr3, h.f17520a)) {
            throw new g("Bad magic number for file.");
        }
        this.f17519d = new e(this);
    }

    public static /* synthetic */ byte[] a(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl");
        byte[] bArr = fVar.f17517b;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.device.utils.ua.odex.ELFDataParser$ELFFileImpl");
        return bArr;
    }
}
