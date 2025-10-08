package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.autogen.events.FTSEmojiDownloadedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import dl.p9;
import dl.q9;
import java.io.File;
import java.util.Set;

/* loaded from: classes10.dex */
public final class j0 extends com.tencent.mm.sdk.event.n {
    public j0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FTSEmojiDownloadedEvent event = (FTSEmojiDownloadedEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        EmojiInfo emojiInfo = new EmojiInfo();
        p9 p9Var = event.f51579g;
        emojiInfo.field_designerID = p9Var.f213820b;
        emojiInfo.field_name = p9Var.f213822d;
        emojiInfo.field_aeskey = p9Var.f213823e;
        emojiInfo.field_encrypturl = p9Var.f213824f;
        emojiInfo.field_thumbUrl = p9Var.f213821c;
        emojiInfo.field_md5 = p9Var.f213825g;
        emojiInfo.field_groupId = p9Var.f213826h;
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(emojiInfo.getMd5());
        int i16 = p9Var.f213819a;
        if (i16 != 3) {
            if (i16 != 1) {
                return false;
            }
            m2.j("MicroMsg.FTS.FTSEmojiLogic", "emoji download: %s", emojiInfo.getMd5());
            Set set = m0.f92188a;
            kotlin.jvm.internal.o.d(set);
            String md52 = emojiInfo.getMd5();
            kotlin.jvm.internal.o.f(md52, "getMd5(...)");
            set.add(md52);
            if (emojiInfoX1 == null) {
                emojiInfo.field_temp = 1;
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                r4.f().c().R0(emojiInfo);
            }
            up.h.f374649a.e(emojiInfo, new i0(emojiInfo));
            return false;
        }
        String strX0 = emojiInfo.X0();
        q9 q9Var = event.f51580h;
        if (emojiInfoX1 == null || (emojiInfoX1.field_reserved4 & 1) != 1) {
            q9Var.f213907a = strX0;
        } else {
            File cacheDir = a3.f181960a.getCacheDir();
            String md53 = p9Var.f213825g;
            kotlin.jvm.internal.o.f(md53, "md5");
            byte[] bytes = md53.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            String strO = new r6(cacheDir, rj.k.g(bytes)).o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            if (w6.k(strX0) && !w6.k(strO)) {
                w6.a(strO, ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).E(emojiInfoX1));
            }
            q9Var.f213907a = strO;
        }
        m2.j("MicroMsg.FTS.FTSEmojiLogic", "gen path: %s", q9Var.f213907a);
        return false;
    }
}
