package pz4;

import com.tencent.mm.storage.d3;
import com.tencent.thumbplayer.api.TPOptionalID;
import nt0.b2;

/* loaded from: classes7.dex */
public abstract class n {
    public static int a(int i16) {
        if (i16 == -1) {
            return 0;
        }
        return ((int) Math.ceil((i16 + 1) / 5.0f)) + 10;
    }

    public static int b(String str) {
        if (d3.E4(str)) {
            return 2;
        }
        return b2.E(str) ? 3 : 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int c(int i16) {
        if (i16 == -1) {
            return 0;
        }
        if (i16 != 0) {
            if (i16 == 1) {
                return 18;
            }
            if (i16 != 2) {
                if (i16 != 3) {
                    if (i16 != 4) {
                        if (i16 == 100) {
                            return 4;
                        }
                        if (i16 == 119) {
                            return 15;
                        }
                        if (i16 == 120) {
                            return 19;
                        }
                        if (i16 == 121) {
                            return 16;
                        }
                        if (i16 == 122) {
                            return 5;
                        }
                        if (i16 == 123) {
                            return 8;
                        }
                        if (i16 == 124) {
                            return 9;
                        }
                        if (i16 == 163) {
                            return 41;
                        }
                        if (i16 == 164) {
                            return 40;
                        }
                        if (i16 != 170) {
                            if (i16 != 107 && i16 != 108) {
                                if (i16 == 115) {
                                    return 12;
                                }
                                if (i16 != 116) {
                                    if (i16 == 150) {
                                        return 20;
                                    }
                                    if (i16 == 151) {
                                        return 17;
                                    }
                                    switch (i16) {
                                        case 102:
                                            break;
                                        case 103:
                                            return 23;
                                        case 104:
                                            return 11;
                                        default:
                                            switch (i16) {
                                                case 110:
                                                case 111:
                                                case 113:
                                                    break;
                                                case 112:
                                                    break;
                                                default:
                                                    switch (i16) {
                                                        case 128:
                                                            return 14;
                                                        case 129:
                                                            return 21;
                                                        case 130:
                                                            return 10;
                                                        default:
                                                            switch (i16) {
                                                                case 134:
                                                                    return 7;
                                                                case 135:
                                                                    return 13;
                                                                case 136:
                                                                    return 6;
                                                                case 137:
                                                                    break;
                                                                default:
                                                                    switch (i16) {
                                                                        case 141:
                                                                            break;
                                                                        case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                                                                            break;
                                                                        case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
                                                                            break;
                                                                        default:
                                                                            return 0;
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                                }
                            }
                        }
                    }
                    return 22;
                }
                return 3;
            }
            return 2;
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(o55.r r27, nx4.c r28, int r29, int r30, int r31, int r32, int r33, long r34, int r36) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pz4.n.d(o55.r, nx4.c, int, int, int, int, int, long, int):void");
    }

    public static void e(o55.r rVar, nx4.c cVar, int i16, int i17, int i18, int i19, long j16) {
        d(rVar, cVar, i16, i17, i18, 0, i19, j16, 0);
    }
}
