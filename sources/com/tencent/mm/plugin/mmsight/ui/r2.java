package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import org.json.JSONObject;
import wq4.e74;

/* loaded from: classes13.dex */
public class r2 implements de5.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f140615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s2 f140616e;

    public r2(s2 s2Var, long j16) {
        this.f140616e = s2Var;
        this.f140615d = j16;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "BigSightFFMpegRecorder_markAfterCaptureFinish_idkeystat";
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        r2 r2Var = this;
        s2 s2Var = r2Var.f140616e;
        String filePath = s2Var.f140620d.f140432n.getFilePath();
        e74 e74Var = s2Var.f140620d.N;
        v63.f0 f0Var = v63.w.f379439d;
        int i28 = f0Var.f379369a;
        int i29 = f0Var.f379375g;
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSightRecorderIDKeyStat", "markAfterCaptureFinish error: %s", e16.getMessage());
        }
        if (x8.K0(filePath)) {
            r2Var = this;
        } else if (w6.k(filePath)) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(440L, 87L, 1L, false);
            JSONObject jSONObject = new JSONObject(SightVideoJNI.getSimpleMp4InfoVFS(filePath));
            int i36 = (int) jSONObject.getDouble("videoFPS");
            int iOptInt = jSONObject.optInt("videoBitrate");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markAfterCaptureFinish, videoFPS: %s, videoBitrate: %s, recorderType: %s, resolutionLimit: %s", Integer.valueOf(i36), Integer.valueOf(iOptInt), Integer.valueOf(i28), Integer.valueOf(i29));
            v63.b.b().a(filePath, i36);
            if (i28 == 1) {
                i16 = iOptInt;
                i17 = i36;
                g0Var.idkeyStat(440L, 89L, 1L, false);
                g0Var.idkeyStat(440L, 49L, i17, false);
                i18 = 69;
                i19 = 93;
                i26 = 73;
            } else {
                i16 = iOptInt;
                i17 = i36;
                g0Var.idkeyStat(440L, 88L, 1L, false);
                g0Var.idkeyStat(440L, 48L, i17, false);
                i18 = 50;
                i19 = 90;
                i26 = 54;
            }
            if (i29 == 720) {
                i18 += 6;
                i19++;
                i26 += 6;
            } else {
                v63.f0 f0Var2 = v63.w.f379439d;
                if ((f0Var2.f379370b.f66753d < f0Var2.f379375g) || i29 == 1080) {
                    i18 += 12;
                    i19 += 2;
                    i26 += 12;
                }
            }
            int i37 = i18;
            int i38 = i19;
            long j16 = i17;
            g0Var.idkeyStat(440L, i26, j16, false);
            g0Var.idkeyStat(440L, i38, 1L, false);
            g0Var.idkeyStat(440L, 47L, j16, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecorderIDKeyStat", "markAfterCaptureFinish, filePath: %s base %d", filePath, Integer.valueOf(i37));
            if (i17 < 0 || i17 > 10) {
                i27 = 1;
                if (i17 > 10 && i17 <= 15) {
                    g0Var.idkeyStat(440L, i37 + 1, 1L, false);
                } else if (i17 > 15 && i17 <= 20) {
                    g0Var.idkeyStat(440L, i37 + 2, 1L, false);
                } else if (i17 > 20 && i17 <= 30) {
                    g0Var.idkeyStat(440L, i37 + 3, 1L, false);
                }
            } else {
                i27 = 1;
                g0Var.idkeyStat(440L, i37, 1L, false);
            }
            int i39 = i16;
            if (i39 > 0) {
                if (i28 == 2) {
                    long j17 = i39;
                    g0Var.idkeyStat(440L, 175L, j17, false);
                    g0Var.idkeyStat(440L, 176L, 1L, false);
                    if (e74Var != null) {
                        int i46 = e74Var.f397994g;
                        if (i46 == i27) {
                            g0Var.idkeyStat(440L, 184L, j17, false);
                            g0Var.idkeyStat(440L, 185L, 1L, false);
                        } else if (i46 == 2) {
                            g0Var.idkeyStat(440L, 194L, j17, false);
                            g0Var.idkeyStat(440L, 195L, 1L, false);
                        }
                    }
                } else {
                    long j18 = i39;
                    g0Var.idkeyStat(440L, 179L, j18, false);
                    g0Var.idkeyStat(440L, 180L, 1L, false);
                    if (e74Var != null) {
                        int i47 = e74Var.f397994g;
                        if (i47 == i27) {
                            g0Var.idkeyStat(440L, 189L, j18, false);
                            g0Var.idkeyStat(440L, 190L, 1L, false);
                        } else if (i47 == 2) {
                            g0Var.idkeyStat(440L, 199L, j18, false);
                            g0Var.idkeyStat(440L, 200L, 1L, false);
                        }
                    }
                }
            }
            r2Var = this;
        }
        v63.x.b(false, r2Var.f140615d);
    }
}
