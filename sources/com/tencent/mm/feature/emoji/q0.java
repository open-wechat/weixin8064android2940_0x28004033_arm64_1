package com.tencent.mm.feature.emoji;

import android.content.Context;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;

@cv4.b
/* loaded from: classes10.dex */
public class q0 extends bv4.w implements com.tencent.mm.feature.emoji.api.z5 {
    public byte[] aa(IEmojiInfo iEmojiInfo) {
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).E((EmojiInfo) iEmojiInfo);
    }

    public String da(Context context, String str) {
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).I(context, str);
    }

    public String fa(String str) {
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).u(str);
    }

    public IEmojiInfo ga(String str) {
        return ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).N(str);
    }

    public boolean ma() {
        return ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa() == null;
    }

    public void sa(xn4.j jVar) {
        ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).getClass();
        ((b0) bv4.n0.c(b0.class)).getClass();
        ((b0) bv4.n0.c(b0.class)).getClass();
        if (com.tencent.mm.storage.r4.f().c().X1(jVar.getMd5()) != null) {
            return;
        }
        EmojiInfo emojiInfo = new EmojiInfo();
        emojiInfo.field_md5 = jVar.getMd5();
        emojiInfo.field_type = jVar.w();
        emojiInfo.field_width = jVar.x();
        emojiInfo.field_height = jVar.u();
        emojiInfo.field_activityid = jVar.k();
        emojiInfo.field_designerID = jVar.p();
        emojiInfo.field_cdnUrl = jVar.o();
        emojiInfo.field_encrypturl = jVar.r();
        emojiInfo.field_aeskey = jVar.getAesKey();
        emojiInfo.field_externUrl = jVar.getExternUrl();
        emojiInfo.field_externMd5 = jVar.getExternMd5();
        emojiInfo.field_tpurl = jVar.t();
        emojiInfo.field_tpauthkey = jVar.m();
        emojiInfo.field_thumbUrl = jVar.s();
        emojiInfo.field_attachedText = jVar.getAttachedText();
        emojiInfo.field_attachTextColor = jVar.getAttachedTextColor();
        emojiInfo.field_lensId = jVar.getLensId();
        emojiInfo.field_temp = 1;
        emojiInfo.field_state = 8;
        emojiInfo.field_catalog = 65;
        ((b0) bv4.n0.c(b0.class)).getClass();
        com.tencent.mm.storage.r4.f().c().R0(emojiInfo);
    }

    public void ya(IEmojiInfo iEmojiInfo) {
        ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).m((EmojiInfo) iEmojiInfo);
    }
}
