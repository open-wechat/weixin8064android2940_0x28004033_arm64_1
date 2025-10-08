package ha3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;

/* loaded from: classes9.dex */
public abstract class a {
    public static int a(String str) {
        if (MimeTypes.AUDIO_AMR_NB.equalsIgnoreCase(str)) {
            return 1;
        }
        if (MimeTypes.AUDIO_AMR_WB.equalsIgnoreCase(str)) {
            return 2;
        }
        if (MimeTypes.AUDIO_MPEG.equalsIgnoreCase(str) || "audio/mp3".equalsIgnoreCase(str)) {
            return 3;
        }
        if ("audio/mp4a-latm".equalsIgnoreCase(str) || str.startsWith(MimeTypes.AUDIO_MP4)) {
            return 4;
        }
        if ("audio/qcelp".equalsIgnoreCase(str)) {
            return 5;
        }
        if (MimeTypes.AUDIO_VORBIS.equalsIgnoreCase(str)) {
            return 6;
        }
        if (MimeTypes.AUDIO_OPUS.equalsIgnoreCase(str)) {
            return 7;
        }
        if (MimeTypes.AUDIO_ALAW.equalsIgnoreCase(str)) {
            return 8;
        }
        if (MimeTypes.AUDIO_MLAW.equalsIgnoreCase(str)) {
            return 9;
        }
        if (MimeTypes.AUDIO_RAW.equalsIgnoreCase(str)) {
            return 10;
        }
        if (MimeTypes.AUDIO_FLAC.equalsIgnoreCase(str)) {
            return 11;
        }
        if (MimeTypes.AUDIO_MSGSM.equalsIgnoreCase(str)) {
            return 12;
        }
        if (MimeTypes.AUDIO_AC3.equalsIgnoreCase(str)) {
            return 13;
        }
        if (MimeTypes.AUDIO_E_AC3.equalsIgnoreCase(str)) {
            return 14;
        }
        if ("audio/x-ms-wma".equalsIgnoreCase(str)) {
            return 15;
        }
        if ("audio/x-wav".equalsIgnoreCase(str)) {
            return 16;
        }
        return ("audio/x-ape".equalsIgnoreCase(str) || "application/x-ape".equalsIgnoreCase(str)) ? 17 : 0;
    }

    public static int b(int i16) {
        m2.j("MicroMsg.Music.MusicPlayIdKeyReport", "getMusicPlayerErrIdKey, errCode:" + i16, null);
        switch (i16) {
            case 700:
                return 45;
            case 701:
                return 48;
            case 702:
                return 39;
            case 703:
                return 40;
            case 704:
                return 41;
            case 705:
                return 42;
            case 706:
                return 43;
            case 707:
                return 44;
            default:
                return 189;
        }
    }

    public static int c(int i16) {
        m2.j("MicroMsg.Music.MusicPlayIdKeyReport", "getQQMusicPlayerErrIdKey, errCode:" + i16, null);
        if (i16 == 66) {
            return 23;
        }
        if (i16 == 67) {
            return 24;
        }
        if (i16 == 69) {
            return 25;
        }
        if (i16 == 70) {
            return 36;
        }
        if (i16 == 74) {
            return 26;
        }
        if (i16 == 80) {
            return 27;
        }
        if (i16 == 101) {
            return 28;
        }
        if (i16 == 102) {
            return 29;
        }
        if (i16 == 700) {
            return 37;
        }
        if (i16 == 701) {
            return 38;
        }
        switch (i16) {
            case 53:
                return 17;
            case 54:
                return 18;
            case 55:
                return 19;
            default:
                switch (i16) {
                    case 62:
                        return 20;
                    case 63:
                        return 21;
                    case 64:
                        return 22;
                    default:
                        switch (i16) {
                            case 500:
                                return 31;
                            case 501:
                                return 32;
                            case 502:
                                return 33;
                            case 503:
                                return 34;
                            case 504:
                                return 35;
                            default:
                                return 30;
                        }
                }
        }
    }
}
