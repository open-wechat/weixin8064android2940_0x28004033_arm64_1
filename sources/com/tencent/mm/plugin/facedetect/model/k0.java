package com.tencent.mm.plugin.facedetect.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes7.dex */
public abstract class k0 {
    public static int a(int i16) {
        if (i16 < 90000 && i16 != 0) {
            m2.j("MicroMsg.FaceJSAPITranslateCenter", "hy: server error. not translate", null);
            return i16;
        }
        if (i16 > 90099) {
            m2.j("MicroMsg.FaceJSAPITranslateCenter", "hy: already translated", null);
            return i16;
        }
        if (i16 == 0) {
            return 0;
        }
        if (i16 == 90013) {
            return 90102;
        }
        switch (i16) {
            case CodecError.FLUSH_CODECEXCEPTION /* 90001 */:
                break;
            case 90002:
            case 90003:
            case 90004:
            case 90005:
            case 90006:
                break;
            default:
                switch (i16) {
                    case 90008:
                    case 90009:
                    case 90010:
                        break;
                    case 90011:
                        break;
                    default:
                        switch (i16) {
                            case 90015:
                                break;
                            case 90016:
                                break;
                            case 90017:
                                break;
                            default:
                                switch (i16) {
                                }
                        }
                }
        }
        return i16;
    }
}
