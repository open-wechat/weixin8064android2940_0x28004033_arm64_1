package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/o0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class o0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString = jSONObject != null ? jSONObject.optString("md5") : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("emojiInfo") : null;
        String strOptString3 = jSONObject != null ? jSONObject.optString("aesKey") : null;
        String strOptString4 = jSONObject != null ? jSONObject.optString("cdnUrl") : null;
        String strOptString5 = jSONObject != null ? jSONObject.optString("encryptUrl") : null;
        String strOptString6 = jSONObject != null ? jSONObject.optString("externMd5") : null;
        String strOptString7 = jSONObject != null ? jSONObject.optString("externUrl") : null;
        String strOptString8 = jSONObject != null ? jSONObject.optString("tpUrl") : null;
        String strOptString9 = jSONObject != null ? jSONObject.optString("authKey") : null;
        if (str == null || strOptString == null) {
            this.f134947f.a("emoticonGetSingleEmotionPath:fail_missing arguments");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonGetSingleEmotionPath", "invoke: " + c(), null);
        IEmojiInfo iEmojiInfoCa = ((com.tencent.mm.feature.emoji.r3) ((o6) bv4.n0.c(o6.class))).Ca(strOptString, strOptString2);
        if (!x8.K0(strOptString3)) {
            ((EmojiInfo) iEmojiInfoCa).field_aeskey = strOptString3;
        }
        if (!x8.K0(strOptString4)) {
            ((EmojiInfo) iEmojiInfoCa).field_cdnUrl = strOptString4;
        }
        if (!x8.K0(strOptString5)) {
            ((EmojiInfo) iEmojiInfoCa).field_encrypturl = strOptString5;
        }
        if (!x8.K0(strOptString6)) {
            ((EmojiInfo) iEmojiInfoCa).field_externMd5 = strOptString6;
        }
        if (!x8.K0(strOptString7)) {
            ((EmojiInfo) iEmojiInfoCa).field_externUrl = strOptString7;
        }
        if (!x8.K0(strOptString8)) {
            ((EmojiInfo) iEmojiInfoCa).field_tpurl = strOptString8;
        }
        if (!x8.K0(strOptString9)) {
            ((EmojiInfo) iEmojiInfoCa).field_tpauthkey = strOptString9;
        }
        o6 o6Var = (o6) bv4.n0.c(o6.class);
        n0 n0Var = new n0(strOptString, this);
        com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var;
        r3Var.getClass();
        r3Var.Ma(iEmojiInfoCa, true, n0Var);
    }
}
