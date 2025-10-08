package com.tencent.mm.vfs;

import com.google.android.gms.measurement.AppMeasurement;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public abstract class x3 {

    /* renamed from: a */
    public static final String[] f199924a = {"Download", "attachment", "image", "image2", "record", "video", "voice2"};

    /* renamed from: b */
    public static final String[] f199925b = {".planCache", "CheckResUpdate_1", "CronetCache", "configlist", "jscache", "jsengine", "surface", "biztest", "webcompt_debug", "mmslot", "tmpScanLicense", "webservice", "CDNTemp", "test_writable", "xlogtest_writable", ".planCache", ".tmp", "AudioRecord", "CDNTemp", "CheckResUpdate", "CheckResUpdate_1", "ClickFlow", "CronetCache", "Diagnostic", "Download", "FailMsgFileCache", "Game", "Handler", "ProcessDetector", "SQLTrace", "ThumbVideoCache", "WebCanvasPkg", "WebviewCache", "appbrand", "avatar", "browser", "card", "configlist", AppMeasurement.CRASH_ORIGIN, "diskcache", "download", "egg_spring", "exdevice", "facedir", "fts", "game", "hbstoryvideo", "hilive", "imagecache", "jscache", "jsengine", "surface", "biztest", "webcompt_debug", "last_avatar_dir", "mail", "mapsdk", "mmslot", "music", "recovery", "regioncode", "taxi_icon", "temp_video_cache", "test_writable", "tmpScanLicense", "trace", "video", "vusericon", "wagamefiles", "wallet", "wallet", "wallet_images", "webcompt", "webservice", "webview_tmpl", "wenote", "wepkg", "wvtemp", "wxacache", "wxafiles", "wxanewfiles", "wxauto", "wxvideocache", "wxvideotmp", "xlog", "xlogtest_writable"};

    public static void a() {
        long j16;
        Object obj;
        long j17 = 0;
        long j18 = com.tencent.mm.sdk.platformtools.r4.G().getLong("storage_migration_report_last_report", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - j18 < 86400000) {
            return;
        }
        Object obj2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("VFS.MigrationStatistics", "Report storage migration", null);
        int i16 = 0;
        try {
            JSONArray jSONArray = new JSONArray(com.tencent.mm.sdk.platformtools.r4.G().getString("storage_migration_report_items", "[]"));
            int length = jSONArray.length();
            int i17 = 0;
            while (i17 < length) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i17);
                if (jSONObjectOptJSONObject == null) {
                    j16 = jCurrentTimeMillis;
                    obj = obj2;
                } else {
                    String strOptString = jSONObjectOptJSONObject.optString("n");
                    long jOptLong = jSONObjectOptJSONObject.optLong("ts", j17);
                    int iOptInt = jSONObjectOptJSONObject.optInt("f", i16);
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("d", i16);
                    j16 = jCurrentTimeMillis;
                    try {
                        long jOptLong2 = jSONObjectOptJSONObject.optLong("a", -1L);
                        if (strOptString.isEmpty()) {
                            obj = null;
                        } else {
                            obj = null;
                            com.tencent.mm.sdk.platformtools.m2.j("VFS.MigrationStatistics", ">> KV: " + strOptString + ", " + iOptInt + ", " + iOptInt2 + ", " + jOptLong2, null);
                            ql3.f.INSTANCE.c(21388, strOptString, 0, 0, "", Long.valueOf(jOptLong), Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2), 0, 0, 0, Long.valueOf(jOptLong2), 0, 0, com.tencent.mm.sdk.platformtools.z.f182620e);
                        }
                    } catch (JSONException e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.n("VFS.MigrationStatistics", e, "Cannot read report json", new Object[0]);
                        com.tencent.mm.sdk.platformtools.r4.G().y("storage_migration_report_last_report", j16);
                    }
                }
                i17++;
                obj2 = obj;
                jCurrentTimeMillis = j16;
                j17 = 0;
                i16 = 0;
            }
            j16 = jCurrentTimeMillis;
        } catch (JSONException e17) {
            e = e17;
            j16 = jCurrentTimeMillis;
        }
        com.tencent.mm.sdk.platformtools.r4.G().y("storage_migration_report_last_report", j16);
    }
}
