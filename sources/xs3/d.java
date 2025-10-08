package xs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import di5.l;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f427499a = new d();

    /* renamed from: b, reason: collision with root package name */
    public static final u2 f427500b = new u2(10);

    /* renamed from: c, reason: collision with root package name */
    public static final l f427501c = c.f427498d;

    public static final boolean a(d dVar, String str) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("access$shouldPreloadWebView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
        dVar.getClass();
        SnsMethodCalculate.markStartTimeMs("shouldPreloadWebView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
        boolean z16 = false;
        z16 = false;
        z16 = false;
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("shouldPreloadWebView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
        } else {
            Map mapC = da.c(str, "adCanvasInfo", null);
            if (mapC == null || mapC.isEmpty()) {
                m2.s("PreloadSnsAdHelper", "invalid landingpages xml", null);
                SnsMethodCalculate.markEndTimeMs("shouldPreloadWebView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
            } else {
                b bVar = new b();
                bVar.b(0);
                bVar.a(x8.D1((String) mapC.get(".adCanvasInfo.type"), 0));
                bVar.c(x8.D1((String) mapC.get(".adCanvasInfo.subtype"), 0));
                int i16 = 0;
                loop0: while (true) {
                    bVar.b(1);
                    String str3 = ".adCanvasInfo.PageList.Page";
                    if (i16 != 0) {
                        str3 = ".adCanvasInfo.PageList.Page" + i16;
                    }
                    if (mapC.containsKey(str3 + ".componentItemList.componentItem.type")) {
                        bVar.a(x8.D1((String) mapC.get(str3 + ".type"), z16 ? 1 : 0));
                        bVar.c(x8.D1((String) mapC.get(str3 + ".subType"), z16 ? 1 : 0));
                        SnsMethodCalculate.markStartTimeMs("getCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
                        int i17 = bVar.f427496b;
                        SnsMethodCalculate.markEndTimeMs("getCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
                        if (i17 == 82) {
                            m2.j("PreloadSnsAdHelper", "get webView type!", null);
                            SnsMethodCalculate.markEndTimeMs("shouldPreloadWebView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                            break;
                        }
                        String str4 = str3 + ".componentItemList.componentItem";
                        bVar.b(2);
                        int i18 = 0;
                        while (true) {
                            if (i18 == 0) {
                                str2 = str4;
                            } else {
                                str2 = str4 + i18;
                            }
                            if (!mapC.containsKey(str2 + ".type")) {
                                break;
                            }
                            String str5 = str4;
                            bVar.a(x8.D1((String) mapC.get(str2 + ".type"), 0));
                            bVar.c(x8.D1((String) mapC.get(str2 + ".subType"), 0));
                            SnsMethodCalculate.markStartTimeMs("getCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
                            int i19 = bVar.f427496b;
                            SnsMethodCalculate.markEndTimeMs("getCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
                            if (i19 == 82) {
                                m2.j("PreloadSnsAdHelper", "get webView type!", null);
                                SnsMethodCalculate.markEndTimeMs("shouldPreloadWebView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                                break loop0;
                            }
                            i18++;
                            str4 = str5;
                        }
                    } else {
                        bVar.b(2);
                        Iterator it = mapC.entrySet().iterator();
                        while (it.hasNext()) {
                            String str6 = (String) ((Map.Entry) it.next()).getKey();
                            if (str6 != null) {
                                Pattern patternCompile = Pattern.compile("[\\s\\S]*\\.componentItem[0-9]*\\.type$");
                                o.f(patternCompile, "compile(...)");
                                if (patternCompile.matcher(str6).matches()) {
                                    Object objR = i0.r(str6, ".type", ".subType", z16);
                                    bVar.a(x8.D1((String) mapC.get(str6), z16 ? 1 : 0));
                                    bVar.c(x8.D1((String) mapC.get(objR), z16 ? 1 : 0));
                                    SnsMethodCalculate.markStartTimeMs("getCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
                                    int i26 = bVar.f427496b;
                                    SnsMethodCalculate.markEndTimeMs("getCompType", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper$TypeTriple");
                                    if (i26 == 82) {
                                        m2.j("PreloadSnsAdHelper", "get webView type!", null);
                                        SnsMethodCalculate.markEndTimeMs("shouldPreloadWebView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                        SnsMethodCalculate.markEndTimeMs("shouldPreloadWebView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
                    }
                    i16++;
                    z16 = false;
                }
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$shouldPreloadWebView", "com.tencent.mm.plugin.sns.ad.landingpage.helper.preload.PreloadSnsAdHelper");
        return z16;
    }
}
