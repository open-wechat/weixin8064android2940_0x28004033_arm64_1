package com.tencent.mm.feature.emoji;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes10.dex */
public class z1 extends bv4.w implements com.tencent.mm.feature.emoji.api.j6 {

    /* renamed from: d */
    public Boolean f62740d;

    public void aa(String str, JSONObject jSONObject, IEmojiInfo iEmojiInfo) {
        EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
        ArrayList arrayList = ru1.m.f349665a;
        try {
            if (com.tencent.mm.sdk.platformtools.x8.K0(emojiInfo.field_md5) || emojiInfo.field_md5.equals(jSONObject.getString("md5"))) {
                emojiInfo.field_md5 = ru1.m.c(jSONObject.optString("md5", ""), emojiInfo.field_md5);
                emojiInfo.field_cdnUrl = ru1.m.c(jSONObject.optString("productUrl", ""), emojiInfo.field_cdnUrl);
                emojiInfo.field_thumbUrl = ru1.m.c(jSONObject.optString("thumb", ""), emojiInfo.field_thumbUrl);
                emojiInfo.field_encrypturl = ru1.m.c(jSONObject.optString("encryptUrl", ""), emojiInfo.field_encrypturl);
                emojiInfo.field_aeskey = ru1.m.c(jSONObject.optString("aesKey", ""), emojiInfo.field_aeskey);
                emojiInfo.field_groupId = ru1.m.c(jSONObject.optString("productID", ""), emojiInfo.field_groupId);
                emojiInfo.f183369t2 = ru1.m.c(jSONObject.optString("productName", ""), emojiInfo.f183369t2);
                ht4.e0 e0Var = EmojiInfo.f183366z2;
                emojiInfo.field_catalog = 65;
                if (si.f.f(emojiInfo.field_cdnUrl) && si.f.f(emojiInfo.field_aeskey)) {
                    emojiInfo.field_cdnUrl = emojiInfo.field_encrypturl;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(str, e16, "convertEmojiInfo", new Object[0]);
        }
    }

    public boolean da() {
        if (this.f62740d == null) {
            this.f62740d = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_emoji_msg_not_show_soft_bank, true));
        }
        return this.f62740d.booleanValue();
    }

    public String fa() {
        return ru1.m.g();
    }

    public boolean ga(long j16) throws Throwable {
        int iOrdinal;
        ArrayList arrayList = ru1.m.f349665a;
        EmojiInfo emojiInfoM1 = com.tencent.mm.storage.r4.f().c().M1(j16);
        return emojiInfoM1 != null && emojiInfoM1.o1() == vj.b7.STATUS_UPLOAD_FAIL && ((iOrdinal = emojiInfoM1.z1().ordinal()) == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 6);
    }
}
