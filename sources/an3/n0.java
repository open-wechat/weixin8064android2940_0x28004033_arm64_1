package an3;

import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class n0 {

    /* renamed from: a */
    public static final n0 f4705a = new n0();

    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final an3.j0 b(android.content.Context r17, android.os.Bundle r18, an3.v r19) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: an3.n0.b(android.content.Context, android.os.Bundle, an3.v):an3.j0");
    }

    public final void a(HashMap map, int i16) {
        map.put("lang", k2.f(a3.f181960a));
        map.put("platform", Platform.ANDROID);
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(o1.a(i16)));
        map.put(DownloadInfo.NETTYPE, o1.b());
        map.put("isClientLoading", "1");
        map.put("wechatVersion", com.tencent.mm.sdk.platformtools.z.f182622g);
        float fQ = is4.a.q(a3.f181960a);
        if (!(fQ == 1.0f)) {
            if (!(fQ == 0.8f)) {
                if (!(fQ == 1.1f)) {
                    if (!(fQ == 1.12f)) {
                        if (!(fQ == 1.125f)) {
                            if (!(fQ == 1.4f)) {
                                if (!(fQ == 1.55f)) {
                                    if (!(fQ == 1.65f)) {
                                        fQ = 1.0f;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        map.put("fontRatio", String.valueOf(fQ));
        map.put("isTeenMode", ((m44.f) ((jp1.q) bv4.n0.c(jp1.q.class))).isTeenMode() ? "1" : "0");
    }
}
