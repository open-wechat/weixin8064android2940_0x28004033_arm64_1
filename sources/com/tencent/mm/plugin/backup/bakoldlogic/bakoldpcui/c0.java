package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;

/* loaded from: classes3.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BakWaitingUI f87093e;

    public c0(BakWaitingUI bakWaitingUI, int i16) {
        this.f87093e = bakWaitingUI;
        this.f87092d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f87092d == -1) {
            Intent intent = new Intent();
            BakWaitingUI bakWaitingUI = this.f87093e;
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, bakWaitingUI.getString(R.string.aap));
            intent.putExtra("rawUrl", bakWaitingUI.getString(R.string.a_u, k2.d()));
            intent.putExtra("showShare", false);
            intent.putExtra("neverGetA8Key", true);
            oq4.l.j(bakWaitingUI, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }
}
