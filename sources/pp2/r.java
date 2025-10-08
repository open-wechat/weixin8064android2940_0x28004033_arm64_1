package pp2;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f329563a = Pattern.compile("<a>(.+?)</a>");

    /* renamed from: b, reason: collision with root package name */
    public static int f329564b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static final String f329565c = "lastGMsgID";

    /* renamed from: d, reason: collision with root package name */
    public static final int f329566d = TPMediaCodecProfileLevel.HEVCHighTierLevel62;

    /* renamed from: e, reason: collision with root package name */
    public static final int f329567e = 134217728;

    public static int a(int i16) {
        if (i16 == 1) {
            return 2;
        }
        if (i16 == 2) {
            return 3;
        }
        if (i16 == 3) {
            return 4;
        }
        if (i16 == 11) {
            return 5;
        }
        if (i16 == 18) {
            return 15;
        }
        switch (i16) {
            case 14:
                return 6;
            case 15:
                return 7;
            case 16:
                return 9;
            default:
                return -1;
        }
    }
}
