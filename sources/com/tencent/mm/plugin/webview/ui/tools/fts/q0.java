package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.graphics.Bitmap;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.j6;
import com.tencent.mm.feature.emoji.api.w5;
import com.tencent.mm.vfs.w6;
import vj.w9;

/* loaded from: classes10.dex */
public class q0 implements w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f174553a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseSearchWebViewUI f174554b;

    public q0(BaseSearchWebViewUI baseSearchWebViewUI, String str) {
        this.f174554b = baseSearchWebViewUI;
        this.f174553a = str;
    }

    @Override // vj.w9
    public void a(IEmojiInfo iEmojiInfo) {
        Bitmap bitmapG0;
        int i16;
        StringBuilder sb6 = new StringBuilder();
        BaseSearchWebViewUI baseSearchWebViewUI = this.f174554b;
        sb6.append(baseSearchWebViewUI.L3);
        sb6.append(";");
        sb6.append(baseSearchWebViewUI.f174290r3);
        sb6.append(";");
        sb6.append(this.f174553a);
        baseSearchWebViewUI.J3.setExtraInfoForReport(sb6.toString());
        String strL9 = BaseSearchWebViewUI.l9(baseSearchWebViewUI, iEmojiInfo);
        int i17 = 2;
        if (iEmojiInfo.k() || iEmojiInfo.getGroup() == 18) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "emoji is system emoji %s", Integer.valueOf(iEmojiInfo.getGroup()));
            if (!w6.k(strL9) && (bitmapG0 = iEmojiInfo.g0(baseSearchWebViewUI, 480)) != null) {
                try {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapG0, 80, Bitmap.CompressFormat.PNG, strL9, false);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "save emoji bitmap %d %s", Long.valueOf(w6.l(strL9)), strL9);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.BaseSearchWebViewUI", e16, "SaveEmojiBitmap", new Object[0]);
                }
            }
        }
        String str = "weixin://fts/emoji?path=" + strL9;
        String md52 = iEmojiInfo.getMd5();
        String aesKey = iEmojiInfo.getAesKey();
        String strO1 = iEmojiInfo.O1();
        boolean zH0 = iEmojiInfo.H0();
        ((com.tencent.mm.feature.emoji.z1) ((j6) bv4.n0.c(j6.class))).getClass();
        if (ru1.m.k(iEmojiInfo)) {
            i16 = 1;
        } else {
            ((com.tencent.mm.feature.emoji.z1) ((j6) bv4.n0.c(j6.class))).getClass();
            if (ru1.m.j(iEmojiInfo)) {
                i16 = i17;
            } else {
                ((com.tencent.mm.feature.emoji.z1) ((j6) bv4.n0.c(j6.class))).getClass();
                if (ru1.m.o(iEmojiInfo)) {
                    i17 = 3;
                    i16 = i17;
                } else {
                    i16 = 0;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSearchWebViewUI", "onSelectedEmoji %s %s %b", md52, str, Boolean.valueOf(zH0));
        baseSearchWebViewUI.e9().E(md52, str, i16, !zH0 ? 1 : 0, strO1, aesKey);
        if (!zH0) {
            ((com.tencent.mm.feature.emoji.m0) ((w5) bv4.n0.c(w5.class))).aa(iEmojiInfo, new p0(this, iEmojiInfo, md52, str, i16, strO1, aesKey));
        }
        baseSearchWebViewUI.I3.setVisibility(8);
    }

    @Override // vj.w9
    public void onHide() {
    }
}
