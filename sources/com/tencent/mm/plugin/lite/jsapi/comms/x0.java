package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.af0;
import wq4.ur4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/x0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class x0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String md52 = jSONObject != null ? jSONObject.optString("md5") : null;
        String strOptString = jSONObject != null ? jSONObject.optString("packThumbExtBuf") : null;
        String strOptString2 = jSONObject != null ? jSONObject.optString("pid") : null;
        String strOptString3 = jSONObject != null ? jSONObject.optString("emojiInfoBuf") : null;
        int iOptInt = jSONObject != null ? jSONObject.optInt("emoticonScene") : 26;
        int iOptInt2 = jSONObject != null ? jSONObject.optInt("addEmoticonScene") : 8;
        String strOptString4 = jSONObject != null ? jSONObject.optString("requestID") : null;
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        int iOptInt3 = jSONObject != null ? jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : 0;
        int iOptInt4 = jSONObject != null ? jSONObject.optInt("showEntry") : 0;
        if (md52 == null || md52.length() == 0) {
            this.f134947f.a("emoticonOpenHalfScreenSendView:fail_missing arguments");
            return;
        }
        o6 o6Var = (o6) bv4.n0.c(o6.class);
        Context contextC = c();
        kotlin.jvm.internal.o.f(contextC, "getContext(...)");
        boolean z17 = iOptInt4 == 1;
        com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var;
        r3Var.getClass();
        kotlin.jvm.internal.o.g(md52, "md5");
        EmojiInfo emojiInfo = new EmojiInfo();
        emojiInfo.field_md5 = md52;
        if (strOptString3 == null || strOptString3.length() == 0) {
            if (!(strOptString == null || strOptString.length() == 0)) {
                ur4 ur4Var = new ur4();
                byte[] bArrDecode = Base64.decode(strOptString, 2);
                if (bArrDecode != null) {
                    try {
                        ur4Var.parseFrom(bArrDecode);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                emojiInfo.field_groupId = strOptString2;
                emojiInfo.field_cdnUrl = ur4Var.f411905h;
                emojiInfo.field_thumbUrl = ur4Var.f411906i;
                emojiInfo.field_aeskey = ur4Var.f411904g;
                emojiInfo.field_encrypturl = ur4Var.f411907m;
                emojiInfo.field_externUrl = ur4Var.f411908n;
                emojiInfo.field_externMd5 = ur4Var.f411909o;
                emojiInfo.field_activityid = ur4Var.f411910p;
                emojiInfo.field_emojiFlag = ur4Var.f411911q;
            }
        } else {
            byte[] bArrNa = r3Var.Na(strOptString3);
            af0 af0Var = new af0();
            if (bArrNa != null) {
                try {
                    af0Var.parseFrom(bArrNa);
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                }
            }
            ru1.m.a(af0Var, emojiInfo);
        }
        nu1.a.b(emojiInfo, 0, iOptInt3, 0L, iOptInt);
        ((rd5.t0) rd5.t0.f344539d).B(new com.tencent.mm.feature.emoji.h3(contextC, emojiInfo, z17, iOptInt, iOptInt2, strOptString4));
        this.f134947f.b();
    }
}
