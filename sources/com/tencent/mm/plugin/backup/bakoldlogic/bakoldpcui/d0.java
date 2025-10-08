package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.ui.MMWizardActivity;

/* loaded from: classes6.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f87095d;

    /* renamed from: e */
    public final /* synthetic */ BakWaitingUI f87096e;

    public d0(BakWaitingUI bakWaitingUI, int i16) {
        this.f87096e = bakWaitingUI;
        this.f87095d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f87095d;
        BakWaitingUI bakWaitingUI = this.f87096e;
        if (i16 != -1) {
            MMWizardActivity.O6(bakWaitingUI, new Intent(bakWaitingUI, (Class<?>) BakConnErrorUI.class));
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bakWaitingUI.getString(R.string.aap));
        intent.putExtra("rawUrl", bakWaitingUI.getString(R.string.a_u, k2.d()));
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", true);
        oq4.l.j(bakWaitingUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
