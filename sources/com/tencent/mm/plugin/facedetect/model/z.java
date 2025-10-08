package com.tencent.mm.plugin.facedetect.model;

import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class z {

    /* renamed from: a */
    public FaceProNative f94509a = null;

    public int a() {
        FaceProNative faceProNative = this.f94509a;
        if (faceProNative == null) {
            m2.e("MicroMsg.FaceDetectNativeManager", "hy: reelase not init", null);
            return -101;
        }
        int iEngineRelease = faceProNative.engineRelease();
        m2.j("MicroMsg.FaceDetectNativeManager", "hy: cut down result: %d", Integer.valueOf(iEngineRelease));
        this.f94509a = null;
        return iEngineRelease;
    }

    public FaceCharacteristicsResult b(byte[] bArr, int i16, int i17, int i18, int i19) {
        int i26;
        int length = bArr.length;
        FaceCharacteristicsResult faceCharacteristicsResult = new FaceCharacteristicsResult();
        if (this.f94509a == null) {
            m2.e("MicroMsg.FaceDetectNativeManager", "hy: process not init", null);
            String string = a3.f181960a.getString(R.string.jip);
            faceCharacteristicsResult.f94411e = 4;
            faceCharacteristicsResult.f94412f = string;
        } else {
            if (i19 == 0) {
                i26 = 0;
            } else if (i19 == 90) {
                i26 = 4;
            } else if (i19 != 270) {
                m2.s("MicroMsg.FaceDetectNativeManager", "hy: rotate type not support!", null);
                String string2 = a3.f181960a.getString(R.string.jim);
                faceCharacteristicsResult.f94411e = 1;
                faceCharacteristicsResult.f94412f = string2;
            } else {
                i26 = 5;
            }
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            FaceProNative.FaceStatus faceStatusEngineFaceProcess = this.f94509a.engineFaceProcess(bArr, i16, i17, 3, i18, i26);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (faceStatusEngineFaceProcess != null) {
                FaceDetectReporter faceDetectReporterA = FaceDetectReporter.a();
                int i27 = faceStatusEngineFaceProcess.result;
                FaceDetectReportInfo faceDetectReportInfo = faceDetectReporterA.f94438f;
                if (faceDetectReportInfo != null) {
                    faceDetectReportInfo.f94431w++;
                    faceDetectReportInfo.f94433y = (int) (faceDetectReportInfo.f94433y + jElapsedRealtime2);
                    if (i27 > 0) {
                        if (i27 != 1 && i27 == 2) {
                            faceDetectReportInfo.f94418g++;
                        } else {
                            faceDetectReportInfo.f94417f++;
                        }
                    } else if (i27 == 0) {
                        faceDetectReportInfo.f94419h++;
                    } else if (i27 == -11) {
                        faceDetectReportInfo.f94421m++;
                    } else if (i27 == -12) {
                        faceDetectReportInfo.f94422n++;
                    } else if (i27 == -13) {
                        faceDetectReportInfo.f94423o++;
                    } else if (i27 == -101) {
                        faceDetectReportInfo.f94427s++;
                    } else if (i27 == -102) {
                        faceDetectReportInfo.f94424p++;
                    } else if (i27 == -103) {
                        faceDetectReportInfo.f94425q++;
                    } else if (i27 == -105) {
                        faceDetectReportInfo.f94426r++;
                    } else if (i27 == -106) {
                        faceDetectReportInfo.f94420i++;
                    } else if (i27 == -107) {
                        faceDetectReportInfo.f94428t++;
                    } else if (i27 == -108) {
                        faceDetectReportInfo.f94429u++;
                    } else if (i27 == -109) {
                        faceDetectReportInfo.f94430v++;
                    } else {
                        faceDetectReportInfo.f94416e++;
                    }
                }
            }
            int i28 = faceStatusEngineFaceProcess.result;
            faceCharacteristicsResult.f94410d = faceStatusEngineFaceProcess;
            if (i28 > 0) {
                if (i28 == 1) {
                    String string3 = a3.f181960a.getString(R.string.jin);
                    faceCharacteristicsResult.f94411e = 0;
                    faceCharacteristicsResult.f94412f = string3;
                } else if (i28 == 2) {
                    String string4 = a3.f181960a.getString(R.string.jin);
                    faceCharacteristicsResult.f94411e = -1;
                    faceCharacteristicsResult.f94412f = string4;
                } else {
                    m2.e("MicroMsg.FaceCharacteristicsResult", "hy: unknown face num. regard as ok", null);
                    String string5 = a3.f181960a.getString(R.string.jin);
                    faceCharacteristicsResult.f94411e = 0;
                    faceCharacteristicsResult.f94412f = string5;
                }
            } else if (i28 == 0) {
                String string6 = a3.f181960a.getString(R.string.jii);
                faceCharacteristicsResult.f94411e = 10;
                faceCharacteristicsResult.f94412f = string6;
            } else if (i28 == -1 || i28 == -2) {
                String string7 = a3.f181960a.getString(R.string.jip);
                faceCharacteristicsResult.f94411e = 1;
                faceCharacteristicsResult.f94412f = string7;
            } else if (i28 == -11) {
                String string8 = a3.f181960a.getString(R.string.jiq);
                faceCharacteristicsResult.f94411e = 13;
                faceCharacteristicsResult.f94412f = string8;
            } else if (i28 == -12) {
                String string9 = a3.f181960a.getString(R.string.jir);
                faceCharacteristicsResult.f94411e = 15;
                faceCharacteristicsResult.f94412f = string9;
            } else if (i28 == -13) {
                String string10 = a3.f181960a.getString(R.string.jif);
                faceCharacteristicsResult.f94411e = 14;
                faceCharacteristicsResult.f94412f = string10;
            } else if (i28 == -101) {
                String string11 = a3.f181960a.getString(R.string.jig);
                faceCharacteristicsResult.f94411e = 102;
                faceCharacteristicsResult.f94412f = string11;
            } else if (i28 == -102) {
                String string12 = a3.f181960a.getString(R.string.jih);
                faceCharacteristicsResult.f94411e = 16;
                faceCharacteristicsResult.f94412f = string12;
            } else if (i28 == -103) {
                String string13 = a3.f181960a.getString(R.string.jik);
                faceCharacteristicsResult.f94411e = 17;
                faceCharacteristicsResult.f94412f = string13;
            } else if (i28 == -105) {
                String string14 = a3.f181960a.getString(R.string.jij);
                faceCharacteristicsResult.f94411e = 18;
                faceCharacteristicsResult.f94412f = string14;
            } else if (i28 == -106) {
                String string15 = a3.f181960a.getString(R.string.jil);
                faceCharacteristicsResult.f94411e = 11;
                faceCharacteristicsResult.f94412f = string15;
            } else if (i28 == -107) {
                String string16 = a3.f181960a.getString(R.string.jio);
                faceCharacteristicsResult.f94411e = 3;
                faceCharacteristicsResult.f94412f = string16;
            } else if (i28 == -108) {
                String string17 = a3.f181960a.getString(R.string.jij);
                faceCharacteristicsResult.f94411e = 6;
                faceCharacteristicsResult.f94412f = string17;
            } else if (i28 == -109) {
                String string18 = a3.f181960a.getString(R.string.jij);
                faceCharacteristicsResult.f94411e = 5;
                faceCharacteristicsResult.f94412f = string18;
            } else {
                m2.e("MicroMsg.FaceCharacteristicsResult", "hy: not defined system error! %d", Integer.valueOf(i28));
                String string19 = a3.f181960a.getString(R.string.jip);
                faceCharacteristicsResult.f94411e = 1;
                faceCharacteristicsResult.f94412f = string19;
            }
            faceCharacteristicsResult.toString();
        }
        return faceCharacteristicsResult;
    }
}
