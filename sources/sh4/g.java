package sh4;

import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.Map;
import kotlin.jvm.internal.o;
import sb0.e3;
import tb0.u0;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a */
    public static final g f356484a = new g();

    public final String a(Map params) {
        o.g(params, "params");
        String strC = o1.f(10).c();
        c(params);
        StringBuffer stringBuffer = new StringBuffer("file://");
        stringBuffer.append(strC);
        stringBuffer.append("?");
        stringBuffer.append(o1.j(params));
        String string = stringBuffer.toString();
        o.f(string, "toString(...)");
        return string;
    }

    public final int b(int i16) {
        int i17 = ChatFooterPanel.f179466e;
        if (i16 == 1) {
            return 71;
        }
        if (i16 == 2) {
            return 94;
        }
        if (i16 == 3) {
            return 107;
        }
        if (i16 == 4) {
            return 110;
        }
        if (i16 == 5) {
            return 127;
        }
        if (i16 == 6) {
            return 128;
        }
        if (i16 == 7) {
            return 155;
        }
        if (i16 >= 6500 && i16 <= 6600) {
            return i16;
        }
        m2.e("MicroMsg.WebSearch.EmojiSearchUILogic", "Invalid search source scene: " + i16, null);
        return 0;
    }

    public final void c(Map map) {
        String strF = k2.f(a3.f181960a);
        o.f(strF, "getCurrentLanguage(...)");
        map.put("lang", strF);
        map.put("platform", Platform.ANDROID);
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(o1.a(10)));
        map.put(DownloadInfo.NETTYPE, o1.b());
        String CLIENT_VERSION = z.f182622g;
        o.f(CLIENT_VERSION, "CLIENT_VERSION");
        map.put("wechatVersion", CLIENT_VERSION);
        ((e3) ((u0) n0.c(u0.class))).getClass();
        float fQ = is4.a.q(a3.f181960a);
        if (fQ != 1.0f && fQ != 0.8f && fQ != 1.1f && fQ != 1.12f && fQ != 1.125f && fQ != 1.4f && fQ != 1.55f && fQ != 1.65f) {
            fQ = 1.0f;
        }
        map.put("fontRatio", String.valueOf(fQ));
    }
}
