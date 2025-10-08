package mu0;

import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVideoAlign;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.wxmm.v2helper;
import iw1.e0;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public static final v[] f306919a = {new v(0, 120, TAVPlayer.VIDEO_PLAYER_WIDTH, TAVPlayer.VIDEO_PLAYER_HEIGHT, 30, 1200000, 1200000), new v(120, 300, v2helper.VOIP_ENC_HEIGHT_LV1, 640, 24, 544000, 544000)};

    public static boolean a() {
        return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigVideoAlign()) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0005 A[Catch: Exception -> 0x000d, TryCatch #0 {Exception -> 0x000d, blocks: (B:3:0x0002, B:6:0x0007, B:5:0x0005), top: B:11:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int b(mu0.v[] r2, com.tencent.mm.modelcontrol.VideoTransPara r3, com.tencent.mm.modelcontrol.VideoTransPara r4) {
        /*
            r1 = this;
            if (r2 == 0) goto L5
            int r0 = r2.length     // Catch: java.lang.Exception -> Ld
            if (r0 > 0) goto L7
        L5:
            mu0.v[] r2 = mu0.a.f306919a     // Catch: java.lang.Exception -> Ld
        L7:
            int r0 = r2.length     // Catch: java.lang.Exception -> Ld
            int r2 = r1.c(r0, r2, r3, r4)     // Catch: java.lang.Exception -> Ld
            goto L27
        Ld:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "do calc bitrate error: "
            r3.<init>(r4)
            java.lang.String r2 = r2.toString()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 0
            java.lang.String r4 = "MicroMsg.BitrateCalculator"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r2, r3)
            r2 = 0
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: mu0.a.b(mu0.v[], com.tencent.mm.modelcontrol.VideoTransPara, com.tencent.mm.modelcontrol.VideoTransPara):int");
    }

    public final int c(int i16, v[] vVarArr, VideoTransPara videoTransPara, VideoTransPara videoTransPara2) {
        int i17;
        int i18;
        int i19;
        int i26;
        int i27;
        int i28;
        videoTransPara2.f66753d = videoTransPara.f66753d;
        videoTransPara2.f66754e = videoTransPara.f66754e;
        videoTransPara2.f66755f = videoTransPara.f66755f;
        videoTransPara2.f66756g = videoTransPara.f66756g;
        int i29 = videoTransPara.f66757h;
        videoTransPara2.f66757h = i29;
        int i36 = videoTransPara.f66753d;
        int i37 = videoTransPara.f66754e;
        boolean z16 = i36 > i37;
        int i38 = z16 ? i36 : i37;
        if (z16) {
            i36 = i37;
        }
        int i39 = videoTransPara.f66757h;
        int i46 = vVarArr[i16 - 1].f306964e;
        v[] vVarArr2 = f306919a;
        if (i29 >= i46 && i29 >= vVarArr2[1].f306964e) {
            return 0;
        }
        for (int i47 = 0; i47 < i16; i47++) {
            v vVar = vVarArr[i47];
            if (i39 >= vVar.f306963d && i39 < (i26 = vVar.f306964e)) {
                int i48 = vVar.f306965f;
                int i49 = vVar.f306966g;
                if (i38 > i48 || i36 > i49) {
                    int i56 = i38 * i49;
                    int i57 = i36 * i48;
                    if (i56 > i57) {
                        i28 = i57 / i38;
                        i27 = i48;
                    } else {
                        i27 = i56 / i36;
                        i28 = i49;
                    }
                    i38 = ((i27 + 8) >> 4) << 4;
                    i36 = ((i28 + 8) >> 4) << 4;
                }
                videoTransPara2.f66753d = z16 ? i38 : i36;
                if (!z16) {
                    i36 = i38;
                }
                videoTransPara2.f66754e = i36;
                int i58 = videoTransPara2.f66755f;
                int i59 = vVar.f306967h;
                if (i58 > i59) {
                    i58 = i59;
                }
                videoTransPara2.f66755f = i58;
                int i66 = vVar.f306968i;
                int i67 = vVar.f306969m;
                int i68 = videoTransPara2.f66757h;
                int iSqrt = (int) ((((((((i66 * i26) + (i67 * i68)) - (i66 * i68)) - (i67 * r15)) / (i26 - r15)) * Math.sqrt(((r3 * i36) * 1.0d) / (i48 * i49))) * (videoTransPara2.f66755f + 10)) / 40.0d);
                videoTransPara2.f66756g = iSqrt;
                return iSqrt;
            }
        }
        for (int i69 = 0; i69 < 2; i69++) {
            v vVar2 = vVarArr2[i69];
            if (i39 >= vVar2.f306963d && i39 < (i17 = vVar2.f306964e)) {
                int i76 = vVar2.f306965f;
                int i77 = vVar2.f306966g;
                if (i38 > i76 || i36 > i77) {
                    int i78 = i38 * i77;
                    int i79 = i36 * i76;
                    if (i78 > i79) {
                        i19 = i79 / i38;
                        i18 = i76;
                    } else {
                        i18 = i78 / i36;
                        i19 = i77;
                    }
                    i38 = ((i18 + 8) >> 4) << 4;
                    i36 = ((i19 + 8) >> 4) << 4;
                }
                videoTransPara2.f66753d = z16 ? i38 : i36;
                if (!z16) {
                    i36 = i38;
                }
                videoTransPara2.f66754e = i36;
                int i86 = videoTransPara2.f66755f;
                int i87 = vVar2.f306967h;
                if (i86 > i87) {
                    i86 = i87;
                }
                videoTransPara2.f66755f = i86;
                int i88 = vVar2.f306968i;
                int i89 = vVar2.f306969m;
                int i96 = videoTransPara2.f66757h;
                int iSqrt2 = (int) ((((((((i88 * i17) + (i89 * i96)) - (i88 * i96)) - (i89 * r5)) / (i17 - r5)) * Math.sqrt(((r7 * i36) * 1.0d) / (i76 * i77))) * (videoTransPara2.f66755f + 10)) / 40.0d);
                videoTransPara2.f66756g = iSqrt2;
                return iSqrt2;
            }
        }
        return 0;
    }
}
