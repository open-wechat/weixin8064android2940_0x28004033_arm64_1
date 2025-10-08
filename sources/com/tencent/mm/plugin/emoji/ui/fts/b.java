package com.tencent.mm.plugin.emoji.ui.fts;

import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;
import rg0.j1;
import sb0.w2;
import tb0.z0;
import tw4.t4;

/* loaded from: classes10.dex */
public class b implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FTSEmojiDetailPageUI f92582d;

    public b(FTSEmojiDetailPageUI fTSEmojiDetailPageUI) {
        this.f92582d = fTSEmojiDetailPageUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FTSEmojiDetailPageUI fTSEmojiDetailPageUI = this.f92582d;
        fTSEmojiDetailPageUI.f92568o = null;
        int itemId = menuItem.getItemId();
        if (itemId == 1) {
            fTSEmojiDetailPageUI.getClass();
            j1.e().j(new c(fTSEmojiDetailPageUI));
            return;
        }
        if (itemId != 2) {
            return;
        }
        fTSEmojiDetailPageUI.getClass();
        ((w2) ((z0) n0.c(z0.class))).aa(fTSEmojiDetailPageUI.f92575v, fTSEmojiDetailPageUI.f92576w, fTSEmojiDetailPageUI.f92578y, 5, 0, 0, fTSEmojiDetailPageUI.f92577x);
        k2.d();
        String str = fTSEmojiDetailPageUI.getString(R.string.ffk) + k2.d();
        Intent intent = new Intent();
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, fTSEmojiDetailPageUI.getString(R.string.byh));
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", true);
        oq4.l.j(fTSEmojiDetailPageUI, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }
}
