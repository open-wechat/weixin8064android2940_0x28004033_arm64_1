package com.tencent.mm.feature.emoji;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmoticonIPMerge;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.LinkedList;
import wq4.af0;

@cv4.b
/* loaded from: classes10.dex */
public final class f4 extends bv4.w implements com.tencent.mm.feature.emoji.api.t6 {
    public IEmojiInfo aa(IEmojiInfo iEmojiInfo) {
        kotlin.jvm.internal.o.g(iEmojiInfo, "iEmojiInfo");
        EmojiInfo emojiInfoX1 = com.tencent.mm.storage.r4.f().c().X1(iEmojiInfo.getMd5());
        if (emojiInfoX1 == null) {
            if (iEmojiInfo instanceof EmojiInfo) {
                EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
                emojiInfo.field_temp = 1;
                emojiInfo.field_catalog = 65;
                String strX0 = emojiInfo.X0();
                if (com.tencent.mm.vfs.w6.k(strX0)) {
                    emojiInfo.field_type = com.tencent.mm.sdk.platformtools.y1.c(strX0) ? 2 : 1;
                    emojiInfo.field_size = (int) com.tencent.mm.vfs.w6.l(strX0);
                }
                com.tencent.mm.storage.r4.f().c().R0(emojiInfo);
            }
            return iEmojiInfo;
        }
        if (kotlin.jvm.internal.o.b(emojiInfoX1.getMd5(), iEmojiInfo.getMd5())) {
            emojiInfoX1.field_cdnUrl = ru1.m.c(iEmojiInfo.k0(), emojiInfoX1.field_cdnUrl);
            emojiInfoX1.field_thumbUrl = ru1.m.c(iEmojiInfo.M(), emojiInfoX1.field_thumbUrl);
            emojiInfoX1.field_designerID = ru1.m.c(iEmojiInfo.j1(), emojiInfoX1.field_designerID);
            emojiInfoX1.field_encrypturl = ru1.m.c(iEmojiInfo.O1(), emojiInfoX1.field_encrypturl);
            emojiInfoX1.field_aeskey = ru1.m.c(iEmojiInfo.getAesKey(), emojiInfoX1.field_aeskey);
            emojiInfoX1.field_groupId = ru1.m.c(iEmojiInfo.getGroupId(), emojiInfoX1.field_groupId);
            emojiInfoX1.field_externUrl = ru1.m.c(iEmojiInfo.d0(), emojiInfoX1.field_externUrl);
            emojiInfoX1.field_externMd5 = ru1.m.c(iEmojiInfo.n1(), emojiInfoX1.field_externMd5);
            emojiInfoX1.field_activityid = ru1.m.c(iEmojiInfo.Q(), emojiInfoX1.field_activityid);
            emojiInfoX1.field_attachedText = ru1.m.c(iEmojiInfo.p0(), emojiInfoX1.field_attachedText);
            emojiInfoX1.field_attachTextColor = ru1.m.c(iEmojiInfo.j0(), emojiInfoX1.field_attachTextColor);
            emojiInfoX1.field_lensId = ru1.m.c(iEmojiInfo.I1(), emojiInfoX1.field_lensId);
            emojiInfoX1.field_linkId = ru1.m.c(iEmojiInfo.Q1(), emojiInfoX1.field_linkId);
            emojiInfoX1.field_meanings = ru1.m.c(iEmojiInfo.C0(), emojiInfoX1.field_meanings);
            emojiInfoX1.field_attr = ru1.m.c(iEmojiInfo.r0(), emojiInfoX1.field_attr);
            emojiInfoX1.field_custom_meaning = ru1.m.c(iEmojiInfo.X(), emojiInfoX1.field_custom_meaning);
            emojiInfoX1.f183373x2 = ru1.m.c(iEmojiInfo.F1(), emojiInfoX1.f183373x2);
        }
        com.tencent.mm.storage.r4.f().c().F3(emojiInfoX1);
        return emojiInfoX1;
    }

    public IEmojiInfo da(String md52, com.tencent.mm.protobuf.g gVar) {
        kotlin.jvm.internal.o.g(md52, "md5");
        af0 af0Var = new af0();
        if (gVar != null) {
            try {
                af0Var.parseFrom(gVar.g());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (!kotlin.jvm.internal.o.b(af0Var.f394713d, md52)) {
            EmojiInfo emojiInfoY = ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().y(md52);
            if (emojiInfoY != null) {
                return emojiInfoY;
            }
            EmojiInfo emojiInfo = new EmojiInfo();
            emojiInfo.field_md5 = md52;
            return emojiInfo;
        }
        EmojiInfo emojiInfo2 = new EmojiInfo();
        emojiInfo2.field_md5 = ru1.m.c(af0Var.f394713d, emojiInfo2.field_md5);
        emojiInfo2.field_cdnUrl = ru1.m.c(af0Var.f394714e, emojiInfo2.field_cdnUrl);
        emojiInfo2.field_thumbUrl = ru1.m.c(af0Var.f394715f, emojiInfo2.field_thumbUrl);
        emojiInfo2.field_designerID = ru1.m.c(af0Var.f394716g, emojiInfo2.field_designerID);
        emojiInfo2.field_encrypturl = ru1.m.c(af0Var.f394717h, emojiInfo2.field_encrypturl);
        emojiInfo2.field_aeskey = ru1.m.c(af0Var.f394718i, emojiInfo2.field_aeskey);
        emojiInfo2.field_groupId = ru1.m.c(af0Var.f394719m, emojiInfo2.field_groupId);
        emojiInfo2.field_externUrl = ru1.m.c(af0Var.f394720n, emojiInfo2.field_externUrl);
        emojiInfo2.field_externMd5 = ru1.m.c(af0Var.f394721o, emojiInfo2.field_externMd5);
        emojiInfo2.field_activityid = ru1.m.c(af0Var.f394722p, emojiInfo2.field_activityid);
        emojiInfo2.field_attachedText = ru1.m.c(af0Var.f394723q, emojiInfo2.field_attachedText);
        emojiInfo2.field_attachTextColor = ru1.m.c(af0Var.f394724r, emojiInfo2.field_attachTextColor);
        emojiInfo2.field_lensId = ru1.m.c(af0Var.f394725s, emojiInfo2.field_lensId);
        emojiInfo2.field_linkId = ru1.m.c(af0Var.f394727u, emojiInfo2.field_linkId);
        emojiInfo2.field_meanings = ru1.b.a(af0Var);
        emojiInfo2.field_attr = ru1.m.c(af0Var.f394726t, emojiInfo2.field_attr);
        LinkedList linkedList = af0Var.f394730x;
        if (linkedList != null && (!linkedList.isEmpty())) {
            emojiInfo2.field_custom_meaning = (String) linkedList.get(0);
        }
        emojiInfo2.f183373x2 = ru1.m.c(af0Var.A, emojiInfo2.f183373x2);
        return emojiInfo2;
    }

    public boolean fa() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_emoticon_ip_merge_enable_android, false) || (v55.c1.f378898a.g(new RepairerConfigEmoticonIPMerge()) == 1);
    }

    public void ga(IEmojiInfo iEmojiInfo, di5.l callback) {
        kotlin.jvm.internal.o.g(iEmojiInfo, "iEmojiInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (iEmojiInfo instanceof EmojiInfo) {
            up.h.f374649a.e((EmojiInfo) iEmojiInfo, new e4(callback));
        } else {
            callback.invoke(Boolean.FALSE);
        }
    }

    public String ma(String md52) {
        kotlin.jvm.internal.o.g(md52, "md5");
        String str = lq.s.f299225a.a() + "emoticonExternalThumb/";
        if (!com.tencent.mm.vfs.w6.k(str)) {
            com.tencent.mm.vfs.w6.v(str);
        }
        return str + md52 + "_local_pic.thumb";
    }

    public String sa(String md52, String url) {
        kotlin.jvm.internal.o.g(md52, "md5");
        kotlin.jvm.internal.o.g(url, "url");
        String str = lq.s.f299225a.a() + "emoticonExternalThumb/";
        if (!com.tencent.mm.vfs.w6.k(str)) {
            com.tencent.mm.vfs.w6.v(str);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(md52);
        sb6.append('_');
        byte[] bytes = url.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        sb6.append("_pic.thumb");
        return sb6.toString();
    }
}
