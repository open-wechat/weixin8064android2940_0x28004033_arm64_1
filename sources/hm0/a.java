package hm0;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import oy1.e;
import wk5.i0;

/* loaded from: classes13.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final String[] f263306a;

    public a() {
        this.f263306a = new String[]{"OMX.oppo.h264.encoder"};
        String strFa = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_supported_hardcode_encoder, "", true);
        o.d(strFa);
        String[] strArr = (String[]) wk5.n0.b0(strFa, new String[]{";"}, false, 0, 6, null).toArray(new String[0]);
        this.f263306a = strArr;
        m2.j("MicroMsg.VideoCodecConfig", "supportedHardcodeEncoderList : " + strFa + "  supportedHardcodeEncoder size:" + strArr.length, null);
        if (strArr.length == 0) {
            b.f263307a = false;
        }
    }

    public final MediaCodecInfo a(String mimeType) {
        o.g(mimeType, "mimeType");
        int codecCount = MediaCodecList.getCodecCount();
        m2.j("MicroMsg.VideoCodecConfig", "numCodec:" + codecCount, null);
        for (int i16 = 0; i16 < codecCount; i16++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i16);
            if (codecInfoAt.isEncoder()) {
                StringBuilder sb6 = new StringBuilder("config to use supportedHardcodeEncoder:");
                String[] strArr = this.f263306a;
                sb6.append(Arrays.toString(strArr));
                m2.j("MicroMsg.VideoCodecConfig", sb6.toString(), null);
                for (String str : strArr) {
                    if (i0.n(codecInfoAt.getName(), str, true)) {
                        String[] supportedTypes = codecInfoAt.getSupportedTypes();
                        int length = supportedTypes.length;
                        for (int i17 = 0; i17 < length; i17++) {
                            m2.j("MicroMsg.VideoCodecConfig", "hardcodeEncoder: " + codecInfoAt.getName() + "  type:" + supportedTypes[i17], null);
                            if (i0.n(supportedTypes[i17], mimeType, true)) {
                                b.f263307a = true;
                                return codecInfoAt;
                            }
                        }
                        m2.j("MicroMsg.VideoCodecConfig", "selectCodec from hardcodeEncoder " + strArr + ": " + codecInfoAt.getName(), null);
                    }
                }
            }
        }
        for (int i18 = 0; i18 < codecCount; i18++) {
            MediaCodecInfo codecInfoAt2 = MediaCodecList.getCodecInfoAt(i18);
            if (codecInfoAt2.isEncoder()) {
                String[] supportedTypes2 = codecInfoAt2.getSupportedTypes();
                int length2 = supportedTypes2.length;
                for (int i19 = 0; i19 < length2; i19++) {
                    m2.j("MicroMsg.VideoCodecConfig", "selectCodec:  " + codecCount + "  type: " + supportedTypes2[i19], null);
                    if (i0.n(supportedTypes2[i19], mimeType, true)) {
                        return codecInfoAt2;
                    }
                }
            }
        }
        return null;
    }
}
