package ps2;

import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f330551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar) {
        super(1);
        this.f330551d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        os2.a state = (os2.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof os2.b)) {
            this.f330551d.getClass();
            HashMap map = new HashMap();
            map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "10000");
            String strF = k2.f(a3.f181960a);
            kotlin.jvm.internal.o.f(strF, "getCurrentLanguage(...)");
            map.put("lang", strF);
            map.put("platform", Platform.ANDROID);
            map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(o1.f(9).b()));
            map.put(DownloadInfo.NETTYPE, o1.b());
            String CLIENT_VERSION = com.tencent.mm.sdk.platformtools.z.f182622g;
            kotlin.jvm.internal.o.f(CLIENT_VERSION, "CLIENT_VERSION");
            map.put("wechatVersion", CLIENT_VERSION);
            map.put("nativeHeight", "0");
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
            map.put("sessionId", String.valueOf(es2.p.f223687c));
            es2.p.f223688d = es2.n.g(3);
            map.put("entranceExptValue", "2");
            map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "103");
            map.put("sessionId", "" + es2.p.f223688d);
            map.put("subSessionId", "" + es2.p.f223687c);
            StringBuffer stringBuffer = new StringBuffer("file://");
            stringBuffer.append(o1.f(9).l());
            stringBuffer.append("/app.html?");
            stringBuffer.append(o1.j(map));
            m2.j(d05.o.TAG, "getHotSearchUrl\uff0c rawurl, urlBuffer.toString() = " + ((Object) stringBuffer), null);
            String string = stringBuffer.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            state.f322119e = string;
        }
        return oh5.f0.f319900a;
    }
}
