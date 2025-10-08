package com.tencent.mm.plugin.lite.jsapi.comms;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class z4 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g */
    public String f135225g = "";

    /* renamed from: h */
    public String f135226h = "";

    /* renamed from: i */
    public String f135227i = "";

    /* renamed from: m */
    public String f135228m = "";

    /* renamed from: n */
    public String f135229n = "";

    /* renamed from: o */
    public String f135230o = "";

    /* renamed from: p */
    public String f135231p = "";

    /* renamed from: q */
    public JSONObject f135232q = null;

    /* renamed from: r */
    public JSONObject f135233r = null;

    public static void z(Bitmap bitmap, String str, String str2) {
        if (bitmap == null) {
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str + str2, true);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendFileMessage", "save temp file failed", null);
        }
    }

    public void A(String str, String str2, String str3, String str4) throws JSONException {
        String str5;
        boolean z16;
        IEmojiInfo iEmojiInfoGa;
        String gifPath = str;
        this.f135225g = gifPath;
        this.f135226h = str2;
        this.f135227i = str4;
        this.f135228m = str3;
        str5 = "";
        if (str4.equals("image")) {
            if (!com.tencent.mm.sdk.platformtools.y1.f(str)) {
                com.tencent.mm.sdk.platformtools.m2.s("LiteAppJsApiSendFileMessage", "sendFileMessage, %s is not image", str);
                this.f134947f.a("sendFileMessage fail, not image file");
                return;
            }
            Activity activity = c() instanceof Activity ? (Activity) c() : null;
            if (com.tencent.mm.sdk.platformtools.y1.c(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiSendFileMessage", "sendFileMessage, gif", null);
                c6 c6Var = new c6();
                w4 w4Var = new w4(this, activity);
                kotlin.jvm.internal.o.g(activity, "activity");
                kotlin.jvm.internal.o.g(gifPath, "gifPath");
                if (((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ma()) {
                    iEmojiInfoGa = null;
                } else {
                    iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ga(w6.q(str));
                    if (iEmojiInfoGa == null) {
                        iEmojiInfoGa = ((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).ga(((com.tencent.mm.feature.emoji.q0) ((com.tencent.mm.feature.emoji.api.z5) bv4.n0.c(com.tencent.mm.feature.emoji.api.z5.class))).da(com.tencent.mm.sdk.platformtools.a3.f181960a, gifPath));
                    }
                }
                boolean z17 = (iEmojiInfoGa == null ? 0L : w6.l(((EmojiInfo) iEmojiInfoGa).X0())) > ((long) ho.c.a());
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                if (iEmojiInfoGa != null) {
                    gifPath = ((EmojiInfo) iEmojiInfoGa).X0();
                }
                boolean z18 = (com.tencent.mm.sdk.platformtools.x.F(gifPath, options) != null && options.outHeight > ho.c.c()) || options.outWidth > ho.c.c();
                if (z17 || z18) {
                    com.tencent.mm.sdk.platformtools.m2.j("LiteAppSendGifToConversation", "doShare, fail since gif illegal", null);
                    tw4.e1.x(activity, activity.getString(R.string.bvm), "", activity.getString(R.string.fz1), new z5(w4Var));
                    return;
                }
                ue.h.a(activity).f(new a6(c6Var, new b6(w4Var)));
                Intent intent = new Intent();
                intent.putExtra("Retr_File_Name", iEmojiInfoGa != null ? ((EmojiInfo) iEmojiInfoGa).getMd5() : "");
                intent.putExtra("Retr_Msg_Type", 5);
                intent.putExtra("Retr_MsgImgScene", 1);
                intent.putExtra("Retr_show_success_tips", false);
                intent.putExtra("content_type_forward_to_wework", 14);
                oq4.l.v(activity, ".ui.transmit.MsgRetransmitUI", intent, c6Var.f135016a);
                return;
            }
        }
        HashMap map = new HashMap();
        map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, gifPath);
        map.put(gl.d4.COL_LOCALID, str2);
        map.put("type", str4);
        map.put("thumbPath", str3);
        JSONObject jSONObject = this.f135233r;
        if (jSONObject != null) {
            map.put("tailInfo", jSONObject.toString());
        }
        JSONObject jSONObject2 = this.f135232q;
        if (jSONObject2 != null ? jSONObject2.optBoolean("isRecentForward", false) : false) {
            String strOptString = this.f135232q.optString("content");
            int iOptInt = this.f135232q.optInt(oa.b.INDEX);
            ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
            ArrayList arrayListYa = new com.tencent.mm.pluginsdk.forward.m().ya();
            for (int i16 = 0; !x8.L0(arrayListYa) && i16 < arrayListYa.size(); i16++) {
                String str6 = ((qo4.k2) arrayListYa.get(i16)).f338532a;
                if (com.tencent.mm.sdk.platformtools.z2.a(str6).equalsIgnoreCase(strOptString) && i16 == iOptInt) {
                    z16 = true;
                    str5 = str6;
                    break;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        if (!(c() instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendFileMessage", "sendfile after close activity", null);
            return;
        }
        Intent intent2 = new Intent();
        intent2.setClass(c(), WxaLiteAppApiProxyUI.class);
        intent2.putExtra("proxyui_action_code_key", 15);
        intent2.putExtra("send_file_message_params", map);
        int i17 = vz2.j.E + 1;
        vz2.j.E = i17;
        vz2.j.F.put(Integer.valueOf(i17), this);
        intent2.putExtra("callback_id", vz2.j.E);
        if (z16 && !x8.K0(str5)) {
            intent2.putExtra("Select_Conv_User", str5);
        }
        Context contextC = c();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiSendFileMessage", "sendFile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        contextC.startActivity((Intent) arrayList.get(0));
        ie0.a.f(contextC, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiSendFileMessage", "sendFile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void B(String videoPath, String str, String str2, String str3) throws JSONException {
        if (!w6.k(str2)) {
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            qc.c cVar = this.f134946e;
            String strQb = ((com.tencent.mm.feature.lite.i) g0Var).Qb(cVar.f335424b, cVar.f335423a, str2);
            if (w6.k(strQb)) {
                str2 = strQb;
            } else if (!x8.K0(str2) && str2.startsWith("http")) {
                ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(str2, new x4(this, str2, videoPath, str, str3));
                return;
            }
        }
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        if (str2 == null || str2.length() == 0) {
            r6 r6Var = new r6(videoPath.concat(ResourcesUtils.JPG));
            try {
                ((e50.i) ((f50.l) bv4.n0.c(f50.l.class))).getClass();
                Bitmap bitmapP = s63.d.p(videoPath);
                if (bitmapP != null) {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapP, 100, Bitmap.CompressFormat.PNG, r6Var.o(), true);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("LiteAppSendVideoMessage", "createThumbFile, fail since " + e16, null);
                r6Var = null;
            }
            str2 = r6Var != null ? r6Var.o() : null;
        }
        A(videoPath, str, str2, str3);
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("param is null");
            return;
        }
        this.f135231p = com.tencent.mm.plugin.lite.logic.p2.e(str, "bundle", null);
        String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        String strOptString2 = jSONObject.optString(gl.d4.COL_LOCALID);
        String strOptString3 = jSONObject.optString("base64ImgStr");
        String strOptString4 = jSONObject.optString("type");
        String strOptString5 = jSONObject.optString("thumbPath");
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        this.f135233r = jSONObject.optJSONObject("tailInfo");
        this.f135232q = jSONObject.optJSONObject("extra");
        if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2) && TextUtils.isEmpty(strOptString3)) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendFileMessage", "sendFileMessage fail, filePath is null", null);
            this.f134947f.a("sendFileMessage fail, filePath is null");
            return;
        }
        if (!strOptString4.equals("image") && !strOptString4.equals("video")) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendFileMessage", "sendFileMessage fail, the file is not image or video", null);
            this.f134947f.a("sendFileMessage fail, the file is not image or video");
            return;
        }
        if (x8.K0(strOptString3) || !strOptString4.equals("image")) {
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, strOptString2);
            } else if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jc(strOptString)) {
                strOptString = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, strOptString);
            } else if (strOptString4.equals("image")) {
                if (!w6.k(strOptString)) {
                    if (!strOptString.startsWith("http")) {
                        this.f134947f.a("sendFileMessage fail, file not found");
                        return;
                    }
                    ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(strOptString, new u4(this, strOptString));
                    return;
                }
            } else if (strOptString4.equals("video") && !w6.k(strOptString)) {
                if (strOptString.startsWith("http")) {
                    d.a(str, strOptString, new v4(this, strOptString5, strOptString4));
                    return;
                } else {
                    this.f134947f.a("sendFileMessage fail, file not found");
                    return;
                }
            }
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = y(strOptString);
            }
            if (strOptString4.equals("image")) {
                A(strOptString, strOptString2, "", strOptString4);
                return;
            } else {
                if (strOptString4.equals("video")) {
                    B(strOptString, strOptString2, strOptString5, strOptString4);
                    return;
                }
                return;
            }
        }
        int iIndexOf = strOptString3.indexOf(";base64,");
        if (iIndexOf != -1) {
            strOptString3 = strOptString3.substring(iIndexOf + 8);
        }
        try {
            byte[] bArrDecode = Base64.decode(strOptString3, 2);
            int length = bArrDecode.length;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(length));
            arrayList.add(0);
            arrayList.add(bArrDecode);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiSendFileMessage", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/lite/jsapi/comms/LiteAppJsApiSendFileMessage", "invoke", "(Ljava/lang/String;Lorg/json/JSONObject;Z)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            if (bitmapDecodeByteArray == null) {
                this.f134947f.a("error base64");
                return;
            }
            String str2 = "MMImage_" + com.tencent.mm.sdk.platformtools.z2.a(strOptString3) + "_" + System.currentTimeMillis() + ResourcesUtils.JPG;
            z(bitmapDecodeByteArray, this.f135231p, str2);
            String str3 = this.f135231p + str2;
            if (!w6.k(str3)) {
                this.f134947f.a("error base64, save fail");
                return;
            }
            String strY = y(str3);
            this.f135229n = str3;
            A(str3, strY, "", "image");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendFileMessage", "error base64, decode failed %s", e16.getMessage());
            this.f134947f.a("error base64");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void w(int i16, int i17, Intent intent) throws JSONException, IOException {
        int iW1;
        String str;
        com.tencent.mm.plugin.lite.api.o oVar;
        Activity activity;
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiSendFileMessage", "onActivityResult: data null", null);
            this.f134947f.a("data is null");
            return;
        }
        if (this.f135229n.length() > 0) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            y4 y4Var = new y4(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(y4Var, 10000L, false);
        }
        if (i17 != -1) {
            this.f134947f.a("cancel");
            return;
        }
        if (this.f135227i.equals("image")) {
            HashMap map = new HashMap();
            map.put(gl.d4.COL_LOCALID, this.f135226h);
            map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.f135225g);
            map.put("err_msg", "sendFileMessage:ok");
            this.f134947f.c(map);
            return;
        }
        if (this.f135227i.equals("video")) {
            j6 j6Var = new j6();
            Activity activity2 = (Activity) c();
            com.tencent.mm.plugin.lite.api.o invokeCallback = this.f134947f;
            String filePath = this.f135225g;
            String thumbPath = this.f135228m;
            kotlin.jvm.internal.o.g(activity2, "activity");
            kotlin.jvm.internal.o.g(invokeCallback, "invokeCallback");
            kotlin.jvm.internal.o.g(filePath, "filePath");
            kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
            f6 f6Var = new f6(invokeCallback, thumbPath, j6Var);
            try {
                fo.d dVar = new fo.d();
                dVar.setDataSource(filePath);
                long jU = x8.U(dVar.extractMetadata(9), 0L);
                dVar.release();
                iW1 = x8.W1(jU);
            } catch (Exception unused) {
                iW1 = 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppSendVideoMessage", "parseVideoDurationS, duration: " + iW1, null);
            if (iW1 <= 0) {
                com.tencent.mm.sdk.platformtools.m2.s("LiteAppSendVideoMessage", "isVideoLegal2Share, durationS: " + iW1, null);
                f6Var.invoke(Boolean.FALSE, null);
                str = "LiteAppSendVideoMessage";
            } else {
                r6 r6Var = new r6(z7.a(filePath));
                Long lValueOf = r6Var.m() ? Long.valueOf(r6Var.z()) : null;
                if (lValueOf == null || 0 >= lValueOf.longValue()) {
                    str = "LiteAppSendVideoMessage";
                    tw4.e1.x(activity2, activity2.getString(R.string.fje), "", activity2.getString(R.string.fz1), new g6(f6Var));
                } else if (ho.c.k() < lValueOf.longValue()) {
                    str = "LiteAppSendVideoMessage";
                    tw4.e1.x(activity2, activity2.getString(R.string.fjz), "", activity2.getString(R.string.fz1), new h6(f6Var));
                } else {
                    str = "LiteAppSendVideoMessage";
                    f6Var.invoke(Boolean.TRUE, new d6(iW1));
                }
            }
            com.tencent.mm.plugin.lite.api.o invokeCallback2 = this.f134947f;
            Activity activity3 = (Activity) c();
            String filePath2 = this.f135225g;
            String thumbPath2 = this.f135228m;
            String localId = this.f135226h;
            String tempThumbPath = this.f135230o;
            kotlin.jvm.internal.o.g(invokeCallback2, "invokeCallback");
            kotlin.jvm.internal.o.g(activity3, "activity");
            kotlin.jvm.internal.o.g(filePath2, "filePath");
            kotlin.jvm.internal.o.g(thumbPath2, "thumbPath");
            kotlin.jvm.internal.o.g(localId, "localId");
            kotlin.jvm.internal.o.g(tempThumbPath, "tempThumbPath");
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = filePath2;
            if (filePath2.length() == 0) {
                i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
                qc.c cVar = invokeCallback2.f134944a;
                oVar = invokeCallback2;
                activity = activity3;
                String strQb = ((com.tencent.mm.feature.lite.i) g0Var).Qb(cVar.f335424b, cVar.f335423a, localId);
                kotlin.jvm.internal.o.f(strQb, "getFilePathByBothLocalId(...)");
                h0Var.f292782d = strQb;
            } else {
                oVar = invokeCallback2;
                activity = activity3;
            }
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("SendMsgUsernames");
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>(0);
            }
            if (!stringArrayListExtra.isEmpty()) {
                j6Var.a((String) h0Var.f292782d, tempThumbPath);
                HashMap map2 = new HashMap();
                map2.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, h0Var.f292782d);
                map2.put(gl.d4.COL_LOCALID, localId);
                map2.put("err_msg", "sendFileMessage:ok");
                oVar.c(map2);
                return;
            }
            com.tencent.mm.plugin.lite.api.o oVar2 = oVar;
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            if (stringExtra == null || stringExtra.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "doShare, fail since selectedUsers is empty 1", null);
                oVar2.a("sendFileMessage fail, selectedUsers is empty 1");
                j6Var.a((String) h0Var.f292782d, tempThumbPath);
                return;
            }
            String str2 = str;
            List<String> listO1 = x8.O1(stringExtra, ",");
            if (listO1 == null || listO1.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "doShare, fail since selectedUsers is empty 2", null);
                oVar2.a("sendFileMessage fail, selectedUsers is empty 2");
                j6Var.a((String) h0Var.f292782d, tempThumbPath);
                return;
            }
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            d6 d6Var = j6Var.f135096a;
            if (d6Var == null) {
                kotlin.jvm.internal.o.o("mVideoInfo");
                throw null;
            }
            if (d6Var == null) {
                kotlin.jvm.internal.o.o("mVideoInfo");
                throw null;
            }
            int i18 = d6Var.f135022a;
            String str3 = (String) h0Var.f292782d;
            kotlin.jvm.internal.o.d(listO1);
            i6 i6Var = new i6(j6Var, h0Var, tempThumbPath, localId, oVar2);
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            f0Var.f292775d = listO1.size();
            boolean z16 = !(stringExtra2 == null || stringExtra2.length() == 0);
            for (String str4 : listO1) {
                ((b45.u5) p53.s1.a()).Pa(activity, str4, str3, thumbPath2, 1, i18, false, false, "", "", null, "", new e6(str4, f0Var, i6Var));
                if (z16) {
                    ((b45.u5) p53.s1.a()).Fa(str4, stringExtra2, nt0.b2.A(str4), 0);
                }
            }
        }
    }

    public String y(String str) {
        return str.isEmpty() ? "" : ((xb0.h4) ((yb0.m3) bv4.n0.c(yb0.m3.class))).aa(str).f172704e;
    }
}
