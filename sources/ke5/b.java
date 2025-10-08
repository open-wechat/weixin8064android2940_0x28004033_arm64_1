package ke5;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.a9;
import com.tencent.mm.plugin.appbrand.jsapi.audio.e0;
import com.tencent.mm.plugin.appbrand.jsapi.contact.j;
import com.tencent.mm.plugin.appbrand.jsapi.pay.k2;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.plugin.appbrand.jsapi.pay.u1;
import com.tencent.mm.plugin.appbrand.jsapi.picker.l;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import com.tencent.thumbplayer.core.common.TPPixelFormat;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import e41.t;
import he5.z;
import j61.b1;
import m51.u;
import x61.r;
import x61.r0;

/* loaded from: classes15.dex */
public abstract class b {
    public static short a(int i16, int i17) {
        if ((i16 & (-256)) != 0) {
            throw new IllegalArgumentException("bogus lowByte");
        }
        if ((i17 & (-256)) == 0) {
            return (short) (i16 | (i17 << 8));
        }
        throw new IllegalArgumentException("bogus highByte");
    }

    public static short b(int i16, int i17, int i18, int i19) {
        if ((i16 & (-16)) != 0) {
            throw new IllegalArgumentException("bogus nibble0");
        }
        if ((i17 & (-16)) != 0) {
            throw new IllegalArgumentException("bogus nibble1");
        }
        if ((i18 & (-16)) != 0) {
            throw new IllegalArgumentException("bogus nibble2");
        }
        if ((i19 & (-16)) == 0) {
            return (short) (i16 | (i17 << 4) | (i18 << 8) | (i19 << 12));
        }
        throw new IllegalArgumentException("bogus nibble3");
    }

    public static void c(h hVar, f fVar) {
        int i16 = fVar.f288969e;
        int iD = d(i16);
        int i17 = 0;
        switch (iD) {
            case 1:
            case 3:
                hVar.b((short) i16);
                return;
            case 2:
                int i18 = fVar.f288971g - hVar.f288961b;
                if (i18 == ((byte) i18)) {
                    hVar.b(a(i16, i18 & 255));
                    return;
                }
                throw new z("Target out of range: " + le5.a.a(i18) + ", perhaps you need to enable force jumbo mode.");
            case 4:
                int i19 = fVar.f288974j;
                long j16 = fVar.f288972h;
                if (j16 < -8 || j16 > 7) {
                    throw new z("Literal out of range: ".concat(le5.a.e(j16)));
                }
                hVar.b(a(i16, g(i19, ((int) j16) & 15)));
                return;
            case 5:
                hVar.b(a(i16, fVar.f288974j));
                return;
            case 6:
                hVar.b(a(i16, g(fVar.f288974j, fVar.f288975k)));
                return;
            case 7:
                hVar.c((short) i16, f(fVar.f288971g, hVar.f288961b));
                return;
            case 8:
                hVar.c(a(i16, fVar.f288974j), (short) fVar.f288970f);
                return;
            case 9:
                hVar.c(a(i16, fVar.f288974j), (short) (fVar.f288972h >> (i16 == 21 ? (char) 16 : '0')));
                return;
            case 10:
                short sA = a(i16, fVar.f288974j);
                long j17 = fVar.f288972h;
                short s16 = (short) j17;
                if (j17 != s16) {
                    throw new z("Literal out of range: ".concat(le5.a.e(j17)));
                }
                hVar.c(sA, s16);
                return;
            case 11:
                hVar.c(a(i16, fVar.f288974j), f(fVar.f288971g, hVar.f288961b));
                return;
            case 12:
                short sA2 = a(i16, fVar.f288974j);
                int i26 = fVar.f288975k;
                long j18 = fVar.f288972h;
                int i27 = (int) j18;
                if (j18 != ((byte) i27)) {
                    throw new z("Literal out of range: ".concat(le5.a.e(j18)));
                }
                hVar.c(sA2, a(i26, i27 & 255));
                return;
            case 13:
                hVar.c(a(i16, g(fVar.f288974j, fVar.f288975k)), (short) fVar.f288970f);
                return;
            case 14:
                short sA3 = a(i16, g(fVar.f288974j, fVar.f288975k));
                long j19 = fVar.f288972h;
                short s17 = (short) j19;
                if (j19 != s17) {
                    throw new z("Literal out of range: ".concat(le5.a.e(j19)));
                }
                hVar.c(sA3, s17);
                return;
            case 15:
                hVar.c(a(i16, g(fVar.f288974j, fVar.f288975k)), f(fVar.f288971g, hVar.f288961b));
                return;
            case 16:
                short sA4 = a(i16, fVar.f288974j);
                int i28 = fVar.f288975k;
                if ((i28 & (-65536)) != 0) {
                    throw new z("Register B out of range: ".concat(le5.a.e(i28)));
                }
                hVar.c(sA4, (short) i28);
                return;
            case 17:
                hVar.c(a(i16, fVar.f288974j), a(fVar.f288975k, fVar.f288976l));
                return;
            case 18:
                int i29 = fVar.f288971g - hVar.f288961b;
                hVar.d((short) i16, (short) i29, (short) (i29 >> 16));
                return;
            case 19:
                int i36 = fVar.f288970f;
                hVar.d(a(i16, fVar.f288974j), (short) i36, (short) (i36 >> 16));
                return;
            case 20:
                long j26 = fVar.f288972h;
                int i37 = (int) j26;
                if (j26 != i37) {
                    throw new z("Literal out of range: ".concat(le5.a.e(j26)));
                }
                hVar.d(a(i16, fVar.f288974j), (short) i37, (short) (i37 >> 16));
                return;
            case 21:
                if (i16 == 43 || i16 == 44) {
                    hVar.f288960a.g(fVar.f288971g, hVar.f288961b);
                }
                int i38 = fVar.f288971g - hVar.f288961b;
                hVar.d(a(i16, fVar.f288974j), (short) i38, (short) (i38 >> 16));
                return;
            case 22:
                short s18 = (short) i16;
                int i39 = fVar.f288974j;
                if ((i39 & (-65536)) != 0) {
                    throw new z("Register A out of range: ".concat(le5.a.e(i39)));
                }
                short s19 = (short) i39;
                int i46 = fVar.f288975k;
                if ((i46 & (-65536)) != 0) {
                    throw new z("Register B out of range: ".concat(le5.a.e(i46)));
                }
                hVar.d(s18, s19, (short) i46);
                return;
            case 23:
                hVar.d(a(i16, g(fVar.f288978n, fVar.f288973i)), (short) fVar.f288970f, b(fVar.f288974j, fVar.f288975k, fVar.f288976l, fVar.f288977m));
                return;
            case 24:
                short sA5 = a(i16, fVar.f288973i);
                short s26 = (short) fVar.f288970f;
                int i47 = fVar.f288974j;
                if ((i47 & (-65536)) != 0) {
                    throw new z("Register A out of range: ".concat(le5.a.e(i47)));
                }
                hVar.d(sA5, s26, (short) i47);
                return;
            case 25:
                long j27 = fVar.f288972h;
                hVar.b(a(i16, fVar.f288974j));
                hVar.b((short) j27);
                hVar.b((short) (j27 >> 16));
                hVar.b((short) (j27 >> 32));
                hVar.b((short) (j27 >> 48));
                return;
            case 26:
                short sA6 = a(i16, g(fVar.f288980p, fVar.f288973i));
                short s27 = (short) fVar.f288970f;
                short sB = b(fVar.f288976l, fVar.f288977m, fVar.f288978n, fVar.f288979o);
                short s28 = (short) fVar.f288981q;
                hVar.b(sA6);
                hVar.b(s27);
                hVar.b(sB);
                hVar.b(s28);
                return;
            case 27:
                short sA7 = a(i16, fVar.f288973i);
                short s29 = (short) fVar.f288970f;
                int i48 = fVar.f288976l;
                if ((i48 & (-65536)) != 0) {
                    throw new z("Register C out of range: ".concat(le5.a.e(i48)));
                }
                short s36 = (short) fVar.f288981q;
                hVar.b(sA7);
                hVar.b(s29);
                hVar.b((short) i48);
                hVar.b(s36);
                return;
            case 28:
                int[] iArr = fVar.f288983s;
                int iA = hVar.a();
                hVar.b((short) i16);
                int length = iArr.length;
                if ((length & (-65536)) != 0) {
                    throw new IllegalArgumentException("bogus unsigned code unit");
                }
                hVar.b((short) length);
                hVar.e(fVar.f288984t);
                int length2 = iArr.length;
                while (i17 < length2) {
                    hVar.e(iArr[i17] - iA);
                    i17++;
                }
                return;
            case 29:
                int[] iArr2 = fVar.f288982r;
                int[] iArr3 = fVar.f288983s;
                int iA2 = hVar.a();
                hVar.b((short) i16);
                int length3 = iArr3.length;
                if ((length3 & (-65536)) != 0) {
                    throw new IllegalArgumentException("bogus unsigned code unit");
                }
                hVar.b((short) length3);
                for (int i49 : iArr2) {
                    hVar.e(i49);
                }
                int length4 = iArr3.length;
                while (i17 < length4) {
                    hVar.e(iArr3[i17] - iA2);
                    i17++;
                }
                return;
            case 30:
                short s37 = (short) fVar.f288985u;
                hVar.b((short) i16);
                hVar.b(s37);
                hVar.e(fVar.f288987w);
                Object obj = fVar.f288986v;
                if (s37 == 1) {
                    boolean z16 = true;
                    int i56 = 0;
                    for (byte b16 : (byte[]) obj) {
                        if (z16) {
                            i56 = b16 & 255;
                            z16 = false;
                        } else {
                            int i57 = (b16 << 8) | i56;
                            hVar.b((short) i57);
                            i56 = i57;
                            z16 = true;
                        }
                    }
                    if (z16) {
                        return;
                    }
                    hVar.b((short) i56);
                    return;
                }
                if (s37 == 2) {
                    short[] sArr = (short[]) obj;
                    int length5 = sArr.length;
                    while (i17 < length5) {
                        hVar.b(sArr[i17]);
                        i17++;
                    }
                    return;
                }
                if (s37 == 4) {
                    int[] iArr4 = (int[]) obj;
                    int length6 = iArr4.length;
                    while (i17 < length6) {
                        hVar.e(iArr4[i17]);
                        i17++;
                    }
                    return;
                }
                if (s37 != 8) {
                    throw new z("bogus element_width: ".concat(le5.a.b(s37)));
                }
                long[] jArr = (long[]) obj;
                int length7 = jArr.length;
                while (i17 < length7) {
                    hVar.b((short) jArr[i17]);
                    hVar.b((short) (r1 >> 16));
                    hVar.b((short) (r1 >> 32));
                    hVar.b((short) (r1 >> 48));
                    i17++;
                }
                return;
            default:
                throw new z("Unknown instruction format: " + iD);
        }
    }

    public static int d(int i16) {
        if (i16 == 512) {
            return 29;
        }
        if (i16 == 768) {
            return 30;
        }
        switch (i16) {
            case -1:
                return 1;
            case 0:
            case 14:
                return 3;
            case 1:
            case 4:
            case 7:
            case 33:
                return 6;
            case 2:
            case 5:
            case 8:
                return 16;
            case 3:
            case 6:
            case 9:
                return 22;
            case 10:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 17:
            case 29:
            case 30:
            case 39:
                return 5;
            case 18:
                return 4;
            case 19:
            case 22:
                return 10;
            case 20:
            case 23:
                return 20;
            case 21:
            case 25:
                return 9;
            case 24:
                return 25;
            case 26:
            case 28:
            case 31:
            case 34:
                return 8;
            case 27:
                return 19;
            case 32:
            case 35:
                return 13;
            case 36:
                return 23;
            case 37:
                return 24;
            case 38:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 44:
                return 21;
            case 40:
                return 2;
            case 41:
                return 7;
            case 42:
                return 18;
            case 45:
            case 46:
            case 47:
            case 48:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                return 17;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
                return 15;
            case 56:
            case s1.CTRL_INDEX /* 57 */:
            case 58:
            case a9.CTRL_INDEX /* 59 */:
            case 60:
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                return 11;
            default:
                switch (i16) {
                    case 68:
                    case 69:
                    case 70:
                    case 71:
                    case 72:
                    case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                    case 74:
                    case 75:
                    case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                    case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                    case u.CTRL_INDEX /* 78 */:
                    case 79:
                    case 80:
                    case 81:
                        return 17;
                    case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                    case 83:
                    case l.CTRL_INDEX /* 84 */:
                    case k2.CTRL_INDEX /* 85 */:
                    case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                    case 87:
                    case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                    case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                    case 90:
                    case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
                    case 92:
                    case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                    case 94:
                    case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
                        return 13;
                    case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                    case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                    case 98:
                    case 99:
                    case 100:
                    case 101:
                    case 102:
                    case 103:
                    case 104:
                    case 105:
                    case 106:
                    case 107:
                    case 108:
                    case 109:
                        return 8;
                    case 110:
                    case 111:
                    case 112:
                    case 113:
                    case 114:
                        return 23;
                    default:
                        switch (i16) {
                            case 116:
                            case 117:
                            case 118:
                            case 119:
                            case 120:
                                return 24;
                            default:
                                switch (i16) {
                                    case 123:
                                    case 124:
                                    case 125:
                                    case 126:
                                    case 127:
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                    case 136:
                                    case 137:
                                    case 138:
                                    case 139:
                                    case 140:
                                    case 141:
                                    case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                                    case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
                                    case 176:
                                    case 177:
                                    case 178:
                                    case 179:
                                    case 180:
                                    case 181:
                                    case 182:
                                    case 183:
                                    case 184:
                                    case 185:
                                    case 186:
                                    case 187:
                                    case 188:
                                    case 189:
                                    case 190:
                                    case 191:
                                    case 192:
                                    case 193:
                                    case 194:
                                    case 195:
                                    case 196:
                                    case 197:
                                    case b1.CTRL_INDEX /* 198 */:
                                    case 199:
                                    case 200:
                                    case 201:
                                    case 202:
                                    case 203:
                                    case 204:
                                    case 205:
                                    case 206:
                                    case 207:
                                        return 6;
                                    case 144:
                                    case 145:
                                    case 146:
                                    case 147:
                                    case 148:
                                    case u1.CTRL_INDEX /* 149 */:
                                    case 150:
                                    case 151:
                                    case 152:
                                    case ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS /* 153 */:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case e0.CTRL_INDEX /* 159 */:
                                    case 160:
                                    case 161:
                                    case 162:
                                    case 163:
                                    case 164:
                                    case 165:
                                    case 166:
                                    case TPPixelFormat.TP_PIX_FMT_MEDIACODEC /* 167 */:
                                    case r0.CTRL_INDEX /* 168 */:
                                    case r.CTRL_INDEX /* 169 */:
                                    case 170:
                                    case 171:
                                    case 172:
                                    case t.CTRL_INDEX /* 173 */:
                                    case 174:
                                    case 175:
                                        return 17;
                                    case 208:
                                    case 209:
                                    case 210:
                                    case 211:
                                    case 212:
                                    case 213:
                                    case com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX /* 214 */:
                                    case 215:
                                        return 14;
                                    case 216:
                                    case 217:
                                    case 218:
                                    case 219:
                                    case 220:
                                    case TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP /* 221 */:
                                    case 222:
                                    case 223:
                                    case 224:
                                    case 225:
                                    case j.CTRL_INDEX /* 226 */:
                                        return 12;
                                    default:
                                        switch (i16) {
                                            case 250:
                                                return 26;
                                            case 251:
                                                return 27;
                                            case 252:
                                                return 23;
                                            case ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR /* 253 */:
                                                return 24;
                                            case 254:
                                            case 255:
                                                return 8;
                                            case 256:
                                                return 28;
                                            default:
                                                return 0;
                                        }
                                }
                        }
                }
        }
    }

    public static int e(int i16) {
        if (i16 == 512 || i16 == 768) {
            return 1;
        }
        switch (i16) {
            case -1:
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30:
            case 33:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case s1.CTRL_INDEX /* 57 */:
            case 58:
            case a9.CTRL_INDEX /* 59 */:
            case 60:
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                return 1;
            case 26:
            case 27:
                return 3;
            case 28:
            case 31:
            case 32:
            case 34:
            case 35:
            case 36:
            case 37:
                return 2;
            default:
                switch (i16) {
                    case 68:
                    case 69:
                    case 70:
                    case 71:
                    case 72:
                    case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                    case 74:
                    case 75:
                    case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                    case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                    case u.CTRL_INDEX /* 78 */:
                    case 79:
                    case 80:
                    case 81:
                        return 1;
                    case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                    case 83:
                    case l.CTRL_INDEX /* 84 */:
                    case k2.CTRL_INDEX /* 85 */:
                    case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                    case 87:
                    case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                    case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                    case 90:
                    case PlayerException.EXCEPTION_IN_PREPARE /* 91 */:
                    case 92:
                    case PlayerException.EXCEPTION_IN_PAUSE /* 93 */:
                    case 94:
                    case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
                    case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                    case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                    case 98:
                    case 99:
                    case 100:
                    case 101:
                    case 102:
                    case 103:
                    case 104:
                    case 105:
                    case 106:
                    case 107:
                    case 108:
                    case 109:
                        return 5;
                    case 110:
                    case 111:
                    case 112:
                    case 113:
                    case 114:
                        return 4;
                    default:
                        switch (i16) {
                            case 116:
                            case 117:
                            case 118:
                            case 119:
                            case 120:
                                return 4;
                            default:
                                switch (i16) {
                                    case 123:
                                    case 124:
                                    case 125:
                                    case 126:
                                    case 127:
                                    case 128:
                                    case 129:
                                    case 130:
                                    case 131:
                                    case 132:
                                    case 133:
                                    case 134:
                                    case 135:
                                    case 136:
                                    case 137:
                                    case 138:
                                    case 139:
                                    case 140:
                                    case 141:
                                    case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                                    case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
                                    case 144:
                                    case 145:
                                    case 146:
                                    case 147:
                                    case 148:
                                    case u1.CTRL_INDEX /* 149 */:
                                    case 150:
                                    case 151:
                                    case 152:
                                    case ITPNativePlayerMessageCallback.INFO_LONG1_CLIP_EOS /* 153 */:
                                    case 154:
                                    case 155:
                                    case 156:
                                    case 157:
                                    case 158:
                                    case e0.CTRL_INDEX /* 159 */:
                                    case 160:
                                    case 161:
                                    case 162:
                                    case 163:
                                    case 164:
                                    case 165:
                                    case 166:
                                    case TPPixelFormat.TP_PIX_FMT_MEDIACODEC /* 167 */:
                                    case r0.CTRL_INDEX /* 168 */:
                                    case r.CTRL_INDEX /* 169 */:
                                    case 170:
                                    case 171:
                                    case 172:
                                    case t.CTRL_INDEX /* 173 */:
                                    case 174:
                                    case 175:
                                    case 176:
                                    case 177:
                                    case 178:
                                    case 179:
                                    case 180:
                                    case 181:
                                    case 182:
                                    case 183:
                                    case 184:
                                    case 185:
                                    case 186:
                                    case 187:
                                    case 188:
                                    case 189:
                                    case 190:
                                    case 191:
                                    case 192:
                                    case 193:
                                    case 194:
                                    case 195:
                                    case 196:
                                    case 197:
                                    case b1.CTRL_INDEX /* 198 */:
                                    case 199:
                                    case 200:
                                    case 201:
                                    case 202:
                                    case 203:
                                    case 204:
                                    case 205:
                                    case 206:
                                    case 207:
                                    case 208:
                                    case 209:
                                    case 210:
                                    case 211:
                                    case 212:
                                    case 213:
                                    case com.tencent.mm.plugin.appbrand.jsapi.bio.face.b.CTRL_INDEX /* 214 */:
                                    case 215:
                                    case 216:
                                    case 217:
                                    case 218:
                                    case 219:
                                    case 220:
                                    case TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP /* 221 */:
                                    case 222:
                                    case 223:
                                    case 224:
                                    case 225:
                                    case j.CTRL_INDEX /* 226 */:
                                        return 1;
                                    default:
                                        switch (i16) {
                                            case 250:
                                            case 251:
                                                return 6;
                                            case 252:
                                            case ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR /* 253 */:
                                                return 7;
                                            case 254:
                                                return 8;
                                            case 255:
                                                return 9;
                                            case 256:
                                                return 1;
                                            default:
                                                return 0;
                                        }
                                }
                        }
                }
        }
    }

    public static short f(int i16, int i17) {
        int i18 = i16 - i17;
        short s16 = (short) i18;
        if (i18 == s16) {
            return s16;
        }
        throw new z("Target out of range: " + le5.a.a(i18) + ", perhaps you need to enable force jumbo mode.");
    }

    public static int g(int i16, int i17) {
        if ((i16 & (-16)) != 0) {
            throw new IllegalArgumentException("bogus lowNibble");
        }
        if ((i17 & (-16)) == 0) {
            return i16 | (i17 << 4);
        }
        throw new IllegalArgumentException("bogus highNibble");
    }
}
