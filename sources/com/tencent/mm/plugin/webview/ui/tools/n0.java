package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class n0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Intent f175785d;

    /* renamed from: e */
    public final /* synthetic */ int f175786e;

    /* renamed from: f */
    public final /* synthetic */ OpenFileChooserUI f175787f;

    public n0(OpenFileChooserUI openFileChooserUI, Intent intent, int i16) {
        this.f175787f = openFileChooserUI;
        this.f175785d = intent;
        this.f175786e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = this.f175785d;
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("CropImage_OutputPath_List");
        boolean booleanExtra = intent.getBooleanExtra("isTakePhoto", false);
        boolean booleanExtra2 = intent.getBooleanExtra("CropImage_Compress_Img", true);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArrayListExtra) {
            WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(str);
            String str2 = webViewJSSDKFileItemD.f172704e;
            webViewJSSDKFileItemD.f172716t = booleanExtra2;
            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "now filepath is : %s, local id is : %s", str, str2);
            arrayList.add(str2);
        }
        String strG = com.tencent.mm.plugin.webview.model.j5.g(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "after parse to json data : %s", strG);
        Intent intent2 = new Intent();
        intent2.putExtra("key_pick_local_pic_callback_local_ids", strG);
        intent2.putExtra("key_pick_local_pic_source_type", booleanExtra ? "camera" : FFmpegMetadataRetriever.METADATA_KEY_ALBUM);
        OpenFileChooserUI openFileChooserUI = this.f175787f;
        intent2.putExtra("key_pick_local_media_show_memory_warning", openFileChooserUI.f173585t);
        openFileChooserUI.setResult(this.f175786e, intent2);
        openFileChooserUI.finish();
    }
}
