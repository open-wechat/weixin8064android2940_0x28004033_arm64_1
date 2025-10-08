package nq4;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import b45.u5;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.y6;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import ds.i0;
import iw1.d0;
import iw1.e0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import kotlin.jvm.internal.o;
import nt0.kc;
import oh5.l;
import org.json.JSONException;
import org.json.JSONObject;
import p53.s1;
import wk5.n0;

/* loaded from: classes7.dex */
public final class i {

    /* renamed from: a */
    public static final i f313373a = new i();

    /* renamed from: b */
    public static String f313374b = "";

    /* renamed from: c */
    public static String f313375c;

    /* renamed from: d */
    public static String f313376d;

    /* renamed from: e */
    public static final HashSet f313377e;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("send_text");
        hashSet.add("send_message");
        hashSet.add("send_big_emoji");
        hashSet.add("send_appbrand");
        hashSet.add("send_message_finder_card");
        hashSet.add("send_message_biz_card");
        hashSet.add("send_message_emoji");
        hashSet.add("open_appbrand");
        hashSet.add("open_music_video");
        hashSet.add("open_finder_profile");
        hashSet.add("open_biz_profile");
        hashSet.add("send_img");
        hashSet.add("open_url_on_pc");
        hashSet.add("verify_identity");
        hashSet.add("verify_identity_token");
        hashSet.add("check_identity_token");
        hashSet.add("verify_file");
        f313377e = hashSet;
    }

    public final boolean a(c cVar) {
        if (cVar == null) {
            return false;
        }
        return kc.a() - r4.H("mmkv_wetype").getLong("mmkv_key_voice_to_text_after_config_insert_last_time", 0L) > ((long) cVar.f313356c) * 3600000 && r4.H("mmkv_wetype").getLong("mmkv_key_voice_to_text_after_config_insert_time", 0L) < ((long) cVar.f313357d);
    }

    public final boolean b(b bVar) {
        if (bVar == null) {
            m2.s("MicroMsg.WxImeHelper", "checkIfNeedShowFullTextGuide: textGuide == null ", null);
            return false;
        }
        boolean z16 = r4.H("mmkv_wetype").getBoolean("mmkv_key_full_text_config_has_click", false);
        StringBuilder sb6 = new StringBuilder("checkIfNeedShowFullTextGuide: hasClick(");
        sb6.append(z16);
        sb6.append(',');
        int i16 = bVar.f313353e;
        sb6.append((i16 & 1) == 1);
        sb6.append(')');
        m2.j("MicroMsg.WxImeHelper", sb6.toString(), null);
        if (z16) {
            if ((i16 & 1) == 1) {
                return false;
            }
        }
        long jA = kc.a() - r4.H("mmkv_wetype").getLong("mmkv_key_full_text_config_insert_last_time", 0L);
        StringBuilder sb7 = new StringBuilder("checkIfNeedShowFullTextGuide: interval(");
        sb7.append(jA);
        sb7.append(',');
        int i17 = bVar.f313350b;
        sb7.append(i17);
        sb7.append(')');
        m2.j("MicroMsg.WxImeHelper", sb7.toString(), null);
        if (jA < i17 * 3600000) {
            return false;
        }
        long j16 = r4.H("mmkv_wetype").getLong("mmkv_key_full_text_config_insert_count", 0L);
        StringBuilder sb8 = new StringBuilder("checkIfNeedShowFullTextGuide: maxCount(");
        sb8.append(j16);
        sb8.append(", ");
        int i18 = bVar.f313351c;
        sb8.append(i18);
        sb8.append(')');
        m2.j("MicroMsg.WxImeHelper", sb8.toString(), null);
        if (j16 >= i18) {
            return false;
        }
        long j17 = r4.H("mmkv_wetype").getLong("mmkv_key_scene_full_text_config_start_timestamp", 0L);
        long jA2 = kc.a() - j17;
        StringBuilder sb9 = new StringBuilder("checkIfNeedShowFullTextGuide: curAliveTime(");
        sb9.append(j17);
        sb9.append(", ");
        sb9.append(jA2);
        sb9.append(", ");
        int i19 = bVar.f313352d;
        sb9.append(i19);
        sb9.append(')');
        m2.j("MicroMsg.WxImeHelper", sb9.toString(), null);
        return jA2 < ((long) i19) * 3600000;
    }

    public final boolean c(Bundle bundle, String str, String str2) throws IOException {
        if (bundle.getBoolean("f_t_f_pfd", false)) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) bundle.getParcelable(str);
            if (parcelFileDescriptor == null) {
                m2.s("MicroMsg.WxImeHelper", "fileReplacePfdToPath: pfd null", null);
                return false;
            }
            String strE = f313373a.e();
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
            y6 y6Var = new y6(new r6(strE));
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i16 = fileInputStream.read(bArr);
                    if (i16 <= 0) {
                        break;
                    }
                    y6Var.write(bArr, 0, i16);
                }
                bundle.putString(str2, strE);
            } catch (Exception e16) {
                m2.e("MicroMsg.WxImeHelper", "fileReplace exception:" + e16.getMessage(), null);
                return false;
            } finally {
                fileInputStream.close();
                y6Var.close();
                parcelFileDescriptor.close();
                bundle.remove(str);
            }
        }
        return true;
    }

    public final String d() {
        ContentResolver contentResolver = a3.f181960a.getContentResolver();
        ArrayList arrayList = new ArrayList();
        arrayList.add("default_input_method");
        arrayList.add(contentResolver);
        Object obj = new Object();
        Collections.reverse(arrayList);
        String str = (String) ie0.a.k(obj, arrayList.toArray(), "com/tencent/mm/pluginsdk/wxime/WxImeHelper", "getCurIme", "()Ljava/lang/String;", "android/provider/Settings$Secure", "getString", "(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;");
        m2.j("MicroMsg.WxImeHelper", "getCurIme: " + str, null);
        return str != null ? (String) n0.b0(str, new String[]{"/"}, false, 0, 6, null).get(0) : "";
    }

    public final String e() {
        StringBuilder sb6 = new StringBuilder();
        r7 r7Var = q7.f199827a;
        sb6.append(vj0.b.i0("ime").t());
        sb6.append(File.separator);
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        w6.e(string);
        return string;
    }

    public final String f(boolean z16) {
        String string = r4.H("mmkv_wetype").getString("mmkv_key_verify_token_wx_id", "");
        String strX = string != null ? string : "";
        if (z16 || x8.K0(strX)) {
            strX = x8.X(16);
            r4.H("mmkv_wetype").putString("mmkv_key_verify_token_wx_id", strX);
        }
        m2.j("MicroMsg.WxImeHelper", "getTempWxId result:" + strX, null);
        o.d(strX);
        return strX;
    }

    public final c g() throws JSONException {
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        PackageManager packageManager = context.getPackageManager();
        o.f(packageManager, "getPackageManager(...)");
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage("com.tencent.wetype");
        if (packageManager.resolveActivity(intent, 0) != null) {
            return null;
        }
        String strFa = ((oy1.e) ((e0) bv4.n0.c(e0.class))).Fa(d0.clicfg_voice_to_text_after_send_wetype_tips_config, "{}", true);
        if (!x8.K0(strFa) && !x8.D0("{}", strFa)) {
            try {
                JSONObject jSONObject = new JSONObject(strFa);
                JSONObject jSONObject2 = jSONObject.getJSONObject(MimeTypes.BASE_TYPE_TEXT);
                String str = "simplified_chinese";
                if (!k2.l()) {
                    if (k2.m()) {
                        str = "traditional_chinese";
                    } else if (!k2.j()) {
                        str = "english";
                    }
                }
                JSONObject jSONObject3 = jSONObject2.getJSONObject(str);
                String string = jSONObject3.getString("content");
                String string2 = jSONObject3.getString("match");
                int i16 = jSONObject.getInt("interval");
                int i17 = jSONObject.getInt("max_time");
                if (!x8.K0(string) && !x8.K0(string2)) {
                    o.d(string);
                    o.d(string2);
                    c cVar = new c(string, string2, i16, i17);
                    if (a(cVar)) {
                        return cVar;
                    }
                }
                return null;
            } catch (Exception e16) {
                m2.e("MicroMsg.WxImeHelper", "getVoiceToTextAfterSendText, fail, reason:" + e16.getMessage(), null);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:331:0x0193, code lost:
    
        if (r0 == false) goto L332;
     */
    /* JADX WARN: Removed duplicated region for block: B:415:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x08a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(android.view.View r36, java.lang.String r37, java.lang.String r38, android.os.Bundle r39, com.tencent.mm.pluginsdk.ui.chat.v4 r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nq4.i.h(android.view.View, java.lang.String, java.lang.String, android.os.Bundle, com.tencent.mm.pluginsdk.ui.chat.v4):boolean");
    }

    public final void i(Context context, Bundle bundle, d dVar) {
        String string = bundle.getString("pc_open_url", "");
        String string2 = bundle.getString("pc_open_title", string);
        String string3 = bundle.getString("pc_open_title", "");
        String string4 = bundle.getString("pc_open_title", "");
        if (string == null || string.length() == 0) {
            m2.e("MicroMsg.WxImeHelper", "openUrlOnPc Fail(empty url) url:" + string + ", title:" + string2, null);
            d.b(dVar, -1L, null, null, 6, null);
            return;
        }
        if (!((mx2.i) bv4.n0.c(mx2.i.class)).of()) {
            m2.e("MicroMsg.WxImeHelper", "openUrlOnPc Fail(pc not ready) url:" + string + ", title:" + string2, null);
            d.b(dVar, 4L, null, null, 6, null);
            return;
        }
        o.d(string2);
        o.d(string);
        o.d(string3);
        HandOffURL handOffURL = new HandOffURL(string2, string, string3, 0, null, null, null, null, 248, null);
        o.d(string4);
        handOffURL.setNickname(string4);
        m2.j("MicroMsg.WxImeHelper", "openUrlOnPc Success(send success) url:" + string + ", title:" + string2, null);
        ((mx2.i) bv4.n0.c(mx2.i.class)).F5(handOffURL);
        d.b(dVar, 0L, null, null, 6, null);
    }

    public final void j(Context context, Bundle bundle, String str, d dVar) {
        String string = bundle.getString("imgUid", "");
        if (!c(bundle, "imgPfd", "imgPath")) {
            d.b(dVar, 5L, null, null, 6, null);
            m2.s("MicroMsg.WxImeHelper", "shareImg: fileReplacePfdToPath false.", null);
            return;
        }
        String string2 = bundle.getString("imgPath", "");
        m2.j("MicroMsg.WxImeHelper", "shareImg() called with: context = " + context + ", imgPath = " + string2 + ", toUser = " + str + " imgUid:" + string, null);
        if (!x8.W0(Uri.parse(string2))) {
            d.b(dVar, 3L, null, null, 6, null);
            m2.s("MicroMsg.WxImeHelper", "shareImg: isUriSafeToBeCopySrc false: no safe", null);
            return;
        }
        ((cs.c) ((i0) bv4.n0.c(i0.class))).getClass();
        if (w.d(string2)) {
            ((u5) s1.a()).ya(context, str, string2, 1, "", "", null);
            j.a(j.f313378a, 2L, 2, null, null, null, null, null, null, null, string, 508, null);
        } else {
            d.b(dVar, 3L, null, null, 6, null);
            m2.s("MicroMsg.WxImeHelper", "shareImg: checkFileValid is false ", null);
        }
    }

    public final l k(String str) {
        String string = r4.H("mmkv_wetype").getString("mmkv_key_verify_token_success_str", "");
        m2.j("MicroMsg.WxImeHelper", "verifyIdentityTokenValid curToken:" + string + ", identityToken:" + str, null);
        if (!x8.D0(string, str)) {
            Boolean bool = Boolean.FALSE;
            return new l(bool, bool);
        }
        long j16 = r4.H("mmkv_wetype").getLong("mmkv_key_verify_token_valid_time", 0L);
        long jB = kc.b();
        m2.j("MicroMsg.WxImeHelper", "verifyIdentityTokenValid validTimestamp:" + j16 + ", current:" + jB, null);
        return new l(Boolean.TRUE, Boolean.valueOf(j16 > jB));
    }
}
