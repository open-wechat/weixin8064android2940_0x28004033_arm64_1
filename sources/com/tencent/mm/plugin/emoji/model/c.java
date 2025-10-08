package com.tencent.mm.plugin.emoji.model;

import android.os.Looper;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.FTSEmojiDownloadedEvent;
import com.tencent.mm.feature.emoji.api.q5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import dl.p9;
import dl.q9;
import java.io.File;
import java.util.Set;

/* loaded from: classes10.dex */
public final class c implements q5 {

    /* renamed from: a, reason: collision with root package name */
    public static final c f92150a = new c();

    @Override // com.tencent.mm.feature.emoji.api.q5
    public void a(boolean z16, IEmojiInfo iEmojiInfo) {
        if (iEmojiInfo != null && z16 && !x8.K0(iEmojiInfo.N0())) {
            Set set = m0.f92188a;
            kotlin.jvm.internal.o.d(set);
            if (set.remove(iEmojiInfo.getMd5())) {
                m2.j("MicroMsg.FTS.FTSEmojiLogic", "emojiServiceCallback onDownload %s", iEmojiInfo.getMd5());
                FTSEmojiDownloadedEvent fTSEmojiDownloadedEvent = new FTSEmojiDownloadedEvent();
                p9 p9Var = fTSEmojiDownloadedEvent.f51579g;
                p9Var.f213819a = 2;
                p9Var.f213820b = iEmojiInfo.j1();
                p9Var.f213822d = iEmojiInfo.getName();
                p9Var.f213823e = iEmojiInfo.getAesKey();
                p9Var.f213824f = iEmojiInfo.O1();
                p9Var.f213821c = iEmojiInfo.M();
                p9Var.f213825g = iEmojiInfo.N0();
                p9Var.f213826h = iEmojiInfo.getGroupId();
                String strX0 = iEmojiInfo.X0();
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                EmojiInfo emojiInfoX1 = r4.f().c().X1(iEmojiInfo.getMd5());
                q9 q9Var = fTSEmojiDownloadedEvent.f51580h;
                if (emojiInfoX1 == null || (emojiInfoX1.field_reserved4 & 1) != 1) {
                    q9Var.f213907a = strX0;
                } else {
                    if (a3.f181960a.getExternalCacheDir() == null) {
                        return;
                    }
                    File externalCacheDir = a3.f181960a.getExternalCacheDir();
                    String md52 = iEmojiInfo.getMd5();
                    kotlin.jvm.internal.o.f(md52, "getMd5(...)");
                    byte[] bytes = md52.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                    String strO = new r6(externalCacheDir, rj.k.g(bytes)).o();
                    kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                    if (w6.k(strX0) && !w6.k(strO)) {
                        byte[] bArrZ = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).z(emojiInfoX1);
                        if (bArrZ != null) {
                            w6.a(strO, bArrZ);
                        } else {
                            m2.s("MicroMsg.FTS.FTSEmojiLogic", "onDownload: decrypt failed", null);
                        }
                    }
                    q9Var.f213907a = strO;
                }
                fTSEmojiDownloadedEvent.b(Looper.getMainLooper());
                return;
            }
        }
        m2.j("MicroMsg.FTS.FTSEmojiLogic", "somethings error.", null);
    }
}
