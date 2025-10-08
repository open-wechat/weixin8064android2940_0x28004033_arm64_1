package jx3;

import android.text.TextUtils;
import android.util.Base64;
import bv4.n0;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gl.d4;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import pa0.m4;
import pp2.f5;
import pp2.gb;
import pp2.h4;
import vj.k9;
import wq4.a96;
import wq4.bx3;
import wq4.bx5;
import wq4.d06;
import wq4.d8;
import wq4.i24;
import wq4.ky5;
import wq4.l94;
import wq4.m52;
import wq4.nm2;
import wq4.om2;
import wq4.q06;
import wq4.q64;
import wq4.q84;
import wq4.rh4;
import wq4.s06;
import wq4.s12;
import wq4.sv5;
import wq4.t26;
import wq4.um2;
import wq4.ux6;
import wq4.vm2;
import wq4.wm2;
import wq4.yv5;

/* loaded from: classes4.dex */
public abstract class y {
    public static void a(x xVar, q84 q84Var, Boolean bool, TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("fillMediaTag", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
        HashMap map = new HashMap();
        String str = bool.booleanValue() ? "liveMedia" : "media";
        xVar.e(str);
        xVar.e(d4.COL_ID);
        if (b(q84Var.f408099d).isEmpty()) {
            xVar.h("0");
        } else {
            xVar.h(b(q84Var.f408099d));
        }
        xVar.b(d4.COL_ID);
        xVar.e("type");
        xVar.h(q84Var.f408100e + "");
        xVar.b("type");
        xVar.e(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        xVar.h(c(q84Var.f408108o));
        xVar.b(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        xVar.e("description");
        xVar.h(c(q84Var.f408101f));
        xVar.b("description");
        xVar.e("private");
        xVar.h(q84Var.f408107n + "");
        xVar.b("private");
        if (!x8.K0(q84Var.P)) {
            xVar.e("songalbumurl");
            xVar.h(q84Var.P);
            xVar.b("songalbumurl");
        }
        if (!x8.K0(q84Var.Q)) {
            xVar.e("songlyric");
            xVar.h(q84Var.Q);
            xVar.b("songlyric");
        }
        map.clear();
        map.put("type", q84Var.f408103h + "");
        if (!x8.K0(q84Var.f408124w)) {
            map.put("md5", q84Var.f408124w);
        }
        if (!x8.K0(q84Var.M)) {
            map.put("videomd5", q84Var.M);
        }
        xVar.f("url", map);
        xVar.h(c(q84Var.f408102g));
        xVar.b("url");
        String str2 = q84Var.f408104i;
        if (str2 != null && !str2.isEmpty()) {
            map.clear();
            map.put("type", q84Var.f408106m + "");
            xVar.f("thumb", map);
            xVar.h(c(q84Var.f408104i));
            xVar.b("thumb");
        }
        if (!TextUtils.isEmpty(q84Var.f408130y0)) {
            map.clear();
            map.put("type", q84Var.f408103h + "");
            if (!x8.K0(q84Var.f408115r1)) {
                map.put("md5", q84Var.f408115r1);
            }
            if (q84Var.f408117s1 != null) {
                map.put("width", q84Var.f408117s1.f409681d + "");
                map.put("height", q84Var.f408117s1.f409682e + "");
                map.put("fileSize", q84Var.f408117s1.f409683f + "");
            }
            xVar.f("uhd", map);
            xVar.h(c(q84Var.f408130y0));
            xVar.b("uhd");
        }
        if (!TextUtils.isEmpty(q84Var.f408119t1)) {
            map.clear();
            map.put("type", q84Var.f408103h + "");
            if (!x8.K0(q84Var.f408128x1)) {
                map.put("md5", q84Var.f408128x1);
            }
            if (q84Var.f408131y1 != null) {
                map.put("width", q84Var.f408131y1.f409681d + "");
                map.put("height", q84Var.f408131y1.f409682e + "");
                map.put("fileSize", q84Var.f408131y1.f409683f + "");
            }
            xVar.f("hd", map);
            xVar.h(c(q84Var.f408119t1));
            xVar.b("hd");
        }
        xVar.e("videoDuration");
        xVar.h(q84Var.R + "");
        xVar.b("videoDuration");
        if (q84Var.f408122v > 0) {
            xVar.e("subType");
            xVar.h(q84Var.f408122v + "");
            xVar.b("subType");
        }
        if (!x8.K0(q84Var.f408120u)) {
            xVar.e("userData");
            xVar.h(q84Var.f408120u);
            xVar.b("userData");
        }
        String str3 = q84Var.f408112q;
        if (str3 != null && !str3.isEmpty()) {
            map.clear();
            map.put("type", q84Var.f408114r + "");
            xVar.f("lowBandUrl", map);
            xVar.h(c(q84Var.f408112q));
            xVar.b("lowBandUrl");
        }
        if (q84Var.f408109p != null) {
            map.clear();
            if (q84Var.f408109p.f409681d > 0.0f) {
                map.put("width", q84Var.f408109p.f409681d + "");
            }
            if (q84Var.f408109p.f409682e > 0.0f) {
                map.put("height", q84Var.f408109p.f409682e + "");
            }
            if (q84Var.f408109p.f409683f > 0.0f) {
                map.put("totalSize", q84Var.f408109p.f409683f + "");
            }
            xVar.f("size", map);
            xVar.b("size");
        }
        LinkedList linkedList = q84Var.V;
        if (linkedList != null && !linkedList.isEmpty()) {
            xVar.e("EmotionList");
            for (int i16 = 0; i16 < q84Var.V.size(); i16++) {
                xVar.e("emotion");
                xVar.e("wording");
                xVar.d(((bx5) q84Var.V.get(i16)).f395978e);
                xVar.b("wording");
                xVar.e("md5");
                xVar.d(((bx5) q84Var.V.get(i16)).f395977d);
                xVar.b("md5");
                xVar.b("emotion");
            }
            xVar.b("EmotionList");
        }
        if (timeLineObject.isExcerpt) {
            xVar.e("BizInfo");
            xVar.e("ExcerptUrl");
            xVar.h(c(x8.p(URLEncoder.encode(timeLineObject.snsExcerptUrl))));
            xVar.b("ExcerptUrl");
            xVar.b("BizInfo");
        }
        if (q84Var.W != null) {
            tv0.t tVar = new tv0.t();
            tVar.f367135a = q84Var.W;
            xVar.a(tVar.a());
        }
        if (q84Var.f408127x0 != null) {
            tv0.o oVar = new tv0.o();
            oVar.f367131a = q84Var.f408127x0;
            xVar.a(oVar.a());
        }
        if (bool.booleanValue()) {
            xVar.e("liveStillImageTimeMs");
            xVar.h(q84Var.Z + "");
            xVar.b("liveStillImageTimeMs");
        }
        if (q84Var.X != null) {
            xVar.e("LivePhoto");
            a(xVar, q84Var.X, Boolean.TRUE, timeLineObject);
            xVar.b("LivePhoto");
        }
        if (q84Var.f408133z1 != null) {
            xVar.e("finderInfo");
            if (!x8.K0(q84Var.f408133z1.f404697d)) {
                xVar.e("sourceUrl");
                xVar.h(q84Var.f408133z1.f404697d);
                xVar.b("sourceUrl");
            }
            xVar.b("finderInfo");
        }
        xVar.b(str);
        SnsMethodCalculate.markEndTimeMs("fillMediaTag", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
    }

    public static String b(String str) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("filterId", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("filterId", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
            return "";
        }
        SnsMethodCalculate.markStartTimeMs("isNumeric", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
        if (str.matches("\\d*")) {
            SnsMethodCalculate.markEndTimeMs("isNumeric", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
            z16 = true;
        } else {
            SnsMethodCalculate.markEndTimeMs("isNumeric", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
            z16 = false;
        }
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("filterId", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
            return str;
        }
        SnsMethodCalculate.markEndTimeMs("filterId", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
        return "";
    }

    public static String c(String str) {
        SnsMethodCalculate.markStartTimeMs("filterNull", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("filterNull", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
            return "";
        }
        SnsMethodCalculate.markEndTimeMs("filterNull", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
        return str;
    }

    public static String d(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("pullTimeLineXml", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
        x xVar = new x();
        HashMap map = new HashMap();
        xVar.e("TimelineObject");
        xVar.e(d4.COL_ID);
        String str = timeLineObject.Id;
        if (str == null || str.equals("")) {
            xVar.d("0");
        } else {
            xVar.d(timeLineObject.Id + "");
        }
        xVar.b(d4.COL_ID);
        if (timeLineObject.UserName != null) {
            xVar.e(d4.COL_USERNAME);
            xVar.h(timeLineObject.UserName + "");
            xVar.b(d4.COL_USERNAME);
        }
        xVar.e("createTime");
        xVar.h(timeLineObject.CreateTime + "");
        xVar.b("createTime");
        xVar.e("contentDescShowType");
        xVar.g(timeLineObject.contentDescShowType);
        xVar.b("contentDescShowType");
        xVar.e("contentDescScene");
        xVar.g(timeLineObject.contentDescScene);
        xVar.b("contentDescScene");
        xVar.e("private");
        xVar.h(timeLineObject.Privated + "");
        xVar.b("private");
        d8 d8Var = timeLineObject.AppInfo;
        if (d8Var != null && !x8.K0(d8Var.f397209d)) {
            xVar.e("appInfo");
            xVar.e(d4.COL_ID);
            xVar.h(c(timeLineObject.AppInfo.f397209d));
            xVar.b(d4.COL_ID);
            xVar.e(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            xVar.h(c(timeLineObject.AppInfo.f397210e));
            xVar.b(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            xVar.e("isHidden");
            xVar.g(timeLineObject.AppInfo.f397215m);
            xVar.b("isHidden");
            xVar.e("appName");
            xVar.h(c(timeLineObject.AppInfo.f397211f));
            xVar.b("appName");
            xVar.e("installUrl");
            xVar.h(c(timeLineObject.AppInfo.f397212g));
            xVar.b("installUrl");
            xVar.e("fromUrl");
            xVar.h(c(timeLineObject.AppInfo.f397213h));
            xVar.b("fromUrl");
            xVar.b("appInfo");
        }
        t26 t26Var = timeLineObject.streamvideo;
        if (t26Var != null && !x8.K0(t26Var.f410417d)) {
            xVar.e("streamvideo");
            xVar.e("streamvideourl");
            xVar.h(c(timeLineObject.streamvideo.f410417d));
            xVar.b("streamvideourl");
            xVar.e("streamvideototaltime");
            xVar.g(timeLineObject.streamvideo.f410418e);
            xVar.b("streamvideototaltime");
            xVar.e("streamvideotitle");
            xVar.h(c(timeLineObject.streamvideo.f410421h));
            xVar.b("streamvideotitle");
            xVar.e("streamvideowording");
            xVar.h(c(timeLineObject.streamvideo.f410419f));
            xVar.b("streamvideowording");
            xVar.e("streamvideoweburl");
            xVar.h(c(timeLineObject.streamvideo.f410420g));
            xVar.b("streamvideoweburl");
            xVar.e("streamvideothumburl");
            xVar.h(c(timeLineObject.streamvideo.f410422i));
            xVar.b("streamvideothumburl");
            xVar.e("streamvideoaduxinfo");
            xVar.h(c(timeLineObject.streamvideo.f410423m));
            xVar.b("streamvideoaduxinfo");
            xVar.e("streamvideopublishid");
            xVar.h(c(timeLineObject.streamvideo.f410424n));
            xVar.b("streamvideopublishid");
            xVar.b("streamvideo");
        }
        ux6 ux6Var = timeLineObject.webSearchInfo;
        if (ux6Var != null && !x8.K0(ux6Var.f412057d)) {
            xVar.e("websearch");
            xVar.e("relevant_vid");
            xVar.h(c(timeLineObject.webSearchInfo.f412057d));
            xVar.b("relevant_vid");
            xVar.e("relevant_expand");
            xVar.h(c(timeLineObject.webSearchInfo.f412058e));
            xVar.b("relevant_expand");
            xVar.e("relevant_pre_searchid");
            xVar.h(c(timeLineObject.webSearchInfo.f412059f));
            xVar.b("relevant_pre_searchid");
            xVar.e("relevant_shared_openid");
            xVar.h(c(timeLineObject.webSearchInfo.f412060g));
            xVar.b("relevant_shared_openid");
            xVar.e("rec_category");
            xVar.h(c(timeLineObject.webSearchInfo.f412061h + ""));
            xVar.b("rec_category");
            xVar.e("shareUrl");
            xVar.h(c(timeLineObject.webSearchInfo.f412063m));
            xVar.b("shareUrl");
            xVar.e("shareTitle");
            xVar.h(c(timeLineObject.webSearchInfo.f412064n));
            xVar.b("shareTitle");
            xVar.e("shareDesc");
            xVar.h(c(timeLineObject.webSearchInfo.f412065o));
            xVar.b("shareDesc");
            xVar.e("shareImgUrl");
            xVar.h(c(timeLineObject.webSearchInfo.f412066p));
            xVar.b("shareImgUrl");
            xVar.e("shareString");
            xVar.h(c(timeLineObject.webSearchInfo.f412067q));
            xVar.b("shareString");
            xVar.e("shareStringUrl");
            xVar.h(c(timeLineObject.webSearchInfo.f412068r));
            xVar.b("shareStringUrl");
            xVar.e(oa.b.SOURCE);
            xVar.h(c(timeLineObject.webSearchInfo.f412069s));
            xVar.b(oa.b.SOURCE);
            xVar.e("strPlayCount");
            xVar.h(c(timeLineObject.webSearchInfo.f412062i));
            xVar.b("strPlayCount");
            xVar.e("titleUrl");
            xVar.h(c(timeLineObject.webSearchInfo.f412071u));
            xVar.b("titleUrl");
            xVar.e("extReqParams");
            xVar.h(c(timeLineObject.webSearchInfo.f412072v));
            xVar.b("extReqParams");
            xVar.e("tagList");
            xVar.h(c(timeLineObject.webSearchInfo.f412073w));
            xVar.b("tagList");
            xVar.e(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID);
            xVar.h(c(timeLineObject.webSearchInfo.f412074x + ""));
            xVar.b(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID);
            xVar.e("thumbUrl");
            xVar.h(c(timeLineObject.webSearchInfo.f412075y));
            xVar.b("thumbUrl");
            xVar.e("shareTag");
            xVar.h(c(timeLineObject.webSearchInfo.f412076z));
            xVar.b("shareTag");
            xVar.b("websearch");
        }
        xVar.e("contentDesc");
        xVar.h(c(timeLineObject.ContentDesc));
        xVar.b("contentDesc");
        xVar.e("contentattr");
        xVar.h(timeLineObject.contentattr + "");
        xVar.b("contentattr");
        xVar.e("sourceUserName");
        xVar.h(c(timeLineObject.sourceUserName));
        xVar.b("sourceUserName");
        xVar.e("publicUserName");
        xVar.h(c(timeLineObject.publicUserName));
        xVar.b("publicUserName");
        xVar.e("sourceNickName");
        xVar.h(c(timeLineObject.sourceNickName));
        xVar.b("sourceNickName");
        xVar.e("publicBrandContactType");
        xVar.g(timeLineObject.publicBrandContactType);
        xVar.b("publicBrandContactType");
        xVar.e("statisticsData");
        xVar.h(c(timeLineObject.statisticsData));
        xVar.b("statisticsData");
        xVar.e("weappInfo");
        xVar.e("appUserName");
        xVar.h(c(timeLineObject.weappInfo.f398540d));
        xVar.b("appUserName");
        xVar.e("pagePath");
        xVar.h(c(timeLineObject.weappInfo.f398541e));
        xVar.b("pagePath");
        xVar.e(ProviderConstants.API_COLNAME_FEATURE_VERSION);
        xVar.h(c(timeLineObject.weappInfo.f398542f + ""));
        xVar.b(ProviderConstants.API_COLNAME_FEATURE_VERSION);
        xVar.e("isHidden");
        xVar.g(timeLineObject.AppInfo.f397215m);
        xVar.b("isHidden");
        xVar.e("debugMode");
        xVar.h(c(timeLineObject.weappInfo.f398543g + ""));
        xVar.b("debugMode");
        xVar.e("shareActionId");
        xVar.h(c(timeLineObject.weappInfo.f398544h));
        xVar.b("shareActionId");
        xVar.e("isGame");
        xVar.h(c(timeLineObject.weappInfo.f398545i + ""));
        xVar.b("isGame");
        xVar.e("messageExtraData");
        xVar.h(c(timeLineObject.weappInfo.f398546m));
        xVar.b("messageExtraData");
        xVar.e("subType");
        xVar.h(c(timeLineObject.weappInfo.f398547n + ""));
        xVar.b("subType");
        xVar.e("preloadResources");
        xVar.h(c(timeLineObject.weappInfo.f398548o));
        xVar.b("preloadResources");
        xVar.b("weappInfo");
        xVar.e("canvasInfoXml");
        xVar.h(c(timeLineObject.canvasInfo));
        xVar.b("canvasInfoXml");
        i24 i24Var = timeLineObject.Location;
        if (i24Var != null) {
            float f16 = i24Var.f401270d;
            float f17 = i24Var.f401271e;
            if (f16 != -1000.0f && f17 != -1000.0f) {
                map.clear();
                map.put("longitude", timeLineObject.Location.f401270d + "");
                map.put("latitude", timeLineObject.Location.f401271e + "");
                map.put("city", x8.p(c(timeLineObject.Location.f401272f)));
                map.put("poiName", x8.p(c(timeLineObject.Location.f401273g)));
                map.put("poiAddress", x8.p(c(timeLineObject.Location.f401274h)));
                map.put("poiScale", timeLineObject.Location.f401278o + "");
                map.put("poiClassifyId", c(timeLineObject.Location.f401275i));
                map.put("poiClassifyType", timeLineObject.Location.f401276m + "");
                map.put("poiClickableStatus", timeLineObject.Location.f401279p + "");
                xVar.f(oa.b.LOCATION, map);
                xVar.b(oa.b.LOCATION);
            }
        }
        xVar.e("ContentObject");
        xVar.e("contentStyle");
        xVar.h(timeLineObject.ContentObj.f408747e + "");
        xVar.b("contentStyle");
        xVar.e("contentSubStyle");
        xVar.h(timeLineObject.ContentObj.f408751i + "");
        xVar.b("contentSubStyle");
        xVar.e(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        xVar.h(c(timeLineObject.ContentObj.f408748f));
        xVar.b(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        xVar.e("description");
        xVar.h(c(timeLineObject.ContentObj.f408746d));
        xVar.b("description");
        xVar.e("contentUrl");
        xVar.h(c(timeLineObject.ContentObj.f408749g));
        xVar.b("contentUrl");
        if (!timeLineObject.ContentObj.f408750h.isEmpty()) {
            xVar.e("mediaList");
            Iterator it = timeLineObject.ContentObj.f408750h.iterator();
            while (it.hasNext()) {
                a(xVar, (q84) it.next(), Boolean.FALSE, timeLineObject);
            }
            xVar.b("mediaList");
        }
        if (timeLineObject.ContentObj.F != null) {
            tv0.d dVar = new tv0.d();
            dVar.f367119a = timeLineObject.ContentObj.F;
            xVar.a(dVar.a());
        }
        if (timeLineObject.ContentObj.G != null) {
            new sv5();
            sv5 sv5Var = timeLineObject.ContentObj.G;
            StringBuilder sb6 = new StringBuilder();
            if (sv5Var != null) {
                try {
                    sb6.append("<EcsInfo>");
                    sb6.append("<ecsJumpInfoBase64>");
                    sb6.append(x8.p(sv5Var.f410237d));
                    sb6.append("</ecsJumpInfoBase64>");
                    sb6.append("</EcsInfo>");
                } catch (Exception e16) {
                    m2.n("MicroMsg.SnsEcsShareInfoObject", e16, "makeContent", new Object[0]);
                }
            }
            xVar.a(sb6.toString());
        }
        xVar.f284577a.append(c(timeLineObject.ContentObj.f408752m));
        q64 q64Var = timeLineObject.ContentObj.f408753n;
        if (q64Var != null && q64Var.f408056d != -1) {
            xVar.e("mmreadershare");
            xVar.e("itemshowtype");
            xVar.g(timeLineObject.ContentObj.f408753n.f408056d);
            xVar.b("itemshowtype");
            xVar.e("ispaysubscribe");
            xVar.g(timeLineObject.ContentObj.f408753n.f408066q);
            xVar.b("ispaysubscribe");
            int i16 = timeLineObject.ContentObj.f408753n.f408056d;
            if (i16 == 5 || i16 == 16) {
                xVar.e("pubtime");
                xVar.g(timeLineObject.ContentObj.f408753n.f408061i);
                xVar.b("pubtime");
                xVar.e(TPReportKeys.Common.COMMON_VID);
                xVar.h(timeLineObject.ContentObj.f408753n.f408063n);
                xVar.b(TPReportKeys.Common.COMMON_VID);
                xVar.e("funcflag");
                xVar.g(timeLineObject.ContentObj.f408753n.f408064o);
                xVar.b("funcflag");
                xVar.e("duration");
                xVar.g(timeLineObject.ContentObj.f408753n.f408062m);
                xVar.b("duration");
                xVar.e("digest");
                xVar.h(timeLineObject.ContentObj.f408753n.f408058f);
                xVar.b("digest");
                xVar.e("cover");
                xVar.h(timeLineObject.ContentObj.f408753n.f408065p);
                xVar.b("cover");
                if (!x8.K0(timeLineObject.ContentObj.f408753n.f408063n)) {
                    xVar.e("nativepage");
                    xVar.g(1);
                    xVar.b("nativepage");
                }
                xVar.e("width");
                xVar.g(timeLineObject.ContentObj.f408753n.f408059g);
                xVar.b("width");
                xVar.e("height");
                xVar.g(timeLineObject.ContentObj.f408753n.f408060h);
                xVar.b("height");
            }
            q64 q64Var2 = timeLineObject.ContentObj.f408753n;
            if (q64Var2.f408056d == 8 && q64Var2.f408067r > 0) {
                xVar.e("piccount");
                xVar.g(timeLineObject.ContentObj.f408753n.f408067r);
                xVar.b("piccount");
            }
            xVar.b("mmreadershare");
        }
        if (timeLineObject.ContentObj.f408754o != null) {
            new um2();
            xVar.a(h4.f(timeLineObject.ContentObj.f408754o));
        }
        if (timeLineObject.ContentObj.f408762w != null) {
            new rh4();
            xVar.a(gb.a(timeLineObject.ContentObj.f408762w));
        }
        if (timeLineObject.ContentObj.f408759t != null) {
            new l94();
            xVar.a(h4.i(timeLineObject.ContentObj.f408759t));
        }
        if (timeLineObject.ContentObj.f408755p != null) {
            new wm2();
            xVar.a(h4.h(timeLineObject.ContentObj.f408755p));
        }
        if (timeLineObject.ContentObj.f408761v != null) {
            new wm2();
            wm2 wm2Var = timeLineObject.ContentObj.f408761v;
            ((f5) n0.c(f5.class)).getClass();
            xVar.a(h4.a(((Number) ((o32.g) ((oh5.n) a20.f119212s3).getValue()).p()).intValue(), h4.h(wm2Var)));
        }
        if (timeLineObject.ContentObj.f408764y != null) {
            new wm2();
            xVar.a(h4.a(4, h4.h(timeLineObject.ContentObj.f408764y)));
        }
        if (timeLineObject.ContentObj.C != null) {
            new wm2();
            xVar.a(h4.a(6, h4.h(timeLineObject.ContentObj.C)));
        }
        if (timeLineObject.ContentObj.A != null) {
            new a96();
            a96 shareObj = timeLineObject.ContentObj.A;
            ((m4) ((k9) n0.c(k9.class))).getClass();
            kotlin.jvm.internal.o.g(shareObj, "shareObj");
            xVar.a(r74.g.a(shareObj));
        }
        if (timeLineObject.ContentObj.f408756q != null) {
            tv0.q qVar = new tv0.q();
            qVar.f367133a = timeLineObject.ContentObj.f408756q;
            xVar.a(qVar.a());
        }
        if (timeLineObject.ContentObj.f408758s != null) {
            new s12();
            s12 s12Var = timeLineObject.ContentObj.f408758s;
            SnsMethodCalculate.markStartTimeMs("setShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
            kotlin.jvm.internal.o.g(s12Var, "<set-?>");
            SnsMethodCalculate.markEndTimeMs("setShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
            SnsMethodCalculate.markStartTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLive");
            SnsMethodCalculate.markStartTimeMs("getShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
            SnsMethodCalculate.markEndTimeMs("getShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
            String strC = h4.c(s12Var);
            kotlin.jvm.internal.o.f(strC, "makeContent(...)");
            SnsMethodCalculate.markEndTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLive");
            xVar.a(strC);
        }
        if (timeLineObject.ContentObj.f408757r != null) {
            new nm2();
            xVar.a(h4.d(timeLineObject.ContentObj.f408757r));
        }
        if (timeLineObject.ContentObj.f408765z != null) {
            new m52();
            m52 m52Var = timeLineObject.ContentObj.f408765z;
            SnsMethodCalculate.markStartTimeMs("setShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
            kotlin.jvm.internal.o.g(m52Var, "<set-?>");
            SnsMethodCalculate.markEndTimeMs("setShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
            SnsMethodCalculate.markStartTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
            SnsMethodCalculate.markStartTimeMs("getShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
            SnsMethodCalculate.markEndTimeMs("getShareObject", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
            String strJ = h4.j(m52Var);
            kotlin.jvm.internal.o.f(strJ, "makeLiveThemeContent(...)");
            SnsMethodCalculate.markEndTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareLiveTheme");
            xVar.a(strJ);
        }
        if (timeLineObject.ContentObj.f408763x != null) {
            new vm2();
            xVar.a(h4.a(2, h4.g(timeLineObject.ContentObj.f408763x)));
        }
        d06 d06Var = timeLineObject.ContentObj.B;
        if (d06Var != null) {
            xVar.e("SpringFestival");
            if (d06Var.f396947d != null) {
                tv0.h hVar = new tv0.h();
                hVar.e(d06Var.f396947d);
                xVar.a(hVar.c());
            }
            xVar.a("<Source>");
            xVar.a(String.valueOf(d06Var.f396948e));
            xVar.a("</Source>");
            xVar.a("<Year>");
            xVar.a(String.valueOf(d06Var.f396949f));
            xVar.a("</Year>");
            xVar.b("SpringFestival");
        }
        if (timeLineObject.ContentObj.E != null) {
            new om2();
            om2 om2Var = timeLineObject.ContentObj.E;
            SnsMethodCalculate.markStartTimeMs("setCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
            kotlin.jvm.internal.o.g(om2Var, "<set-?>");
            SnsMethodCalculate.markEndTimeMs("setCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
            SnsMethodCalculate.markStartTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareCollection");
            SnsMethodCalculate.markStartTimeMs("getCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
            SnsMethodCalculate.markEndTimeMs("getCollection", "com.tencent.mm.modelsns.SnsFinderShareCollection");
            String strE = h4.e(om2Var);
            kotlin.jvm.internal.o.f(strE, "makeContent(...)");
            SnsMethodCalculate.markEndTimeMs("makeContent", "com.tencent.mm.modelsns.SnsFinderShareCollection");
            xVar.a(strE);
        }
        LinkedList linkedList = timeLineObject.ContentObj.H;
        if (linkedList != null && !linkedList.isEmpty()) {
            xVar.e("snsExperiments");
            Iterator it5 = timeLineObject.ContentObj.H.iterator();
            while (it5.hasNext()) {
                yv5 yv5Var = (yv5) it5.next();
                xVar.e("experiment");
                xVar.e(d4.COL_ID);
                xVar.h(c(yv5Var.f415566d));
                xVar.b(d4.COL_ID);
                xVar.e("value");
                xVar.h(c(yv5Var.f415567e));
                xVar.b("value");
                xVar.b("experiment");
            }
            xVar.b("snsExperiments");
        }
        xVar.b("ContentObject");
        if (timeLineObject.actionInfo != null) {
            xVar.e("actionInfo");
            if (timeLineObject.actionInfo.f407899m != null) {
                xVar.e("appMsg");
                xVar.e("mediaTagName");
                xVar.d(timeLineObject.actionInfo.f407899m.f404579e);
                xVar.b("mediaTagName");
                xVar.e("messageExt");
                xVar.d(timeLineObject.actionInfo.f407899m.f404580f);
                xVar.b("messageExt");
                xVar.e("messageAction");
                xVar.d(timeLineObject.actionInfo.f407899m.f404581g);
                xVar.b("messageAction");
                xVar.b("appMsg");
            }
            xVar.b("actionInfo");
        }
        d8 d8Var2 = timeLineObject.AppInfo;
        if (d8Var2 != null && !x8.K0(d8Var2.f397209d)) {
            String strReplace = timeLineObject.statExtStr;
            s06 s06Var = new s06();
            if (strReplace != null) {
                try {
                    s06Var.parseFrom(Base64.decode(strReplace, 0));
                } catch (Exception unused) {
                }
            }
            q06 q06Var = new q06();
            s06Var.f409492f = q06Var;
            q06Var.f407875d = timeLineObject.AppInfo.f397209d;
            try {
                strReplace = Base64.encodeToString(s06Var.toByteArray(), 0).replace("\n", "");
            } catch (IOException e17) {
                m2.n("MicroMsg.TimelineConvert", e17, "", new Object[0]);
            }
            timeLineObject.statExtStr = strReplace;
        }
        if (timeLineObject.statExtStr != null) {
            xVar.e("statExtStr");
            xVar.h(timeLineObject.statExtStr + "");
            xVar.b("statExtStr");
        }
        bx3 bx3Var = timeLineObject.liteappInfo;
        if (bx3Var != null && !x8.K0(bx3Var.f395971d)) {
            xVar.e("liteApp");
            xVar.e("appId");
            xVar.h(c(timeLineObject.liteappInfo.f395971d));
            xVar.b("appId");
            xVar.e(ConstantsKinda.INTENT_LITEAPP_PATH);
            xVar.h(c(timeLineObject.liteappInfo.f395972e));
            xVar.b(ConstantsKinda.INTENT_LITEAPP_PATH);
            xVar.e("query");
            xVar.h(c(timeLineObject.liteappInfo.f395973f));
            xVar.b("query");
            xVar.e("istransparent");
            xVar.h(timeLineObject.liteappInfo.f395974g ? "1" : "0");
            xVar.b("istransparent");
            xVar.b("liteApp");
        }
        ky5 ky5Var = timeLineObject.videoTemplate;
        if (ky5Var != null && !x8.K0(ky5Var.f403605e)) {
            xVar.e("VideoTemplate");
            if (timeLineObject.videoTemplate.f403604d != null) {
                xVar.e("Type");
                xVar.h(timeLineObject.videoTemplate.f403604d);
                xVar.b("Type");
            }
            if (timeLineObject.videoTemplate.f403605e != null) {
                xVar.e("TemplateId");
                xVar.h(timeLineObject.videoTemplate.f403605e);
                xVar.b("TemplateId");
            }
            if (timeLineObject.videoTemplate.f403606f != null) {
                xVar.e("MusicId");
                xVar.h(timeLineObject.videoTemplate.f403606f);
                xVar.b("MusicId");
            }
            if (!TextUtils.isEmpty(timeLineObject.videoTemplate.f403610m)) {
                xVar.e("AIModelType");
                xVar.h(timeLineObject.videoTemplate.f403610m);
                xVar.b("AIModelType");
            }
            xVar.e("VersionInfo");
            xVar.e("IosSdkVersionMin");
            xVar.h(timeLineObject.videoTemplate.f403608h + "");
            xVar.b("IosSdkVersionMin");
            xVar.e("AndroidSdkVersionMin");
            xVar.h(timeLineObject.videoTemplate.f403607g + "");
            xVar.b("AndroidSdkVersionMin");
            xVar.b("VersionInfo");
            xVar.b("VideoTemplate");
        }
        if (timeLineObject.gameShareCardObject != null) {
            xVar.e("gameshare");
            xVar.e("appbrandext");
            xVar.e("litegameinfo");
            xVar.h(c(timeLineObject.gameShareCardObject.f398619m));
            xVar.b("litegameinfo");
            xVar.e("appbrandpriority");
            xVar.g(timeLineObject.gameShareCardObject.f398620n);
            xVar.b("appbrandpriority");
            xVar.b("appbrandext");
            xVar.e("liteappext");
            xVar.e("liteappbizdata");
            xVar.h(c(timeLineObject.gameShareCardObject.f398617h));
            xVar.b("liteappbizdata");
            xVar.e("liteapppriority");
            xVar.g(timeLineObject.gameShareCardObject.f398618i);
            xVar.b("liteapppriority");
            xVar.b("liteappext");
            xVar.e("gameshareid");
            xVar.h(c(timeLineObject.gameShareCardObject.f398614e));
            xVar.b("gameshareid");
            xVar.e("sharedata");
            xVar.h(c(timeLineObject.gameShareCardObject.f398613d));
            xVar.b("sharedata");
            xVar.e("isvideo");
            xVar.g(timeLineObject.gameShareCardObject.f398615f);
            xVar.b("isvideo");
            xVar.e("duration");
            xVar.g(timeLineObject.gameShareCardObject.f398616g);
            xVar.b("duration");
            xVar.b("gameshare");
        }
        xVar.b("TimelineObject");
        String strC2 = xVar.c();
        if (da.c(strC2, "TimelineObject", null) != null) {
            SnsMethodCalculate.markEndTimeMs("pullTimeLineXml", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
            return strC2;
        }
        m2.d("MicroMsg.TimelineConvert", "xml is error");
        SnsMethodCalculate.markEndTimeMs("pullTimeLineXml", "com.tencent.mm.plugin.sns.snstimeline.TimelineConvert");
        return "";
    }
}
