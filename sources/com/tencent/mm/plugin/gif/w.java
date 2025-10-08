package com.tencent.mm.plugin.gif;

import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import iw1.e0;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class w implements a {

    /* renamed from: a */
    public long f133744a;

    /* renamed from: b */
    public final String f133745b;

    /* renamed from: c */
    public final int f133746c;

    /* renamed from: d */
    public final int f133747d;

    /* renamed from: e */
    public final long f133748e;

    /* renamed from: f */
    public int f133749f;

    /* renamed from: g */
    public final int f133750g;

    public w(String str, int i16, int i17, long j16) {
        this.f133744a = 0L;
        this.f133750g = -1;
        this.f133745b = str;
        this.f133746c = i16;
        this.f133747d = i17;
        this.f133748e = j16;
        this.f133749f = 0;
        m2.j("MicroMsg.MMWxAMEncoder", "create MMWxAMEncoder, width: %s, height: %s, frameDurationMs: %s, outputPath: %s", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), str);
    }

    @Override // com.tencent.mm.plugin.gif.a
    public boolean a(byte[] bArr, long j16) {
        if (this.f133744a != 0 && !x8.M0(bArr)) {
            int length = bArr.length;
            int i16 = this.f133746c;
            int i17 = this.f133747d;
            if (length == i16 * i17 * 4) {
                if (j16 < 0) {
                    j16 = this.f133748e;
                }
                int iNativeAddWxAMEncodeRgbaFrame = MMWXGFJNI.nativeAddWxAMEncodeRgbaFrame(this.f133744a, i16, i17, bArr, j16);
                if (iNativeAddWxAMEncodeRgbaFrame < 0) {
                    m2.e("MicroMsg.MMWxAMEncoder", "add rgba frame failed: %s", Integer.valueOf(iNativeAddWxAMEncodeRgbaFrame));
                    return false;
                }
                this.f133749f++;
                return true;
            }
        }
        m2.j("MicroMsg.MMWxAMEncoder", "add rgba frame failed, frame size or encoder ptr is not match", null);
        return false;
    }

    @Override // com.tencent.mm.plugin.gif.a
    public boolean b() {
        if (this.f133744a != 0) {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_enc_report_a, 0);
            long[] jArr = new long[26];
            byte[] bArrNativeFinishWxAMEncodeReport = iSa == 1 ? MMWXGFJNI.nativeFinishWxAMEncodeReport(this.f133744a, jArr) : MMWXGFJNI.nativeFinishWxAMEncode(this.f133744a);
            if (bArrNativeFinishWxAMEncodeReport == null || bArrNativeFinishWxAMEncodeReport.length <= 0) {
                m2.j("MicroMsg.MMWxAMEncoder", "finish encode error, buf: %s", Arrays.toString(bArrNativeFinishWxAMEncodeReport));
            } else {
                m2.j("MicroMsg.MMWxAMEncoder", "encoder buffer size: %s", Integer.valueOf(bArrNativeFinishWxAMEncodeReport.length));
                if (iSa == 1) {
                    ql3.f fVar = ql3.f.INSTANCE;
                    int i16 = this.f133746c;
                    int i17 = this.f133747d;
                    fVar.p(MMWXGFJNI.KV_STAT_WXAM_ENC_REPORT, fVar.r(6, 7, Integer.valueOf(i16 * i17 * 4 * this.f133749f), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(jArr[6]), Long.valueOf(jArr[7]), Long.valueOf(jArr[8]), Long.valueOf(jArr[9]), Long.valueOf(jArr[10]), Long.valueOf(jArr[11]), Long.valueOf(jArr[12]), Long.valueOf(jArr[13]), Long.valueOf(jArr[14]), Long.valueOf(jArr[15]), Long.valueOf(jArr[16]), Long.valueOf(jArr[17]), Long.valueOf(jArr[18]), Long.valueOf(jArr[19]), Long.valueOf(jArr[20]), Long.valueOf(jArr[21]), Long.valueOf(jArr[22]), Long.valueOf(jArr[23]), Long.valueOf(jArr[24]), Long.valueOf(jArr[25])), false, false, true);
                    m2.j("MicroMsg.MMWxAMEncoder", "MMWxAMEncoder finishEncode report:scene[%d], type[%d], srcSize[%d], dstSize[%d], ver[%d], time[%d]", 6, Long.valueOf(jArr[0]), Long.valueOf(jArr[1]), Long.valueOf(jArr[8]), Long.valueOf(jArr[17]), Long.valueOf(jArr[18]));
                }
                String str = this.f133745b;
                if (!x8.K0(str)) {
                    w6.T(str, bArrNativeFinishWxAMEncodeReport, 0, bArrNativeFinishWxAMEncodeReport.length);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.gif.a
    public boolean init() {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_fasthb_a, 0);
        int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_wxam_other_roi_a, 0);
        int i16 = iSa != 0 ? 1 : 0;
        long jNativeInitWxAMEncoder = MMWXGFJNI.nativeInitWxAMEncoder(this.f133746c, this.f133747d, this.f133748e, this.f133750g, (i16 << 8) + (iSa2 != 0 ? 1 : 0), 0, 0, 0);
        this.f133744a = jNativeInitWxAMEncoder;
        if (jNativeInitWxAMEncoder != 0) {
            m2.j("MicroMsg.MMWxAMEncoder", "successfully init wxam encoder: %s", Long.valueOf(jNativeInitWxAMEncoder));
            return true;
        }
        g0.INSTANCE.y(852, 12);
        m2.e("MicroMsg.MMWxAMEncoder", "init wxam encoder failed! %s", Long.valueOf(this.f133744a));
        return false;
    }

    public w(String str, int i16, int i17, long j16, int i18) {
        this.f133744a = 0L;
        this.f133750g = -1;
        this.f133745b = str;
        this.f133746c = i16;
        this.f133747d = i17;
        this.f133748e = j16;
        this.f133749f = 0;
        this.f133750g = i18;
        m2.j("MicroMsg.MMWxAMEncoder", "create MMWxAMEncoder, width: %s, height: %s, frameDurationMs: %s, qp: %s, outputPath: %s", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), Integer.valueOf(i18), str);
    }
}
