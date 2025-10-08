package j42;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;

/* loaded from: classes9.dex */
public abstract class y {
    public static final int a(int i16) {
        if (i16 == 1) {
            return 0;
        }
        if (i16 == 2) {
            return 1;
        }
        switch (i16) {
            case 4:
                return 2;
            case 128:
                return 4;
            case 256:
                return 10;
            case 512:
                return 5;
            case 1024:
                return 6;
            case 2048:
                return 7;
            case 4096:
                return 8;
            case 8192:
                return 14;
            case 33280:
                return 17;
            case 33536:
                return 21;
            case 73729:
                return 30;
            case 131072:
                return 18;
            case 196608:
                return 19;
            case 1048576:
                return 23;
            case ErrorCode.YT_SDK_PARAM_ERROR /* 3145728 */:
                return 31;
            case 4194304:
                return 29;
            case 5242880:
                return 32;
            case 8388608:
                return 34;
            case TPMediaCodecProfileLevel.HEVCMainTierLevel62 /* 16777216 */:
                return 35;
            case TPMediaCodecProfileLevel.HEVCHighTierLevel62 /* 33554432 */:
                return 36;
            default:
                return 3;
        }
    }

    public static final int b(int i16) {
        if (i16 == 1) {
            return 18;
        }
        if (i16 == 2) {
            return 16;
        }
        if (i16 == 3) {
            return ((Number) a20.f118939a.L().p()).intValue() == 1 ? 155 : 17;
        }
        if (i16 == 4) {
            return 20;
        }
        if (i16 != 35) {
            return -1;
        }
        return com.tencent.mm.plugin.appbrand.jsapi.nfc.t.CTRL_INDEX;
    }

    public static final y2 c(int i16) {
        return i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 35 ? y2.USERINFO_FINDER_TIMELINE_ALL_LASTBUF_STRING_SYNC : y2.USERINFO_FINDER_TIMELINE_LBS_SAMECITY_LASTBUF_STRING_SYNC : y2.USERINFO_FINDER_TIMELINE_MACHINE_LASTBUF_STRING_SYNC : y2.USERINFO_FINDER_TIMELINE_FOLLOW_LASTBUF_STRING_SYNC : y2.USERINFO_FINDER_TIMELINE_LBS_LASTBUF_STRING_SYNC : y2.USERINFO_FINDER_TIMELINE_FRIEND_LASTBUF_STRING_SYNC : y2.USERINFO_FINDER_TIMELINE_ALL_LASTBUF_STRING_SYNC;
    }

    public static final int d(int i16) {
        if (i16 == 0) {
            return 1;
        }
        if (i16 == 1) {
            return 512;
        }
        if (i16 == 2) {
            return 1024;
        }
        if (i16 == 3) {
            return 2048;
        }
        if (i16 != 4) {
            return i16 != 35 ? i16 != 1001 ? 1 : 33024 : TPMediaCodecProfileLevel.HEVCHighTierLevel62;
        }
        return 4096;
    }
}
