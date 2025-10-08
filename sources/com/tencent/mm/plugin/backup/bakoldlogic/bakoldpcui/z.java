package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;

/* loaded from: classes7.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f87124d;

    /* renamed from: e */
    public final /* synthetic */ BakToPcUI f87125e;

    public z(BakToPcUI bakToPcUI, int i16) {
        this.f87125e = bakToPcUI;
        this.f87124d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f87124d;
        BakToPcUI bakToPcUI = this.f87125e;
        if (i16 != -1) {
            int i17 = BakToPcUI.f87078m;
            bakToPcUI.N6(1);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bakToPcUI.getString(R.string.aap));
        intent.putExtra("rawUrl", bakToPcUI.getString(R.string.a_u, k2.d()));
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", true);
        oq4.l.j(bakToPcUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
