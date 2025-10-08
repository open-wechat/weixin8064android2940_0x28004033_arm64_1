package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f176732d;

    /* renamed from: e */
    public final /* synthetic */ Intent f176733e;

    /* renamed from: f */
    public final /* synthetic */ int f176734f;

    /* renamed from: g */
    public final /* synthetic */ OpenFileChooserUI f176735g;

    public u(OpenFileChooserUI openFileChooserUI, String str, Intent intent, int i16) {
        this.f176735g = openFileChooserUI;
        this.f176732d = str;
        this.f176733e = intent;
        this.f176734f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList();
        String str = this.f176732d;
        WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(str);
        webViewJSSDKFileItemD.f172716t = true;
        webViewJSSDKFileItemD.f172710n = 1;
        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
        arrayList.add(webViewJSSDKFileItemD.f172704e);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "filepath is : %s, local id is : %s", str, webViewJSSDKFileItemD.f172704e);
        OpenFileChooserUI openFileChooserUI = this.f176735g;
        String strG = com.tencent.mm.sdk.platformtools.x8.D0(openFileChooserUI.f173582q, com.tencent.mm.plugin.appbrand.jsapi.media.c3.NAME) ? com.tencent.mm.plugin.webview.model.j5.g(arrayList) : com.tencent.mm.plugin.webview.model.j5.h(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "after parse to json data : %s", strG);
        Intent intent = this.f176733e;
        intent.putExtra("key_pick_local_media_local_ids", strG);
        intent.putExtra("key_pick_local_media_callback_type", 2);
        intent.putExtra("key_pick_local_media_show_memory_warning", openFileChooserUI.f173585t);
        intent.putExtra("key_pick_local_pic_source_type", openFileChooserUI.f173583r ? "camera" : FFmpegMetadataRetriever.METADATA_KEY_ALBUM);
        openFileChooserUI.setResult(this.f176734f, intent);
        openFileChooserUI.finish();
    }
}
