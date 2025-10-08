package sh4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.util.Pair;
import bv4.n0;
import com.tencent.mm.plugin.newtips.model.q;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import iw1.c0;
import iw1.e0;
import j60.p;
import kotlin.jvm.internal.o;
import nt0.kc;
import org.json.JSONObject;
import wq4.f96;

/* loaded from: classes9.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f356494a = new n();

    public final boolean a(m mVar) {
        if (mVar == null) {
            m2.s("MicroMsg.WebSearch.WxImeEmojiSearchHelper", "checkIfNeeShowTips: textGuide == null ", null);
            return false;
        }
        boolean z16 = r4.H("mmkv_wetype_scene_emoji_search").getBoolean("mmkv_key_scene_emoji_search_config_has_click", false);
        StringBuilder sb6 = new StringBuilder("getEmojiSearchTips: hasClick(");
        sb6.append(z16);
        sb6.append(',');
        int i16 = mVar.f356493e;
        sb6.append((i16 & 1) == 1);
        sb6.append(')');
        m2.j("MicroMsg.WebSearch.WxImeEmojiSearchHelper", sb6.toString(), null);
        if (z16) {
            if ((i16 & 1) == 1) {
                return false;
            }
        }
        long jC = kc.c() - r4.H("mmkv_wetype_scene_emoji_search").getLong("mmkv_key_scene_emoji_search_config_insert_last_timestamp", 0L);
        StringBuilder sb7 = new StringBuilder("getEmojiSearchTips: interval(");
        sb7.append(jC);
        sb7.append(',');
        int i17 = mVar.f356490b;
        sb7.append(i17);
        sb7.append(')');
        m2.j("MicroMsg.WebSearch.WxImeEmojiSearchHelper", sb7.toString(), null);
        if (jC < i17 * 3600000) {
            return false;
        }
        long j16 = r4.H("mmkv_wetype_scene_emoji_search").getLong("mmkv_key_scene_emoji_search_config_insert_count", 0L);
        StringBuilder sb8 = new StringBuilder("getEmojiSearchTips: maxCount(");
        sb8.append(j16);
        sb8.append(", ");
        int i18 = mVar.f356491c;
        sb8.append(i18);
        sb8.append(')');
        m2.j("MicroMsg.WebSearch.WxImeEmojiSearchHelper", sb8.toString(), null);
        if (j16 >= i18) {
            return false;
        }
        if (r4.H("mmkv_wetype_scene_emoji_search").getLong("mmkv_key_scene_emoji_search_config_start_timestamp", 0L) == 0) {
            m2.j("MicroMsg.WebSearch.WxImeEmojiSearchHelper", "fixStartTime!!!", null);
            r4.H("mmkv_wetype_scene_emoji_search").putLong("mmkv_key_scene_emoji_search_config_start_timestamp", kc.c());
        }
        long j17 = r4.H("mmkv_wetype_scene_emoji_search").getLong("mmkv_key_scene_emoji_search_config_start_timestamp", kc.c());
        long jC2 = kc.c() - j17;
        StringBuilder sb9 = new StringBuilder("getEmojiSearchTips: curAliveTime(");
        sb9.append(j17);
        sb9.append(", ");
        sb9.append(jC2);
        sb9.append(", ");
        int i19 = mVar.f356492d;
        sb9.append(i19);
        sb9.append(')');
        m2.j("MicroMsg.WebSearch.WxImeEmojiSearchHelper", sb9.toString(), null);
        return jC2 < ((long) i19) * 3600000;
    }

    public final m b() {
        String str;
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        PackageManager packageManager = context.getPackageManager();
        o.f(packageManager, "getPackageManager(...)");
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage("com.tencent.wetype");
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        StringBuilder sb6 = new StringBuilder("ifInstallWeType: ");
        sb6.append(resolveInfoResolveActivity != null);
        m2.j("MicroMsg.WebSearch.WxImeEmojiSearchHelper", sb6.toString(), null);
        if (resolveInfoResolveActivity != null) {
            return null;
        }
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_emoji_search_wetype_guide_config, "{}", true);
        if (!x8.K0(strFa) && !x8.D0("{}", strFa)) {
            try {
                JSONObject jSONObject = new JSONObject(strFa);
                long j16 = jSONObject.getLong("unique_id");
                if (j16 != r4.H("mmkv_wetype_scene_emoji_search").getLong("mmkv_key_scene_emoji_search_text_config_unique_id", 0L)) {
                    m2.j("MicroMsg.WebSearch.WxImeEmojiSearchHelper", "getEmojiSearchTips: uniqueId != curUniqueId", null);
                    r4.H("mmkv_wetype_scene_emoji_search").putLong("mmkv_key_scene_emoji_search_text_config_unique_id", j16);
                    r4.H("mmkv_wetype_scene_emoji_search").putBoolean("mmkv_key_scene_emoji_search_config_has_click", false);
                    r4.H("mmkv_wetype_scene_emoji_search").putLong("mmkv_key_scene_emoji_search_config_insert_last_timestamp", 0L);
                    r4.H("mmkv_wetype_scene_emoji_search").putLong("mmkv_key_scene_emoji_search_config_insert_count", 0L);
                    r4.H("mmkv_wetype_scene_emoji_search").putLong("mmkv_key_scene_emoji_search_config_start_timestamp", kc.c());
                }
                int iOptInt = jSONObject.optInt("interval", 0);
                int iOptInt2 = jSONObject.optInt("max_time", Integer.MAX_VALUE);
                int iOptInt3 = jSONObject.optInt("total_alive_time", Integer.MAX_VALUE);
                int iOptInt4 = jSONObject.optInt("exit_condition_mask", 0);
                JSONObject jSONObject2 = jSONObject.getJSONObject(MimeTypes.BASE_TYPE_TEXT);
                String str2 = "simplified_chinese";
                if (!k2.l()) {
                    if (k2.m()) {
                        str2 = "traditional_chinese";
                    } else if (!k2.j()) {
                        str2 = "english";
                    }
                }
                String string = jSONObject2.getString(str2);
                if (x8.K0(string)) {
                    str = "";
                } else {
                    o.d(string);
                    str = string;
                }
                m mVar = new m(str, iOptInt, iOptInt2, iOptInt3, iOptInt4);
                m2.j("MicroMsg.WebSearch.WxImeEmojiSearchHelper", "getEmojiSearchTips:" + mVar, null);
                if (a(mVar)) {
                    return mVar;
                }
                return null;
            } catch (Exception e16) {
                m2.e("MicroMsg.WebSearch.WxImeEmojiSearchHelper", "getEmojiSearchTips, fail, reason:" + e16.getMessage(), null);
            }
        }
        return null;
    }

    public final boolean c() {
        ((i60.m) ((p) n0.c(p.class))).getClass();
        Pair pairC = jc3.i.ga().c(new nc3.c(50));
        m2.j("MicroMsg.WebSearch.WxImeEmojiSearchHelper", "isShowRedDot: true " + ((q) pairC.first) + ' ' + ((f96) pairC.second), null);
        return pairC.first == q.MMNEWTIPS_SHOWTYPE_REDPOINT && pairC.second != null;
    }
}
