package com.tencent.mm.plugin.downloader_app.model;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a */
    public String f91871a;

    /* renamed from: b */
    public String f91872b;

    /* renamed from: c */
    public String f91873c;

    /* renamed from: d */
    public String f91874d;

    /* renamed from: e */
    public String f91875e;

    /* renamed from: f */
    public String f91876f;

    /* renamed from: g */
    public long f91877g;

    /* renamed from: h */
    public String f91878h;

    /* renamed from: i */
    public int f91879i;

    /* renamed from: j */
    public String f91880j;

    /* renamed from: k */
    public int f91881k;

    /* renamed from: l */
    public boolean f91882l;

    /* renamed from: n */
    public int f91884n;

    /* renamed from: o */
    public int f91885o;

    /* renamed from: p */
    public int f91886p;

    /* renamed from: q */
    public int f91887q;

    /* renamed from: r */
    public int f91888r;

    /* renamed from: s */
    public boolean f91889s;

    /* renamed from: t */
    public LinkedList f91890t;

    /* renamed from: m */
    public boolean f91883m = true;

    /* renamed from: u */
    public boolean f91891u = false;

    public static a a(JSONObject jSONObject) {
        a aVar = new a();
        if (jSONObject == null) {
            return aVar;
        }
        aVar.f91873c = jSONObject.optString("taskName");
        aVar.f91871a = jSONObject.optString("taskUrl");
        aVar.f91872b = jSONObject.optString("alterUrl");
        aVar.f91877g = jSONObject.optLong("taskSize");
        aVar.f91878h = jSONObject.optString("fileMd5");
        aVar.f91880j = jSONObject.optString("extInfo");
        aVar.f91884n = x8.O(jSONObject.optString("fileType"), 0);
        aVar.f91874d = jSONObject.optString("appId");
        aVar.f91875e = jSONObject.optString("rawAppId");
        aVar.f91876f = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        aVar.f91881k = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        aVar.f91879i = jSONObject.optInt("downloaderType", 1);
        aVar.f91882l = jSONObject.optBoolean("downloadInWifi", false);
        aVar.f91891u = jSONObject.optInt("ignoreNetwork", 0) == 1;
        return aVar;
    }

    public static a b(JSONObject jSONObject) {
        a aVar = new a();
        if (jSONObject == null) {
            return aVar;
        }
        aVar.f91873c = jSONObject.optString("task_name");
        aVar.f91871a = jSONObject.optString("task_url");
        aVar.f91872b = jSONObject.optString("alternative_url");
        aVar.f91877g = jSONObject.optLong("task_size");
        aVar.f91878h = jSONObject.optString("file_md5");
        aVar.f91880j = jSONObject.optString("extInfo");
        aVar.f91884n = x8.O(jSONObject.optString("fileType"), 0);
        aVar.f91874d = jSONObject.optString("appid");
        aVar.f91875e = jSONObject.optString("raw_appid");
        aVar.f91876f = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        aVar.f91881k = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        aVar.f91879i = jSONObject.optInt("downloader_type", 1);
        aVar.f91882l = jSONObject.optBoolean("download_in_wifi", false);
        aVar.f91885o = jSONObject.optInt("download_type", 1);
        aVar.f91886p = jSONObject.optInt("uiarea");
        aVar.f91887q = jSONObject.optInt("notice_id");
        aVar.f91888r = jSONObject.optInt(TPDownloadProxyEnum.USER_SSID);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("fileSectionMd5");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            aVar.f91890t = new LinkedList();
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                if (jSONObjectOptJSONObject != null) {
                    ks1.a aVar2 = new ks1.a();
                    aVar2.f293859d = jSONObjectOptJSONObject.optLong("android_md5_section_begin");
                    aVar2.f293860e = jSONObjectOptJSONObject.optLong("android_md5_section_end");
                    aVar2.f293861f = jSONObjectOptJSONObject.optString("android_md5_section_md5");
                    aVar.f91890t.add(aVar2);
                }
            }
        }
        aVar.f91891u = jSONObject.optInt("ignoreNetwork", 0) == 1;
        return aVar;
    }

    public static a c(Map map) {
        a aVar = new a();
        if (map == null) {
            return aVar;
        }
        aVar.f91873c = (String) map.get("task_name");
        aVar.f91871a = (String) map.get("task_url");
        aVar.f91872b = (String) map.get("alternative_url");
        aVar.f91877g = x8.U((String) map.get("task_size"), 0L);
        aVar.f91878h = (String) map.get("file_md5");
        aVar.f91880j = (String) map.get("extInfo");
        aVar.f91884n = x8.O((String) map.get("fileType"), 0);
        aVar.f91874d = (String) map.get("appid");
        aVar.f91875e = (String) map.get("raw_appid");
        aVar.f91876f = (String) map.get("package_name");
        aVar.f91881k = x8.O((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 1000);
        aVar.f91879i = x8.O((String) map.get("downloader_type"), 1);
        aVar.f91885o = x8.O((String) map.get("download_type"), 1);
        aVar.f91886p = x8.O((String) map.get("uiarea"), 0);
        aVar.f91887q = x8.O((String) map.get("notice_id"), 0);
        aVar.f91888r = x8.O((String) map.get(TPDownloadProxyEnum.USER_SSID), 0);
        String str = (String) map.get("fileSectionMd5");
        if (!x8.K0(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                if (jSONArray.length() > 0) {
                    aVar.f91890t = new LinkedList();
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                        if (jSONObjectOptJSONObject != null) {
                            ks1.a aVar2 = new ks1.a();
                            aVar2.f293859d = jSONObjectOptJSONObject.optLong("android_md5_section_begin");
                            aVar2.f293860e = jSONObjectOptJSONObject.optLong("android_md5_section_end");
                            aVar2.f293861f = jSONObjectOptJSONObject.optString("android_md5_section_md5");
                            aVar.f91890t.add(aVar2);
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
        aVar.f91891u = x8.O((String) map.get("ignoreNetwork"), 0) == 1;
        return aVar;
    }
}
