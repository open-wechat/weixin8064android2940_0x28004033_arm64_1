package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.storage.emotion.EmojiInfo;

@cv4.b
/* loaded from: classes10.dex */
public final class t3 extends bv4.w implements com.tencent.mm.feature.emoji.api.p6 {

    /* renamed from: d, reason: collision with root package name */
    public final String f62646d = "MicroMsg.EmoticonLiteAppFeatureService";

    public void aa(Context context, vj.k7 liteAppContext) {
        hu1.a0 a0Var;
        hu1.d dVar;
        hu1.d dVar2;
        kotlin.jvm.internal.o.g(liteAppContext, "liteAppContext");
        boolean z16 = liteAppContext instanceof vj.u;
        String str = this.f62646d;
        hu1.s tVar = null;
        if (z16) {
            vj.u uVar = (vj.u) liteAppContext;
            IEmojiInfo iEmojiInfo = uVar.f383307n;
            boolean z17 = iEmojiInfo instanceof EmojiInfo;
            String str2 = uVar.f383306m;
            if (z17) {
                kotlin.jvm.internal.o.e(iEmojiInfo, "null cannot be cast to non-null type com.tencent.mm.storage.emotion.EmojiInfo");
                dVar2 = new hu1.d(str2, (EmojiInfo) iEmojiInfo);
            } else {
                if (iEmojiInfo != null) {
                    EmojiInfo emojiInfo = new EmojiInfo();
                    emojiInfo.field_md5 = iEmojiInfo.getMd5();
                    emojiInfo.field_externMd5 = iEmojiInfo.n1();
                    emojiInfo.field_catalog = iEmojiInfo.getGroup();
                    emojiInfo.field_groupId = iEmojiInfo.getGroupId();
                    emojiInfo.field_cdnUrl = iEmojiInfo.k0();
                    emojiInfo.field_aeskey = iEmojiInfo.getAesKey();
                    emojiInfo.field_encrypturl = iEmojiInfo.O1();
                    emojiInfo.field_externUrl = iEmojiInfo.d0();
                    emojiInfo.field_designerID = iEmojiInfo.j1();
                    emojiInfo.field_activityid = iEmojiInfo.Q();
                    emojiInfo.field_attachedText = iEmojiInfo.p0();
                    emojiInfo.field_attachTextColor = iEmojiInfo.j0();
                    emojiInfo.field_lensId = iEmojiInfo.I1();
                    emojiInfo.f183372w2 = iEmojiInfo.E1();
                    dVar = new hu1.d(str2, emojiInfo);
                } else {
                    dVar = new hu1.d(str2, null);
                }
                dVar2 = dVar;
            }
            dVar2.f383170a = uVar.f383170a;
            String str3 = uVar.f383005f;
            kotlin.jvm.internal.o.g(str3, "<set-?>");
            dVar2.f383005f = str3;
            String str4 = uVar.f383006g;
            kotlin.jvm.internal.o.g(str4, "<set-?>");
            dVar2.f383006g = str4;
            String str5 = uVar.f383007h;
            kotlin.jvm.internal.o.g(str5, "<set-?>");
            dVar2.f383007h = str5;
            dVar2.f383008i = uVar.f383008i;
            String str6 = uVar.f383009j;
            kotlin.jvm.internal.o.g(str6, "<set-?>");
            dVar2.f383009j = str6;
            String str7 = uVar.f383010k;
            kotlin.jvm.internal.o.g(str7, "<set-?>");
            dVar2.f383010k = str7;
            String str8 = uVar.f383011l;
            kotlin.jvm.internal.o.g(str8, "<set-?>");
            dVar2.f383011l = str8;
            dVar2.f383171b = uVar.f383171b;
            String str9 = uVar.f383172c;
            kotlin.jvm.internal.o.g(str9, "<set-?>");
            dVar2.f383172c = str9;
            dVar2.f383174e = uVar.f383174e;
            tVar = dVar2;
        } else if (liteAppContext instanceof vj.c0) {
            vj.c0 c0Var = (vj.c0) liteAppContext;
            if (TextUtils.isEmpty(c0Var.f382973p)) {
                a0Var = new hu1.a0(c0Var.f382972o, null, null);
            } else {
                String strR = EmojiLogic.r(c0Var.f382973p);
                boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                hu1.a0 a0Var2 = new hu1.a0(strR == null ? "" : strR, null, null);
                a0Var2.f383223f = 10;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10993, 3, strR);
                a0Var = a0Var2;
            }
            a0Var.f383170a = c0Var.f383170a;
            int i16 = c0Var.f383223f;
            if (i16 > 0) {
                a0Var.f383223f = i16;
            }
            String str10 = c0Var.f383224g;
            kotlin.jvm.internal.o.g(str10, "<set-?>");
            a0Var.f383224g = str10;
            a0Var.f383225h = c0Var.f383225h;
            String str11 = c0Var.f383226i;
            kotlin.jvm.internal.o.g(str11, "<set-?>");
            a0Var.f383226i = str11;
            String str12 = c0Var.f383227j;
            kotlin.jvm.internal.o.g(str12, "<set-?>");
            a0Var.f383227j = str12;
            a0Var.f383228k = c0Var.f383228k;
            String str13 = c0Var.f383229l;
            kotlin.jvm.internal.o.g(str13, "<set-?>");
            a0Var.f383229l = str13;
            a0Var.f383230m = c0Var.f383230m;
            String str14 = c0Var.f383231n;
            kotlin.jvm.internal.o.g(str14, "<set-?>");
            a0Var.f383231n = str14;
            String str15 = c0Var.f383172c;
            kotlin.jvm.internal.o.g(str15, "<set-?>");
            a0Var.f383172c = str15;
            a0Var.f383174e = c0Var.f383174e;
            tVar = a0Var;
        } else if (liteAppContext instanceof vj.b0) {
            vj.b0 b0Var = (vj.b0) liteAppContext;
            hu1.y yVar = new hu1.y(b0Var.f382948g);
            yVar.f383183f = b0Var.f383183f;
            yVar.f383170a = b0Var.f383170a;
            yVar.f383174e = b0Var.f383174e;
            tVar = yVar;
        } else if (liteAppContext instanceof vj.a0) {
            vj.a0 a0Var3 = (vj.a0) liteAppContext;
            hu1.n nVar = new hu1.n(a0Var3.f382941i);
            nVar.f383127h = a0Var3.f383127h;
            nVar.f383170a = liteAppContext.f383170a;
            String str16 = a0Var3.f383126g;
            kotlin.jvm.internal.o.g(str16, "<set-?>");
            nVar.f383126g = str16;
            nVar.f383174e = liteAppContext.f383174e;
            tVar = nVar;
        } else if (liteAppContext instanceof hu1.t) {
            tVar = new hu1.t();
        } else if (liteAppContext instanceof vj.w) {
            vj.w wVar = (vj.w) liteAppContext;
            hu1.f fVar = new hu1.f(wVar.f383319o);
            String str17 = wVar.f383047f;
            kotlin.jvm.internal.o.g(str17, "<set-?>");
            fVar.f383047f = str17;
            String str18 = wVar.f383048g;
            kotlin.jvm.internal.o.g(str18, "<set-?>");
            fVar.f383048g = str18;
            String str19 = wVar.f383049h;
            kotlin.jvm.internal.o.g(str19, "<set-?>");
            fVar.f383049h = str19;
            String str20 = wVar.f383050i;
            kotlin.jvm.internal.o.g(str20, "<set-?>");
            fVar.f383050i = str20;
            String str21 = wVar.f383051j;
            kotlin.jvm.internal.o.g(str21, "<set-?>");
            fVar.f383051j = str21;
            String str22 = wVar.f383052k;
            kotlin.jvm.internal.o.g(str22, "<set-?>");
            fVar.f383052k = str22;
            String str23 = wVar.f383053l;
            kotlin.jvm.internal.o.g(str23, "<set-?>");
            fVar.f383053l = str23;
            fVar.f383054m = wVar.f383054m;
            fVar.f383055n = wVar.f383055n;
            fVar.f383174e = liteAppContext.f383174e;
            tVar = fVar;
        } else if (liteAppContext instanceof vj.z) {
            hu1.l lVar = new hu1.l();
            lVar.f383170a = liteAppContext.f383170a;
            lVar.f383171b = liteAppContext.f383171b;
            vj.z zVar = (vj.z) liteAppContext;
            lVar.f383099f = zVar.f383099f;
            lVar.f383100g = zVar.f383100g;
            String str24 = zVar.f383103j;
            kotlin.jvm.internal.o.g(str24, "<set-?>");
            lVar.f383103j = str24;
            lVar.f383174e = liteAppContext.f383174e;
            tVar = lVar;
        } else if (liteAppContext instanceof vj.y) {
            hu1.j jVar = new hu1.j();
            jVar.f383170a = liteAppContext.f383170a;
            jVar.f383171b = liteAppContext.f383171b;
            vj.y yVar2 = (vj.y) liteAppContext;
            jVar.f383090f = yVar2.f383090f;
            jVar.f383091g = yVar2.f383091g;
            String str25 = yVar2.f383093i;
            kotlin.jvm.internal.o.g(str25, "<set-?>");
            jVar.f383093i = str25;
            jVar.f383174e = liteAppContext.f383174e;
            String str26 = yVar2.f383094j;
            kotlin.jvm.internal.o.g(str26, "<set-?>");
            jVar.f383094j = str26;
            jVar.f383092h = yVar2.f383092h;
            tVar = jVar;
        } else if (liteAppContext instanceof vj.x) {
            hu1.h hVar = new hu1.h();
            hVar.f383170a = liteAppContext.f383170a;
            hVar.f383171b = liteAppContext.f383171b;
            vj.x xVar = (vj.x) liteAppContext;
            hVar.f383065f = xVar.f383065f;
            hVar.f383066g = xVar.f383066g;
            String str27 = xVar.f383069j;
            kotlin.jvm.internal.o.g(str27, "<set-?>");
            hVar.f383069j = str27;
            hVar.f383174e = liteAppContext.f383174e;
            String str28 = xVar.f383068i;
            kotlin.jvm.internal.o.g(str28, "<set-?>");
            hVar.f383068i = str28;
            String str29 = xVar.f383070k;
            kotlin.jvm.internal.o.g(str29, "<set-?>");
            hVar.f383070k = str29;
            String str30 = xVar.f383071l;
            kotlin.jvm.internal.o.g(str30, "<set-?>");
            hVar.f383071l = str30;
            String str31 = xVar.f383072m;
            kotlin.jvm.internal.o.g(str31, "<set-?>");
            hVar.f383072m = str31;
            hVar.f383067h = xVar.f383067h;
            tVar = hVar;
        } else {
            vc5.g.d(str, "unable to handle this page context");
        }
        if (tVar == null) {
            vc5.g.a(str, "cast external context to page context failed");
        } else {
            hu1.r.f265228a.a(context, tVar);
        }
    }
}
