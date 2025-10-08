package rj1;

import android.content.Context;
import android.util.Base64;
import bu0.x2;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.wechat.mm.biz.l2;
import cv.a3;
import java.util.LinkedList;
import java.util.Map;
import rg0.j1;
import wq4.v86;
import yt.p2;

/* loaded from: classes8.dex */
public final class i implements so4.a {

    /* renamed from: b */
    public static final d f346489b = new d(null);

    /* renamed from: c */
    public static boolean f346490c = true;

    /* renamed from: a */
    public final oh5.g f346491a = oh5.h.a(e.f346476d);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        LinkedList linkedList;
        LinkedList linkedList2;
        int size = 0;
        size = 0;
        if (strArr != null && kotlin.jvm.internal.o.b("//biz", strArr[0])) {
            if (kotlin.jvm.internal.o.b("openrectimeline", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineOpenStatus", x8.O(strArr[2], -1));
                b().getClass();
                return true;
            }
            boolean zB = kotlin.jvm.internal.o.b("openfluttertimeline", strArr[1]);
            d dVar = f346489b;
            if (zB && strArr.length > 2) {
                b().x("BizTimeLineOpenFlutter", x8.O(strArr[2], -1));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("openflutterAfftimeline", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineUserAff", x8.O(strArr[2], -1));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("recFeed", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineRecFeedStatus", x8.O(strArr[2], -1));
                b().getClass();
                return true;
            }
            if (kotlin.jvm.internal.o.b("finderLive", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineFinderLiveStatus", x8.O(strArr[2], -1));
                b().getClass();
                return true;
            }
            if (kotlin.jvm.internal.o.b("biztlbold", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineTitleBold", x8.O(strArr[2], -1));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("showbottomnav", strArr[1]) && strArr.length > 2) {
                r4.H("WebViewUIShowBottom").x("WebViewUIShowBottomNav", x8.O(strArr[2], -1));
                return true;
            }
            if (kotlin.jvm.internal.o.b("adautotest", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineAdOpen", x8.O(strArr[2], -1));
                b().x("BizTimeLineAdTestMode", x8.O(strArr[3], -1));
                b().x("BizAdInsertPos", x8.O(strArr[4], -1));
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("autoreboot", strArr[1]) && strArr.length > 2) {
                f346490c = x8.O(strArr[2], -1) == 1;
                return true;
            }
            if (kotlin.jvm.internal.o.b("deleteolddata", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineDeleteOldData", x8.O(strArr[2], -1));
                b().getClass();
                return true;
            }
            Map mapC = null;
            if (kotlin.jvm.internal.o.b("addPayAlbum", strArr[1]) && strArr.length > 2) {
                byte[] bArrDecode = Base64.decode(strArr[2], 2);
                kotlin.jvm.internal.o.f(bArrDecode, "decode(...)");
                String str2 = new String(bArrDecode, wk5.c.f393260a);
                int I = wk5.n0.I(str2, "<sysmsg", 0, false, 6, null);
                if (I != -1) {
                    String strSubstring = str2.substring(I);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    mapC = da.c(strSubstring, "sysmsg", null);
                    if (mapC == null) {
                        m2.e("//biz", "XmlParser values is null, msgContent %s", str2);
                        return true;
                    }
                }
                xi1.o.f424010a.b(mapC, str2);
                return true;
            }
            if (kotlin.jvm.internal.o.b("paySuccess", strArr[1]) && strArr.length > 2) {
                byte[] bArrDecode2 = Base64.decode(strArr[2], 2);
                kotlin.jvm.internal.o.f(bArrDecode2, "decode(...)");
                Map mapC2 = da.c(new String(bArrDecode2, wk5.c.f393260a), "sysmsg", null);
                bk1.a aVar = bk1.a.f16586a;
                kotlin.jvm.internal.o.d(mapC2);
                aVar.c(mapC2);
                return true;
            }
            if (kotlin.jvm.internal.o.b("profileCrash", strArr[1]) && strArr.length > 2) {
                r4.M("ProfileCrashCheck").x("testCrash", x8.O(strArr[2], 1));
                return true;
            }
            if (kotlin.jvm.internal.o.b("updateAppInfo", strArr[1]) && strArr.length > 2) {
                String str3 = strArr[2];
                if (x8.K0(str3)) {
                    return true;
                }
                ((rd5.t0) rd5.t0.f344539d).h(new g(str3), "GetAppInfoASyncThread");
                return true;
            }
            if (kotlin.jvm.internal.o.b("resortbizmsgcheck", strArr[1]) && strArr.length > 2) {
                int iO = x8.O(strArr[2], 1);
                b().x("BizTimeLineReSortMsgCheck", iO);
                b().getClass();
                com.tencent.wechat.mm.biz.c0 c0VarC = a3.f206169a.c();
                if (c0VarC != null) {
                    c0VarC.m(iO != 1 ? 1 : 0);
                }
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("recycleCardCheck", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineRecycleCardCheck", x8.O(strArr[2], 1));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("updateCard", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineUpdateCard", x8.O(strArr[2], 1));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("showdigest", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineShowDigest", x8.O(strArr[2], -1));
                b().getClass();
                return true;
            }
            if (kotlin.jvm.internal.o.b("oftenread", strArr[1]) && strArr.length > 2) {
                x8.O(strArr[2], -1);
                xi1.a0 a0Var = xi1.a0.f423968a;
                return true;
            }
            if (kotlin.jvm.internal.o.b("videochannel", strArr[1]) && strArr.length > 2) {
                x8.O(strArr[2], -1);
                xi1.a0 a0Var2 = xi1.a0.f423968a;
                return true;
            }
            if (kotlin.jvm.internal.o.b("sl", strArr[1]) && strArr.length > 2) {
                r4.H("bizCommand").x("sameLayerOpen", x8.O(strArr[2], -1));
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("adtest", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineAdTestMode", x8.O(strArr[2], 0));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("setadquata", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineHardcodeAdQuota", x8.O(strArr[2], 0));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("setadexposecount", strArr[1]) && strArr.length > 2) {
                int iO2 = x8.O(strArr[2], 0);
                com.tencent.mm.storage.u uVarAa = x2.aa();
                uVarAa.getClass();
                ((rd5.t0) rd5.t0.f344539d).g(new com.tencent.mm.storage.t(uVarAa, iO2));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("forbidDeleteCanvasFromJS", strArr[1]) && strArr.length > 2) {
                b().C("forbidDeleteCanvasFromJS", x8.O(strArr[2], 0) == 1);
                b().getClass();
                return true;
            }
            if (kotlin.jvm.internal.o.b("testAdCrashEnv", strArr[1]) && strArr.length > 2) {
                b().C("testAdCrashEnv", x8.O(strArr[2], 0) == 1);
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("clearTestAdCrash", strArr[1])) {
                ((r4) ((y3) ((oh5.n) xi1.a0.f423970c).getValue()).i()).clear();
                return true;
            }
            if (kotlin.jvm.internal.o.b("adtestext", strArr[1]) && strArr.length > 2) {
                r4.M("brandService").A("BizTimeLineAdTestExtInfo", strArr[2]);
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("adtestaction", strArr[1]) && strArr.length > 2) {
                ((f0) ((sj1.u) j1.s(sj1.u.class))).e("wxa06c02b5c00ff39b", null, "adTestExtAction", "data:" + strArr[2]);
                return true;
            }
            if (kotlin.jvm.internal.o.b("ad", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineAdOpen", x8.O(strArr[2], 0));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("adprefetch", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineAdPrefetcherOpen", x8.O(strArr[2], 0));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("adInsertPos", strArr[1]) && strArr.length > 2) {
                b().x("BizAdInsertPos", x8.O(strArr[2], 3));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("clearadexposetime", strArr[1])) {
                r4.M("biz_timeline_ad").y("BizLastExposeAdTime", 0L);
                return true;
            }
            if (kotlin.jvm.internal.o.b("clearadexposecount", strArr[1])) {
                x2.aa().x0();
                return true;
            }
            if (kotlin.jvm.internal.o.b("clearpkg", strArr[1])) {
                ih4.z.f270130a.c(true);
                return true;
            }
            if (kotlin.jvm.internal.o.b("adpreview", strArr[1]) && strArr.length > 2) {
                r4.H("WebCanvasStorage").x("BizTimeLineAdPkgPreviewMode", x8.O(strArr[2], 0));
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("test", strArr[1]) && strArr.length > 2) {
                b().x("BizTimeLineTestMode", x8.O(strArr[2], 0));
                b().getClass();
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("checkfinderreddot", strArr[1])) {
                com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
                zVar.b();
                v86 v86VarA = nk1.a.a();
                if (v86VarA != null && (linkedList2 = v86VarA.f412341d) != null) {
                    zVar.q(linkedList2);
                }
                co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Success!", 1).show();
                return true;
            }
            if (kotlin.jvm.internal.o.b("addfinderreddot", strArr[1])) {
                dVar.a();
                return true;
            }
            if (kotlin.jvm.internal.o.b("mockInsertAdCanvas", strArr[1])) {
                com.tencent.wechat.mm.biz.r0 r0VarB = a3.f206169a.b();
                if (r0VarB != null) {
                    r0VarB.c(1, "frameSetName-" + System.currentTimeMillis(), "frameSetData-" + System.currentTimeMillis());
                }
                return true;
            }
            if (kotlin.jvm.internal.o.b("setAdRequestInfo", strArr[1])) {
                com.tencent.wechat.mm.biz.r0 r0VarB2 = a3.f206169a.b();
                if (r0VarB2 != null) {
                    r0VarB2.e("adFetchControl-" + System.currentTimeMillis(), "adFetchInfo-" + System.currentTimeMillis());
                }
                return true;
            }
            if (kotlin.jvm.internal.o.b("getAllDynamicCardInfo", strArr[1])) {
                com.tencent.wechat.mm.biz.r0 r0VarB3 = a3.f206169a.b();
                l2 l2VarB = r0VarB3 != null ? r0VarB3.b(1) : null;
                StringBuilder sb6 = new StringBuilder("getAllDynamicCardInfo size = ");
                if (l2VarB != null && (linkedList = l2VarB.f203293d) != null) {
                    size = linkedList.size();
                }
                sb6.append(size);
                m2.j("MicroMsg.BizProcessorCommand", sb6.toString(), null);
                return true;
            }
            if (kotlin.jvm.internal.o.b("flutterFlingFactor", strArr[1]) && strArr.length > 3) {
                b().w("flingFriction", x8.K(strArr[2], 0.01f));
                b().w("minFlingVelocityFactor", x8.K(strArr[3], 5.0f));
                dVar.b();
                return true;
            }
            if (kotlin.jvm.internal.o.b("videofetchdebug", strArr[1])) {
                xi1.a0.f423974g = true;
                m2.j("MicroMsg.BizProcessorCommand", "mpManifestPath=" + ((String) ((oh5.n) xi1.a0.f423973f).getValue()), null);
                return true;
            }
            if (kotlin.jvm.internal.o.b("clearsubscribemsg", strArr[1])) {
                ((p50.h) ((q50.e) bv4.n0.c(q50.e.class))).getClass();
                sw0.h.f359397a.a();
                return true;
            }
            if (kotlin.jvm.internal.o.b("clearimg", strArr[1])) {
                ((rd5.t0) rd5.t0.f344539d).g(h.f346487d);
                return true;
            }
            if (kotlin.jvm.internal.o.b("gamejs", strArr[1]) && strArr.length > 2) {
                if (kotlin.jvm.internal.o.b(strArr[2], "null")) {
                    b().remove("GameCenterJsPath");
                } else {
                    b().A("GameCenterJsPath", strArr[2]);
                    b().getClass();
                }
                return true;
            }
            if (kotlin.jvm.internal.o.b("mbad", strArr[1]) && kotlin.jvm.internal.o.b("mock", strArr[2])) {
                ((av.b) ((p2) bv4.n0.c(p2.class))).da(1, "mock_ad_card_pic_" + System.currentTimeMillis(), "{\"isMock\":true,\"ad_desc\":\"\",\"ad_height\":0,\"ad_posid\":\"4031112715115510\",\"ad_token\":\"0034a231174155d717b9648aeb6ace913e8a9dd2c769f22549e4bb5aeaaeccc178adc1f843c6612ce1009620378f6b64\",\"ad_width\":0,\"aid\":\"379120646\",\"apurl\":\"http://ad.wx.com:12638/cgi-bin/exposure?viewid=AQOhQ%2FjtcpZ4OIAHJbKj1yeMDtOV%2F%2Fi9%2B2OzcUqzEAar8IMDi%2FXOzpehZxJW2%2B7sW6QWuBx7tcaCF6uGxLwEETBg0%2FzSilHuBjNuQ2vzgyMfnKCsTGCHo2Cl22tEH5ps979sKkr25LENWUmtrMnorDifV0Cqv8pSJNrlcV3FXJnjcWcMGp3UgIso0GedV7E6TVoTErws9kLgOEMFDkJVXbRTbiD5Uotb6t6tSqYeijLW027LV7nYaSQEgwQpDC54qI9CKNctloKHiQLE7YlPpmTt4ynMMU5CWAb2SccwvbKu1Gsd5tbbvPFXh2cLltrx6FqABESJQcENncPpY5wYMCPwQKGYs3SZWYO25XOGTJ4R3DjM4%2FS%2FPvIVwhD1BXzp5mgqLM28I4h%2FCUh%2B9FKDUJGCaAWeDfhLV64SM5pXESgt86X2EDUN97G9IuxPLX6a2wzD%2FAdSfgLf6Fxjyfs5aoy6xjFdMKnGEO3S03k52hDoF8MCJG5dPdfmwOiGeE8%2FmCOhCDymFeUIW6v80ZVWxiF0hfzDI6bkUgow02fP0L5D3X87KUzchV3CTYhEmrAIxdmmTTOPkRB96tsxxaNuwtOs3EgGFDE3oXjJpwT%2BRHcKy5LLP1LoGL1WfNbPC5x0wriD0B9gGD6T3yK2U%2Fxsfbfrsan2ihv7jNyMeVQhS%2BqanEgknhhoInq%2FYnublI6PZoYLo7tjFU0l4MGmv7bt3hBuba%2Bh5J0Iq8rFM5I3HsTyPHc9PcMpTIxN6K3RpGR1WJjOtUewxpk1fMEDUqIyAERYLiFvSMk32FxzfdmcHrcjBn6XcJymGzEgw4CdN6skKLsdI%2F7odU%2FFcpB8UWIkNoLsv4WWvqcCgLS0zqXCVhPA5I35G5le1h41mAon%2F4BfWnPfJDQfTvz4s0BqzSvBZVfg6Y81Xuqo0gHWhQIEC5VFWBE8%2BbcUA%2BvG6Y4%2Bs4tOUE5zCh2LcUsqntzWlHTXozqHvEqinpzclEdERLgNz9SBwBaoNzWjBRn9wIDDlXJ3xADxzf5Zb8ojWhIvAEGgVnOzxFLI4Ki4BNa2azGrc3Tjjm9Fprc5HoQGbK5lBTelpbP0zQtlnhXwL%2F9LryXh9kcJpnG2GcEk2SmbRDvY%2Fcg1QqgH56qP8O2hLCGH1Paim1cIJZ6iCkZSUx5edaFUsNvl1TvocsnUfoXExapWJAL8uAei8OcWtx3UF3la7MiuCDW%2BEi4jhIhc5S4ZsyyPvPQFiPp%2BKm2HSGiJlzsDvoLvrmOMnaYRlELOAEJGoMIwgIeFsyXZoYVDPWH9PUU9DNdWeWzFvRx4RV9hFhfkuQkNsjdtkEMNvUn%2BUBTO0fhZG70MtOSZ1gNBeSrDfQlR1vrBbYa61nJipKl79JZKy4JTLWk8fHQ5W4uoa0eaj4qO7DPuMsxSZVzBoUKLIGkCppJNGcHDDsum5Wp9TkofI2844h2ZKH3ylbNeq77U5X5iI7KOc7csa%2BSxEaMzkWW%2BEwaSdr8wXxAyRQ8pV8lE5o76YIFjUC3Q1tljehMfBUd1Ybd2mAldtnR2gAGc1X35Juv%2BjOQ6Pa71TJzTF8KlURENI9E22G7UiSGf4b0Tm0koB%2FNIzyIzzek0gJaDnTNYAUcLYxuJRr%2F8%2F1Q7NYJEYNywk%2F4Db3bccF%2B7JjGTfADPx96QpypKeccJJgd%2BmEYAx2oD2nmMpCCQ69yHKqxkZ4MFFWs3Z3Et7rauSmI7zbsz5PyKSW8GbusBlz7FH2DRIKOVGmJSFFRZDHp2x5nRbEV1Ynh3tjct2DG7V6lYCIwhQ0Bt3nM%2BbuR5njNBsD2w2GmcGYi%2FEKEZZjH4hqSyao0RTK9msEDNFCJRD7KejKaOoM6hVa3dtnhw1nPF0nh78B9XKMvgqteuK77jRt3QrTEAweK7apaf%2BzNduJWQy6GJzENNAuqc%2B0WtXmA4fwlgBTVddVNftiNupNvWk78TgNwUT8fVp8SZa1t91JNpA3750XCtwTwjm1X%2B7go0usrrqu%2Bl1dQqpS6CxZYffqQBPtcooskJdxwYhOkQHE3qeTRFSBI8YNQs11AF6kbyBhKSeOZhEIGLvetxt8H7jBUKjya3py9QaKSHy8fI6iF8NSpustvmyiF3StboswdtiVHEq5B505XV88FAo0ZN0EHLGem0l6Q4%2F%2FSanYgVUIfGbZXIBo7u0QzFL19zoR6CpNiszLBJYCs%3D&is_use_unify_report=1\",\"biz_appid\":\"wx69618ae091cf2c76\",\"biz_info\":{\"biz_uin\":3094043316,\"head_img\":\"http://wx.qlogo.cn/mmhead/Q3auHgzwzM6ZJ2vDpsGQf7L1Y69AHjiaVxiblHibrC984BxIeII705dvA/0\",\"nick_name\":\"\u5feb\u4e50\u6d4b\u8bd5123\",\"signature\":\"\u54c1\u9999\u5802\u591c\u52e4\u75c5\u680b\u7f8e\u5986\u5934\u6761\u65d7\u4e0bTV\u76f4\u64ad\u5e73\u53f0\uff0c\u7f8e\u5986\u884c\u4e1a\u9886\u5148\u7684\u89c6\u9891\u76f4\u64ad\u5e73\u53f0\uff0c\u5f00\u542f\u884c\u4e1a\u79fb\u52a8\u4e92\u8054\u8425\u9500\u65b0\u6a21\u5f0f \uff01\u65b0\u54c1\u53d1\u5e03\u76f4\u64ad\u3001\u5e74\u5ea6\u5e86\u5178\u76f4\u64ad\u3001\u62db\u5546\u8bba\u575b\u76f4\u64ad\u3001\u57f9\u8bad\u6d3b\u52a8\u76f4\u64ad\u7b49\uff0c\u6253\u9020\u4ece\u672a\u6709\u8fc7\u7684\u8425\u9500 \u4f53\u9a8c\uff01\u76f4\u64ad\uff1a15920578029\",\"user_name\":\"gh_1e80bb81a1d2\"},\"biz_timeline_ad_data\":{\"ad_pos\":2,\"frame_set_name\":\"ad_card379120646_wx0t7hhsygquwwc200_127\"},\"button_action\":\"{\\\"button_text\\\":\\\"\u8fdb\u5165\u5c0f\u6e38\u620f\\\",\\\"jump_type\\\":6,\\\"jump_url\\\":\\\"?weixinadkey=c1ebee9aa88f7344b19fb871bbbb22c5e50e98e6a169d24871bdc0b4c3db7be01d8e0595bd7a536ad28a30118cff1b8f&wx_aid=379120646&wx_traceid=wx0t7hhsygquwwc200&gdt_vid=wx0t7hhsygquwwc200&weixinadinfo=379120646.wx0t7hhsygquwwc200.0.1\\\",\\\"text_type\\\":0}\",\"crt_exp_info\":\"\",\"crt_exp_tid\":0,\"crt_info\":\"[{\\\"image_url\\\":\\\"http://wxsnsdythumb.wxs.qq.com/141/20204/snscosdownload/SH/reserved/5fcedc77000a731d00000000a96845090000008d00004eec?m=f62b33bbbc08ab1419528b808f0ab6a3&ck=f62b33bbbc08ab1419528b808f0ab6a3\\\",\\\"thumb_url\\\":\\\"http://wxsnsdythumb.wxs.qq.com/141/20204/snscosdownload/SH/reserved/5fcedc77000a731d00000000a96845090000008d00004eec?m=f62b33bbbc08ab1419528b808f0ab6a3&ck=f62b33bbbc08ab1419528b808f0ab6a3\\\",\\\"height\\\":540,\\\"width\\\":960,\\\"size\\\":48069,\\\"image_md5\\\":\\\"f62b33bbbc08ab1419528b808f0ab6a3\\\",\\\"materialId\\\":\\\"268403379\\\",\\\"card_info\\\":{\\\"head_desc_type\\\":2,\\\"description\\\":\\\"\u597d\u53cb\u5728\u73a9\u6807\u7b7e\\\",\\\"mp_tag_type\\\":1,\\\"pure_color_url\\\":\\\"http://wxsnsdythumb.wxs.qq.com/109/20204/snsvideodownload?m=a20c345085306b175090c34f3b509315&filekey=3033020101041f301d02016d040253480410a20c345085306b175090c34f3b50931502023b6f040d00000004627466730000000131&hy=SH&storeid=32303230313230383134343133353030303962633530313336666664393335353037396430393030303030303664&bizid=1023\\\",\\\"material_blur_url\\\":\\\"http://wxsnsdythumb.wxs.qq.com/109/20204/snsvideodownload?m=d5c43c43de30506fa463c69319c1ae3f&filekey=30340201010420301e02016d040253480410d5c43c43de30506fa463c69319c1ae3f020303c010040d00000004627466730000000131&hy=SH&storeid=32303230313230383134343133353030306131353739313336666664393335353037396430393030303030303664&bizid=1023\\\",\\\"thumb\\\":\\\"http://wx.qlogo.cn/mmhead/Q3auHgzwzM5BibVJ1hOJwLPzQwGkCzgpXxjBB9xASIFNgDv3jop87hA/0\\\",\\\"title\\\":\\\"\u6700\u5f3a\u5f39\u4e00\u5f39\\\"}}]\",\"crt_size\":\"998\",\"dest_type\":6,\"ext_back_comm\":\"{\\\"pctr\\\":0.019999999553,\\\"uid\\\":\\\"95918\\\",\\\"check_ad_info\\\":\\\"{\\\\\\\"ecpm\\\\\\\":4859.99951171875}\\\",\\\"ad_template_info\\\":\\\"{\\\\\\\"type\\\\\\\":\\\\\\\"root\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"adRoot\\\\\\\",\\\\\\\"tplConfig\\\\\\\":{\\\\\\\"tlBizMbPkgVersion\\\\\\\":\\\\\\\"0.0.1\\\\\\\"},\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"data\\\\\\\":{\\\\\\\"viewableArea\\\\\\\":0.5,\\\\\\\"flattenLayer\\\\\\\":true},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"block\\\\\\\",\\\\\\\"position\\\\\\\":\\\\\\\"relative\\\\\\\",\\\\\\\"paddingLeft\\\\\\\":8,\\\\\\\"paddingRight\\\\\\\":8,\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}},\\\\\\\"body\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\"}}},\\\\\\\"events\\\\\\\":{}},\\\\\\\"children\\\\\\\":[{\\\\\\\"type\\\\\\\":\\\\\\\"popup\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"feedbackPopup\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"data\\\\\\\":{\\\\\\\"mask\\\\\\\":true,\\\\\\\"maskColor\\\\\\\":\\\\\\\"#000000\\\\\\\",\\\\\\\"maskOpacity\\\\\\\":0.2,\\\\\\\"popupWidth\\\\\\\":300,\\\\\\\"popupHeight\\\\\\\":239,\\\\\\\"popupLeftExpr\\\\\\\":\\\\\\\"#add(#get(#getVar('popupInfo'), 'left'), 8)\\\\\\\",\\\\\\\"popupTopExpr\\\\\\\":\\\\\\\"#add(#get(#getVar('popupInfo'), 'top'), #get(#getVar('popupInfo'), 'height'))\\\\\\\"}},\\\\\\\"children\\\\\\\":[{\\\\\\\"type\\\\\\\":\\\\\\\"feedbackDialog\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"feedbackDialog\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1}}]},{\\\\\\\"type\\\\\\\":\\\\\\\"feedback\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"adFeedback\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":3,\\\\\\\"data\\\\\\\":{\\\\\\\"_bubbleEvent\\\\\\\":false,\\\\\\\"feedbackIconExpr\\\\\\\":\\\\\\\"$const.darkMode ? 'resources\\\\/arrow_down_dark.png' : 'resources\\\\/arrow_down.png'\\\\\\\"},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"padding\\\\\\\":\\\\\\\"8 0\\\\\\\",\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"flexDirection\\\\\\\":\\\\\\\"row\\\\\\\",\\\\\\\"justifyContent\\\\\\\":\\\\\\\"space-between\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"flex-start\\\\\\\"}},\\\\\\\"feedbackIcon\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"width\\\\\\\":16,\\\\\\\"height\\\\\\\":8,\\\\\\\"marginLeft\\\\\\\":0},\\\\\\\"darkStyle\\\\\\\":{\\\\\\\"width\\\\\\\":16,\\\\\\\"height\\\\\\\":8,\\\\\\\"marginLeft\\\\\\\":0}},\\\\\\\"feedbackTagContainer\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"height\\\\\\\":22,\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"#e5e5e5\\\\\\\",\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"flexDirection\\\\\\\":\\\\\\\"row\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"center\\\\\\\",\\\\\\\"justifyContent\\\\\\\":\\\\\\\"flex-start\\\\\\\",\\\\\\\"borderRadius\\\\\\\":\\\\\\\"4px\\\\\\\",\\\\\\\"paddingLeft\\\\\\\":8,\\\\\\\"paddingRight\\\\\\\":2,\\\\\\\"paddingTop\\\\\\\":1},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"#1C1C1C\\\\\\\"}},\\\\\\\"feedbackTag\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"height\\\\\\\":16,\\\\\\\"lineHeight\\\\\\\":16,\\\\\\\"fontSize\\\\\\\":12,\\\\\\\"color\\\\\\\":\\\\\\\"rgba(0, 0, 0, 0.5)\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"color\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.5)\\\\\\\"}}},\\\\\\\"lifecycle\\\\\\\":{\\\\\\\"onInit\\\\\\\":[{\\\\\\\"action\\\\\\\":\\\\\\\"getBoundingClientRect\\\\\\\",\\\\\\\"value\\\\\\\":{\\\\\\\"id\\\\\\\":\\\\\\\"$$\\\\\\\",\\\\\\\"eventName\\\\\\\":\\\\\\\"rectReceive\\\\\\\"}}]},\\\\\\\"events\\\\\\\":{\\\\\\\"rectReceive\\\\\\\":[{\\\\\\\"action\\\\\\\":\\\\\\\"setExprVar\\\\\\\",\\\\\\\"value\\\\\\\":{\\\\\\\"key\\\\\\\":\\\\\\\"popupInfo\\\\\\\",\\\\\\\"valueExpr\\\\\\\":\\\\\\\"$args.rect\\\\\\\"}}],\\\\\\\"dislikeReasonTap\\\\\\\":[{\\\\\\\"action\\\\\\\":\\\\\\\"triggerEvent\\\\\\\",\\\\\\\"value\\\\\\\":{\\\\\\\"eventName\\\\\\\":\\\\\\\"videodislike\\\\\\\"}}],\\\\\\\"tagTap\\\\\\\":[{\\\\\\\"action\\\\\\\":\\\\\\\"showPopup\\\\\\\",\\\\\\\"targetid\\\\\\\":\\\\\\\"feedbackPopup\\\\\\\"}]}}},{\\\\\\\"type\\\\\\\":\\\\\\\"layout\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"main_ad_container\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"data\\\\\\\":{\\\\\\\"_useMask\\\\\\\":true,\\\\\\\"_maskStyle\\\\\\\":{\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"position\\\\\\\":\\\\\\\"relative\\\\\\\",\\\\\\\"display\\\\\\\":\\\\\\\"block\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}}}},\\\\\\\"children\\\\\\\":[{\\\\\\\"type\\\\\\\":\\\\\\\"layout\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"main_img_container\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"data\\\\\\\":{},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"flexDirection\\\\\\\":\\\\\\\"row\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"center\\\\\\\",\\\\\\\"justifyContent\\\\\\\":\\\\\\\"flex-start\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"borderTopLeftRadius\\\\\\\":\\\\\\\"8px\\\\\\\",\\\\\\\"borderTopRightRadius\\\\\\\":\\\\\\\"8px\\\\\\\",\\\\\\\"position\\\\\\\":\\\\\\\"relative\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.05)\\\\\\\"}}}},\\\\\\\"children\\\\\\\":[{\\\\\\\"type\\\\\\\":\\\\\\\"image\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"adImage\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":3,\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"position\\\\\\\":\\\\\\\"relative\\\\\\\",\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"rgba(0, 0, 0, 0.05)\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"height\\\\\\\":0,\\\\\\\"paddingBottomExpr\\\\\\\":\\\\\\\"$ad.crt_size == 998 || $ad.crt_size == 538 ? '56.25%' : '34.792%'\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.05)\\\\\\\"}},\\\\\\\"img\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"height\\\\\\\":\\\\\\\"auto\\\\\\\",\\\\\\\"position\\\\\\\":\\\\\\\"absolute\\\\\\\",\\\\\\\"top\\\\\\\":0,\\\\\\\"left\\\\\\\":0}}},\\\\\\\"data\\\\\\\":{\\\\\\\"useBgMode\\\\\\\":false,\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"$ad.crt_size != 538\\\\\\\",\\\\\\\"usePredownload\\\\\\\":true},\\\\\\\"events\\\\\\\":{}}},{\\\\\\\"type\\\\\\\":\\\\\\\"video\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"main_video\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":2,\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"position\\\\\\\":\\\\\\\"relative\\\\\\\",\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"rgba(0, 0, 0, 0.05)\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"height\\\\\\\":0,\\\\\\\"paddingBottomExpr\\\\\\\":\\\\\\\"$ad.crt_size == 998 || $ad.crt_size == 538 ? '56.25%' : '34.792%'\\\\\\\"}}},\\\\\\\"data\\\\\\\":{\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"$ad.crt_size == 538\\\\\\\",\\\\\\\"muted\\\\\\\":true,\\\\\\\"loop\\\\\\\":true,\\\\\\\"isShowProgress\\\\\\\":false,\\\\\\\"useImagePoster\\\\\\\":true},\\\\\\\"events\\\\\\\":{}}}]},{\\\\\\\"type\\\\\\\":\\\\\\\"layout\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"adBar\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":2,\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"flexDirection\\\\\\\":\\\\\\\"row\\\\\\\",\\\\\\\"boxSizing\\\\\\\":\\\\\\\"border-box\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"height\\\\\\\":64,\\\\\\\"alignItems\\\\\\\":\\\\\\\"center\\\\\\\",\\\\\\\"justifyContent\\\\\\\":\\\\\\\"space-between\\\\\\\",\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"#fff\\\\\\\",\\\\\\\"paddingLeft\\\\\\\":12,\\\\\\\"paddingRight\\\\\\\":12,\\\\\\\"borderBottomLeftRadius\\\\\\\":\\\\\\\"8px\\\\\\\",\\\\\\\"borderBottomRightRadius\\\\\\\":\\\\\\\"8px\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"#1C1C1C\\\\\\\"}}},\\\\\\\"data\\\\\\\":{},\\\\\\\"events\\\\\\\":{}},\\\\\\\"children\\\\\\\":[{\\\\\\\"type\\\\\\\":\\\\\\\"layout\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"avatarInfo\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":2,\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"flex\\\\\\\":\\\\\\\"1 1 auto\\\\\\\",\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"flexDirection\\\\\\\":\\\\\\\"row\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"center\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}}},\\\\\\\"data\\\\\\\":{},\\\\\\\"events\\\\\\\":{}},\\\\\\\"children\\\\\\\":[{\\\\\\\"type\\\\\\\":\\\\\\\"image\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"adIcon\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":2,\\\\\\\"data\\\\\\\":{\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"#no($ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type) ? 'true' : $ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type == 1\\\\\\\"},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"flex\\\\\\\":\\\\\\\"0 0 auto\\\\\\\",\\\\\\\"width\\\\\\\":40,\\\\\\\"height\\\\\\\":40,\\\\\\\"marginRight\\\\\\\":8}},\\\\\\\"img\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\",\\\\\\\"borderRadiusExpr\\\\\\\":\\\\\\\"$ad.product_type == 12 || $ad.product_type == 19 ? 2 : 20\\\\\\\"}}}}},{\\\\\\\"type\\\\\\\":\\\\\\\"layout\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"layoutText\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":3,\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"alignItems\\\\\\\":\\\\\\\"flex-start\\\\\\\",\\\\\\\"flex\\\\\\\":\\\\\\\"1 1 auto\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}}}},\\\\\\\"children\\\\\\\":[{\\\\\\\"type\\\\\\\":\\\\\\\"text\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"adTitle\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":2,\\\\\\\"data\\\\\\\":{\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"#no($ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type) ? 'true' : $ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type == 1\\\\\\\"},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\",\\\\\\\"display\\\\\\\":\\\\\\\"block\\\\\\\"}},\\\\\\\"text\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"block\\\\\\\",\\\\\\\"color\\\\\\\":\\\\\\\"rgba(0, 0, 0, 0.8)\\\\\\\",\\\\\\\"fontSize\\\\\\\":17,\\\\\\\"whiteSpace\\\\\\\":\\\\\\\"nowrap\\\\\\\",\\\\\\\"textOverflow\\\\\\\":\\\\\\\"ellipsis\\\\\\\",\\\\\\\"WxLineClamp\\\\\\\":1,\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\",\\\\\\\"height\\\\\\\":22,\\\\\\\"lineHeight\\\\\\\":22},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"color\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.8)\\\\\\\"}}}}},{\\\\\\\"type\\\\\\\":\\\\\\\"text\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"textDesc\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"data\\\\\\\":{\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"#no(#no($ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type)) && $ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type == 2\\\\\\\",\\\\\\\"textExpr\\\\\\\":\\\\\\\"$ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.description\\\\\\\"},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"justifyContent\\\\\\\":\\\\\\\"space-between\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}},\\\\\\\"text\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"color\\\\\\\":\\\\\\\"rgba(0, 0, 0, 0.8)\\\\\\\",\\\\\\\"fontSize\\\\\\\":17,\\\\\\\"whiteSpace\\\\\\\":\\\\\\\"nowrap\\\\\\\",\\\\\\\"textOverflow\\\\\\\":\\\\\\\"ellipsis\\\\\\\",\\\\\\\"WxLineClamp\\\\\\\":1,\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\",\\\\\\\"height\\\\\\\":22,\\\\\\\"lineHeight\\\\\\\":22},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"color\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.8)\\\\\\\"}}}}},{\\\\\\\"type\\\\\\\":\\\\\\\"text\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"textSnsTitle\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"data\\\\\\\":{\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"#no(#no($ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type)) && $ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type == 4 && $ad.hint_txt\\\\\\\",\\\\\\\"textExpr\\\\\\\":\\\\\\\"$ad.hint_txt\\\\\\\"},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"flexDirection\\\\\\\":\\\\\\\"column\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"flex-start\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}},\\\\\\\"text\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"block\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"color\\\\\\\":\\\\\\\"rgba(0, 0, 0, 0.8)\\\\\\\",\\\\\\\"fontSize\\\\\\\":17,\\\\\\\"whiteSpace\\\\\\\":\\\\\\\"nowrap\\\\\\\",\\\\\\\"textOverflow\\\\\\\":\\\\\\\"ellipsis\\\\\\\",\\\\\\\"WxLineClamp\\\\\\\":1,\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\",\\\\\\\"height\\\\\\\":22,\\\\\\\"lineHeight\\\\\\\":22},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"color\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.8)\\\\\\\"}}}}},{\\\\\\\"type\\\\\\\":\\\\\\\"text\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"textSnsDesc\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"data\\\\\\\":{\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"#no(#no($ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type)) && $ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type == 4 && $ad.ad_desc\\\\\\\",\\\\\\\"textExpr\\\\\\\":\\\\\\\"$ad.ad_desc\\\\\\\"},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"flexDirection\\\\\\\":\\\\\\\"column\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"flex-start\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}},\\\\\\\"text\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"block\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"marginTop\\\\\\\":2,\\\\\\\"color\\\\\\\":\\\\\\\"rgba(0, 0, 0, 0.3)\\\\\\\",\\\\\\\"height\\\\\\\":18,\\\\\\\"lineHeight\\\\\\\":18,\\\\\\\"fontSize\\\\\\\":14,\\\\\\\"whiteSpace\\\\\\\":\\\\\\\"nowrap\\\\\\\",\\\\\\\"textOverflow\\\\\\\":\\\\\\\"ellipsis\\\\\\\",\\\\\\\"WxLineClamp\\\\\\\":1,\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"color\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.3)\\\\\\\"}}},\\\\\\\"events\\\\\\\":{}}},{\\\\\\\"type\\\\\\\":\\\\\\\"text\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"textSnsNormalDesc\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"data\\\\\\\":{\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"#no(#no($ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type)) && $ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.head_desc_type == 3\\\\\\\",\\\\\\\"textExpr\\\\\\\":\\\\\\\"$ad.ad_desc\\\\\\\"},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"flexDirection\\\\\\\":\\\\\\\"column\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"flex-start\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}},\\\\\\\"text\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"justifyContent\\\\\\\":\\\\\\\"flex-start\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"center\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"color\\\\\\\":\\\\\\\"rgba(0, 0, 0, 0.3)\\\\\\\",\\\\\\\"lineHeight\\\\\\\":18,\\\\\\\"fontSize\\\\\\\":14,\\\\\\\"marginTop\\\\\\\":0,\\\\\\\"height\\\\\\\":36,\\\\\\\"wordWrap\\\\\\\":\\\\\\\"normal\\\\\\\",\\\\\\\"whiteSpace\\\\\\\":\\\\\\\"normal\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\",\\\\\\\"textOverflow\\\\\\\":\\\\\\\"ellipsis\\\\\\\",\\\\\\\"WxLineClamp\\\\\\\":2,\\\\\\\"wordBreak\\\\\\\":\\\\\\\"break-all\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"color\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.3)\\\\\\\"}}}}},{\\\\\\\"type\\\\\\\":\\\\\\\"text\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"tagText\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":4,\\\\\\\"data\\\\\\\":{\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"#no(#no($ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.mp_tag_type && $ad.crtInfo.0.card_info.mp_tag_type)) && $ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.mp_tag_type && $ad.crtInfo.0.card_info.mp_tag_type != 7\\\\\\\"},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"none\\\\\\\",\\\\\\\"justifyContent\\\\\\\":\\\\\\\"flex-start\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}},\\\\\\\"text\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"marginTop\\\\\\\":2,\\\\\\\"color\\\\\\\":\\\\\\\"rgba(0, 0, 0, 0.3)\\\\\\\",\\\\\\\"height\\\\\\\":18,\\\\\\\"lineHeight\\\\\\\":18,\\\\\\\"fontSize\\\\\\\":14,\\\\\\\"whiteSpace\\\\\\\":\\\\\\\"nowrap\\\\\\\",\\\\\\\"textOverflow\\\\\\\":\\\\\\\"ellipsis\\\\\\\",\\\\\\\"WxLineClamp\\\\\\\":1,\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\",\\\\\\\"wordWrap\\\\\\\":\\\\\\\"normal\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"color\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.3)\\\\\\\"}}},\\\\\\\"events\\\\\\\":{}}},{\\\\\\\"type\\\\\\\":\\\\\\\"layout\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"poiInfo\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":2,\\\\\\\"data\\\\\\\":{\\\\\\\"_isShowExpr\\\\\\\":\\\\\\\"#no(#no($ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.mp_tag_type && $ad.crtInfo.0.card_info.mp_tag_type)) && $ad.crtInfo && $ad.crtInfo.0 && $ad.crtInfo.0.card_info && $ad.crtInfo.0.card_info.mp_tag_type && $ad.crtInfo.0.card_info.mp_tag_type == 7 && $ad.poi.poi_name\\\\\\\",\\\\\\\"_bubbleEvent\\\\\\\":false,\\\\\\\"_useMask\\\\\\\":true,\\\\\\\"_maskStyle\\\\\\\":{\\\\\\\"borderRadius\\\\\\\":\\\\\\\"4px\\\\\\\"}},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"marginTop\\\\\\\":2,\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"center\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\"}}},\\\\\\\"events\\\\\\\":{\\\\\\\"tap\\\\\\\":[{\\\\\\\"action\\\\\\\":\\\\\\\"emitCustomMessage\\\\\\\",\\\\\\\"value\\\\\\\":{\\\\\\\"message\\\\\\\":\\\\\\\"poiLand\\\\\\\",\\\\\\\"args\\\\\\\":{}}}]}},\\\\\\\"children\\\\\\\":[{\\\\\\\"type\\\\\\\":\\\\\\\"image\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"poiImage\\\\\\\",\\\\\\\"style\\\\\\\":{},\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"marginRight\\\\\\\":2,\\\\\\\"width\\\\\\\":10,\\\\\\\"height\\\\\\\":12}}},\\\\\\\"data\\\\\\\":{\\\\\\\"imgUrl\\\\\\\":\\\\\\\"resources\\\\/poi.png\\\\\\\"}}},{\\\\\\\"type\\\\\\\":\\\\\\\"text\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"poiText\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"baseType\\\\\\\":1,\\\\\\\"data\\\\\\\":{\\\\\\\"textExpr\\\\\\\":\\\\\\\"$ad.poi.poi_name\\\\\\\"},\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"block\\\\\\\",\\\\\\\"width\\\\\\\":\\\\\\\"100%\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"}},\\\\\\\"text\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"block\\\\\\\",\\\\\\\"marginTop\\\\\\\":0,\\\\\\\"color\\\\\\\":\\\\\\\"#5F749E\\\\\\\",\\\\\\\"height\\\\\\\":16,\\\\\\\"lineHeight\\\\\\\":16,\\\\\\\"fontSize\\\\\\\":12,\\\\\\\"whiteSpace\\\\\\\":\\\\\\\"nowrap\\\\\\\",\\\\\\\"textOverflow\\\\\\\":\\\\\\\"ellipsis\\\\\\\",\\\\\\\"WxLineClamp\\\\\\\":1,\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{}}},\\\\\\\"events\\\\\\\":{}}}]}]}]},{\\\\\\\"type\\\\\\\":\\\\\\\"button\\\\\\\",\\\\\\\"id\\\\\\\":\\\\\\\"land_button\\\\\\\",\\\\\\\"options\\\\\\\":{\\\\\\\"innerStyles\\\\\\\":{\\\\\\\"container\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"display\\\\\\\":\\\\\\\"flex\\\\\\\",\\\\\\\"marginLeft\\\\\\\":\\\\\\\"12px\\\\\\\",\\\\\\\"flex\\\\\\\":\\\\\\\"0 0 auto\\\\\\\",\\\\\\\"height\\\\\\\":32,\\\\\\\"lineHeight\\\\\\\":32,\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"#f2f2f2\\\\\\\",\\\\\\\"flexDirection\\\\\\\":\\\\\\\"row\\\\\\\",\\\\\\\"alignItems\\\\\\\":\\\\\\\"center\\\\\\\",\\\\\\\"justifyContent\\\\\\\":\\\\\\\"space-between\\\\\\\",\\\\\\\"borderRadius\\\\\\\":\\\\\\\"4px\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\",\\\\\\\"padding\\\\\\\":0,\\\\\\\"displayExpr\\\\\\\":\\\\\\\"$ad.product_type == 23 ? 'flex' : 'none'\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"backgroundColor\\\\\\\":\\\\\\\"#323232\\\\\\\"}},\\\\\\\"buttonText\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"textAlign\\\\\\\":\\\\\\\"center\\\\\\\",\\\\\\\"verticalAlign\\\\\\\":\\\\\\\"middle\\\\\\\",\\\\\\\"marginExpr\\\\\\\":\\\\\\\"$ad.button_action.jump_type == 6 ? '0 12 0 0' : '0 12'\\\\\\\",\\\\\\\"height\\\\\\\":32,\\\\\\\"lineHeight\\\\\\\":32,\\\\\\\"fontSize\\\\\\\":15,\\\\\\\"fontWeight\\\\\\\":500,\\\\\\\"color\\\\\\\":\\\\\\\"#06AD56\\\\\\\",\\\\\\\"overflow\\\\\\\":\\\\\\\"hidden\\\\\\\",\\\\\\\"whiteSpace\\\\\\\":\\\\\\\"nowrap\\\\\\\",\\\\\\\"textOverflow\\\\\\\":\\\\\\\"ellipsis\\\\\\\",\\\\\\\"wordWrap\\\\\\\":\\\\\\\"normal\\\\\\\"},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"color\\\\\\\":\\\\\\\"rgba(255, 255, 255, 0.8)\\\\\\\"}},\\\\\\\"buttonIcon\\\\\\\":{\\\\\\\"style\\\\\\\":{\\\\\\\"backgroundImage\\\\\\\":\\\\\\\"resources\\\\/weapp.png\\\\\\\",\\\\\\\"marginLeft\\\\\\\":12,\\\\\\\"width\\\\\\\":12.1,\\\\\\\"height\\\\\\\":11},\\\\\\\"darkModeStyle\\\\\\\":{\\\\\\\"backgroundImage\\\\\\\":\\\\\\\"resources\\\\/weapp_dark.png\\\\\\\"}}},\\\\\\\"baseType\\\\\\\":2,\\\\\\\"data\\\\\\\":{\\\\\\\"isHandleDownload\\\\\\\":false,\\\\\\\"isShowIconExpr\\\\\\\":\\\\\\\"$ad.button_action.jump_type == 6 ? $const.true : $const.false\\\\\\\",\\\\\\\"_useMask\\\\\\\":true,\\\\\\\"_maskStyle\\\\\\\":{\\\\\\\"borderRadius\\\\\\\":\\\\\\\"4px\\\\\\\"}},\\\\\\\"events\\\\\\\":{}}}]}]}]}\\\",\\\"live_video_mode\\\":0,\\\"live_video_sub_mode\\\":0,\\\"ams_second_industry_id\\\":21474841490,\\\"antifraud_popup\\\":false,\\\"is_from_snsadinfo\\\":0,\\\"ad_special_strategy_type\\\":0}\",\"ext_info\":\"{\\\"gh_id\\\":\\\"gh_9cc128a6adbf\\\"}\",\"flow_exp_info\":\"[{\\\"exp_para\\\":[{\\\"name\\\":\\\"widget_gray_batchload_app\\\",\\\"value\\\":\\\"0\\\"},{\\\"name\\\":\\\"widget_gray_minigame_dialog\\\",\\\"value\\\":\\\"0\\\"},{\\\"name\\\":\\\"widget_gray_video_download_v2\\\",\\\"value\\\":\\\"0\\\"},{\\\"name\\\":\\\"widget_gray_videodownload\\\",\\\"value\\\":\\\"0\\\"},{\\\"name\\\":94804,\\\"value\\\":\\\"5\\\"},{\\\"name\\\":94822,\\\"value\\\":\\\"1\\\"},{\\\"name\\\":95071,\\\"value\\\":\\\"1\\\"},{\\\"name\\\":103124,\\\"value\\\":\\\"0\\\"},{\\\"name\\\":104692,\\\"value\\\":\\\"1\\\"},{\\\"name\\\":104860,\\\"value\\\":\\\"1\\\"},{\\\"name\\\":105786,\\\"value\\\":\\\"0.01\\\"}]},{\\\"exp_para\\\":[{\\\"name\\\":94794,\\\"value\\\":\\\"1\\\"},{\\\"name\\\":94805,\\\"value\\\":\\\"0\\\"},{\\\"name\\\":95489,\\\"value\\\":\\\"12\\\"},{\\\"name\\\":100036,\\\"value\\\":\\\"1\\\"},{\\\"name\\\":100332,\\\"value\\\":\\\"1\\\"},{\\\"name\\\":105490,\\\"value\\\":\\\"112002\\\"},{\\\"name\\\":111832,\\\"value\\\":\\\"1\\\"},{\\\"name\\\":111664,\\\"value\\\":\\\"1\\\"}]}]\\n\",\"game_ghid\":\"gh_9cc128a6adbf\",\"game_info\":{\"biz_uin\":3847021493,\"head_img\":\"http://wx.qlogo.cn/mmhead/Q3auHgzwzM5BibVJ1hOJwLPzQwGkCzgpXxjBB9xASIFNgDv3jop87hA/0\",\"nick_name\":\"\u6700\u5f3a\u5f39\u4e00\u5f39\",\"user_name\":\"gh_9cc128a6adbf\"},\"group_id\":\"wx0t7hhsygquwwc200\",\"hint_txt\":\"\u521b\u610f-20201208_1\",\"image_url\":\"http://wxsnsdythumb.wxs.qq.com/141/20204/snscosdownload/SH/reserved/5fcedc77000a731d00000000a96845090000008d00004eec?m=f62b33bbbc08ab1419528b808f0ab6a3&ck=f62b33bbbc08ab1419528b808f0ab6a3\",\"is_cpm\":0,\"logo\":\"\",\"material_height\":388,\"material_type\":0,\"material_width\":690,\"path_type\":\"ad\",\"pos_type\":15,\"product_type\":46,\"pt\":2,\"reranking_ext_info\":\"{\\\"tid\\\":379121128,\\\"material_hash\\\":\\\"CM-nnacFEAA\\\"}\",\"rl\":\"http://ad.wx.com:12638/cgi-bin/click?viewid=AQOhQ%2FjtcpZ4OIAHJbKj1yeMDtOV%2F%2Fi9%2B2OzcUqzEAar8IMDi%2FXOzpehZxJW2%2B7sW6QWuBx7tcaCF6uGxLwEETBg0%2FzSilHuBjNuQ2vzgyMfnKCsTGCHo2Cl22tEH5ps979sKkr25LENWUmtrMnorDifV0Cqv8pSJNrlcV3FXJnjcWcMGp3UgIso0GedV7E6TVoTErws9kLgOEMFDkJVXbRTbiD5Uotb6t6tSqYeijLW027LV7nYaSQEgwQpDC54qI9CKNctloKHiQLE7YlPpmTt4ynMMU5CWAb2SccwvbKu1Gsd5tbbvPFXh2cLltrx6FqABESJQcENncPpY5wYMCPwQKGYs3SZWYO25XOGTJ4R3DjM4%2FS%2FPvIVwhD1BXzp5mgqLM28I4h%2FCUh%2B9FKDUJGCaAWeDfhLV64SM5pXESgt86X2EDUN97G9IuxPLX6a2wzD%2FAdSfgLf6Fxjyfs5aoy6xjFdMKnGEO3S03k52hDoF8MCJG5dPdfmwOiGeE8%2FmCOhCDymFeUIW6v80ZVWxiF0hfzDI6bkUgow02fP0L5D3X87KUzchV3CTYhEmrAIxdmmTTOPkRB96tsxxaNuwtOs3EgGFDE3oXjJpwT%2BRHcKy5LLP1LoGL1WfNbPC5x0wriD0B9gGD6T3yK2U%2Fxsfbfrsan2ihv7jNyMeVQhS%2BqanEgknhhoInq%2FYnublI6PZoYLo7tjFU0l4MGmv7bt3hBuba%2Bh5J0Iq8rFM5I3HsTyPHc9PcMpTIxN6K3RpGR1WJjOtUewxpk1fMEDUqIyAERYLiFvSMk32FxzfdmcHrcjBn6XcJymGzEgw4CdN6skKLsdI%2F7odU%2FFcpB8UWIkNoLsv4WWvqcCgLS0zqXCVhPA5I35G5le1h41mAon%2F4BfWnPfJDQfTvz4s0BqzSvBZVfg6Y81Xuqo0gHWhQIEC5VFWBE8%2BbcUA%2BvG6Y4%2Bs4tOUE5zCh2LcUsqntzWlHTXozqHvEqinpzclEdERLgNz9SBwBaoNzWjBRn9wIDDlXJ3xADxzf5Zb8ojWhIvAEGgVnOzxFLI4Ki4BNa2azGrc3Tjjm9Fprc5HoQGbK5lBTelpbP0zQtlnhXwL%2F9LryXh9kcJpnG2GcEk2SmbRDvY%2Fcg1QqgH56qP8O2hLCGH1Paim1cIJZ6iCkZSUx5edaFUsNvl1TvocsnUfoXExapWJAL8uAei8OcWtx3UF3la7MiuCDW%2BEi4jhIhc5S4ZsyyPvPQFiPp%2BKm2HSGiJlzsDvoLvrmOMnaYRlELOAEJGoMIwgIeFsyXZoYVDPWH9PUU9DNdWeWzFvRx4RV9hFhfkuQkNsjdtkEMNvUn%2BUBTO0fhZG70MtOSZ1gNBeSrDfQlR1vrBbYa61nJipKl79JZKy4JTLWk8fHQ5W4uoa0eaj4qO7DPuMsxSZVzBoUKLIGkCppJNGcHDDsum5Wp9TkofI2844h2ZKH3ylbNeq77U5X5iI7KOc7csa%2BSxEaMzkWW%2BEwaSdr8wXxAyRQ8pV8lE5o76YIFjUC3Q1tljehMfBUd1Ybd2mAldtnR2gAGc1X35Juv%2BjOQ6Pa71TJzTF8KlURENI9E22G7UiSGf4b0Tm0koB%2FNIzyIzzek0gJaDnTNYAUcLYxuJRr%2F8%2F1Q7NYJEYNywk%2F4Db3bccF%2B7JjGTfADPx96QpypKeccJJgd%2BmEYAx2oD2nmMpCCQ69yHKqxkZ4MFFWs3Z3Et7rauSmI7zbsz5PyKSW8GbusBlz7FH2DRIKOVGmJSFFRZDHp2x5nRbEV1Ynh3tjct2DG7V6lYCIwhQ0Bt3nM%2BbuR5njNBsD2w2GmcGYi%2FEKEZZjH4hqSyao0RTK9msEDNFCJRD7KejKaOoM6hVa3dtnhw1nPF0nh78B9XKMvgqteuK77jRt3QrTEAweK7apaf%2BzNduJWQy6GJzENNAuqc%2B0WtXmA4fwlgBTVddVNftiNupNvWk78TgNwUT8fVp8SZa1t91JNpA3750XCtwTwjm1X%2B7go0usrrqu%2Bl1dQqpS6CxZYffqQBPtcooskJdxwYhOkQHE3qeTRFSBI8YNQs11AF6kbyBhKSeOZhEIGLvetxt8H7jBUKjya3py9QaKSHy8fI6iF8NSpustvmyiF3StboswdtiVHEq5B505XV88FAo0ZN0EHLGem0l6Q4%2F%2FSanYgVUIfGbZXIBo7u0QzFL19zoR6CpNiszLBJYCs%3D&is_use_unify_report=1\",\"ticket\":\"\",\"traceid\":\"wx0t7hhsygquwwc200\",\"type\":\"0\",\"url\":\"?weixinadkey=0dcd25b2a0fdc6658b6226bebe9fc46004a69eac4387ee4b2c12357297e48652771255ee0161a5367dd583373b58ffbd&wx_aid=379120646&wx_traceid=wx0t7hhsygquwwc200&gdt_vid=wx0t7hhsygquwwc200&weixinadinfo=379120646.wx0t7hhsygquwwc200.0.1\",\"use_new_protocol\":2,\"uxinfo\":\"379120646|wx0t7hhsygquwwc200|346005421|0|1670934671|0|2|4031112715115510||AgKuZBrXr8o4DzI1MEfacSPmBLKAQlyM3+qjT0xwwab5ghwnx9QBxoClWYSVQVPPWsk=|379121128|21|0|oDdoCtwy1X__LCl4WZwlYfFYnHFY\",\"watermark_text\":\"\u5c0f\u6e38\u620f\u63a8\u5e7f\",\"watermark_type\":0,\"weapp_info\":{\"appid\":\"wxbe77d50ac82c441d\",\"head_img\":\"http://wx.qlogo.cn/mmhead/Q3auHgzwzM5BibVJ1hOJwLPzQwGkCzgpXxjBB9xASIFNgDv3jop87hA/0\",\"nick_name\":\"\u6700\u5f3a\u5f39\u4e00\u5f39\",\"original_id\":\"gh_9cc128a6adbf\"}}\n");
                return true;
            }
            if (kotlin.jvm.internal.o.b("mbad", strArr[1]) && strArr.length > 2) {
                String str4 = strArr[2];
                if (str4 != null) {
                    if ((str4.length() > 0) != false) {
                        bv4.m mVarC = bv4.n0.c(fv.r.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        String testJs = strArr[2];
                        gv.f0 f0Var = (gv.f0) ((fv.q) mVarC);
                        synchronized (f0Var) {
                            kotlin.jvm.internal.o.g(testJs, "testJs");
                            f0Var.ga(0);
                            gv.v0 v0Var = f0Var.f256284e;
                            if (v0Var != null) {
                                v0Var.h0(testJs, null);
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final r4 b() {
        return (r4) ((oh5.n) this.f346491a).getValue();
    }
}
