package com.tencent.mm.plugin.webwx.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;

/* loaded from: classes3.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExtDeviceWXLoginUI f177819d;

    public h(ExtDeviceWXLoginUI extDeviceWXLoginUI) {
        this.f177819d = extDeviceWXLoginUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        ExtDeviceWXLoginUI extDeviceWXLoginUI = this.f177819d;
        if (extDeviceWXLoginUI.f177781s) {
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, extDeviceWXLoginUI.getString(R.string.l7u));
        }
        intent.putExtra("rawUrl", extDeviceWXLoginUI.H + "&lang=" + k2.d());
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", false);
        oq4.l.j(extDeviceWXLoginUI, "webview", ".ui.tools.WebViewUI", intent, null);
        return false;
    }
}
