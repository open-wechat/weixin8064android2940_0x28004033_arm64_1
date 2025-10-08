package com.tencent.mm.feature.emoji;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import wq4.af0;

@cv4.b
/* loaded from: classes10.dex */
public final class l2 extends bv4.w implements com.tencent.mm.feature.emoji.api.n6 {
    public void aa(String md52, IEmojiInfo iEmojiInfo) {
        kotlin.jvm.internal.o.g(md52, "md5");
        ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().o(md52, 65, iEmojiInfo != null ? iEmojiInfo.getType() : 0, iEmojiInfo != null ? iEmojiInfo.getSize() : 0);
    }

    public com.tencent.mm.protobuf.g da(IEmojiInfo iEmojiInfo) {
        if (!(iEmojiInfo instanceof EmojiInfo)) {
            return null;
        }
        af0 af0Var = new af0();
        EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
        ArrayList arrayList = ru1.m.f349665a;
        if (com.tencent.mm.sdk.platformtools.x8.K0(af0Var.f394713d) || af0Var.f394713d.equals(emojiInfo.field_md5)) {
            String strC = ru1.m.c(emojiInfo.field_md5, af0Var.f394713d);
            af0Var.f394713d = strC;
            af0Var.f394713d = ru1.m.c(strC, "");
            af0Var.f394714e = ru1.m.c(emojiInfo.field_cdnUrl, af0Var.f394714e);
            af0Var.f394715f = ru1.m.c(emojiInfo.field_thumbUrl, af0Var.f394715f);
            af0Var.f394716g = ru1.m.c(emojiInfo.field_designerID, af0Var.f394716g);
            af0Var.f394717h = ru1.m.c(emojiInfo.field_encrypturl, af0Var.f394717h);
            af0Var.f394718i = ru1.m.c(emojiInfo.field_aeskey, af0Var.f394718i);
            af0Var.f394719m = ru1.m.c(emojiInfo.field_groupId, af0Var.f394719m);
            af0Var.f394720n = ru1.m.c(emojiInfo.field_externUrl, af0Var.f394720n);
            af0Var.f394721o = ru1.m.c(emojiInfo.field_externMd5, af0Var.f394721o);
            af0Var.f394722p = ru1.m.c(emojiInfo.field_activityid, af0Var.f394722p);
            af0Var.f394723q = ru1.m.c(emojiInfo.field_attachedText, af0Var.f394723q);
            af0Var.f394724r = ru1.m.c(emojiInfo.field_attachTextColor, af0Var.f394724r);
            af0Var.f394725s = ru1.m.c(emojiInfo.field_lensId, af0Var.f394725s);
            af0Var.f394727u = ru1.m.c(emojiInfo.field_linkId, af0Var.f394727u);
            af0Var.f394726t = ru1.m.c(emojiInfo.field_attr, af0Var.f394726t);
            af0Var.A = ru1.m.c(emojiInfo.f183373x2, af0Var.A);
        }
        byte[] bArrC = ah0.v.C(af0Var);
        if (bArrC != null) {
            return new com.tencent.mm.protobuf.g(bArrC, 0, bArrC.length);
        }
        return null;
    }

    public IEmojiInfo fa(String md52, com.tencent.mm.protobuf.g gVar) {
        kotlin.jvm.internal.o.g(md52, "md5");
        EmojiInfo emojiInfo = new EmojiInfo();
        emojiInfo.field_md5 = md52;
        if (gVar != null) {
            af0 af0Var = new af0();
            byte[] bArr = gVar.f181696a;
            if (bArr != null) {
                try {
                    af0Var.parseFrom(bArr);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            ru1.m.a(af0Var, emojiInfo);
        }
        return emojiInfo;
    }
}
