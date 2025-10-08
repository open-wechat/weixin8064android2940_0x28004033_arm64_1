package hl1;

import com.tencent.mm.plugin.appbrand.jsapi.contact.j;
import com.tencent.thumbplayer.api.TPOptionalID;
import x61.a1;
import x61.z0;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f263152a = new f();

    public final void a(int i16) {
        int i17;
        if (i16 != 99) {
            switch (i16) {
                case 0:
                    i17 = 220;
                    break;
                case 1:
                    i17 = TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP;
                    break;
                case 2:
                    i17 = 222;
                    break;
                case 3:
                    i17 = 223;
                    break;
                case 4:
                    i17 = 224;
                    break;
                case 5:
                    i17 = 225;
                    break;
                case 6:
                    i17 = j.CTRL_INDEX;
                    break;
                case 7:
                    i17 = 229;
                    break;
                case 8:
                    i17 = a1.CTRL_INDEX;
                    break;
                case 9:
                    i17 = z0.CTRL_INDEX;
                    break;
                default:
                    i17 = -1;
                    break;
            }
        } else {
            i17 = 227;
        }
        if (i17 != -1) {
            ql3.f.INSTANCE.t(1454L, i17, 1L);
        }
    }
}
