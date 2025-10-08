package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public class g0 implements Continuation {

    /* renamed from: d */
    public final /* synthetic */ OpenFileChooserUI f174684d;

    public g0(OpenFileChooserUI openFileChooserUI) {
        this.f174684d = openFileChooserUI;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return th5.m.f364638d;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "optRecord finish", null);
        boolean z16 = obj instanceof e80.g1;
        OpenFileChooserUI openFileChooserUI = this.f174684d;
        if (z16) {
            final e80.g1 g1Var = (e80.g1) obj;
            if (g1Var.f219659b != -1 || g1Var.f219660c != 0) {
                Intent intent = new Intent();
                intent.putExtra("key_pick_local_media_show_memory_warning", openFileChooserUI.f173585t);
                openFileChooserUI.setResult(g1Var.f219659b, intent);
                openFileChooserUI.finish();
                return;
            }
            e80.f1 f1VarA = g1Var.a();
            boolean zA = f1VarA.a();
            final String str = f1VarA.f219648b;
            if (zA) {
                final Intent intent2 = new Intent();
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "picture_picturePath file is not exist! path:%s", str);
                    intent2.putExtra("key_pick_local_pic_fail_reason", "can't get the image's filePath!");
                    openFileChooserUI.setResult(1, intent2);
                    openFileChooserUI.finish();
                    return;
                }
                com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                    wi4.a.a(new Runnable() { // from class: com.tencent.mm.plugin.webview.ui.tools.g0$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            g0 g0Var = this.f174685d;
                            g0Var.getClass();
                            ArrayList arrayList = new ArrayList();
                            String str3 = str;
                            WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(str3);
                            webViewJSSDKFileItemD.f172716t = true;
                            webViewJSSDKFileItemD.f172710n = 1;
                            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
                            arrayList.add(webViewJSSDKFileItemD.f172704e);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "filepath is : %s, local id is : %s", str3, webViewJSSDKFileItemD.f172704e);
                            OpenFileChooserUI openFileChooserUI2 = g0Var.f174684d;
                            String strG = com.tencent.mm.sdk.platformtools.x8.D0(openFileChooserUI2.f173582q, com.tencent.mm.plugin.appbrand.jsapi.media.c3.NAME) ? com.tencent.mm.plugin.webview.model.j5.g(arrayList) : com.tencent.mm.plugin.webview.model.j5.h(arrayList);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "after parse to json data : %s", strG);
                            Intent intent3 = intent2;
                            intent3.putExtra("key_pick_local_media_local_ids", strG);
                            intent3.putExtra("key_pick_local_media_callback_type", 2);
                            intent3.putExtra("key_pick_local_media_show_memory_warning", openFileChooserUI2.f173585t);
                            intent3.putExtra("key_pick_local_pic_source_type", openFileChooserUI2.f173583r ? "camera" : FFmpegMetadataRetriever.METADATA_KEY_ALBUM);
                            openFileChooserUI2.setResult(g1Var.f219659b, intent3);
                            openFileChooserUI2.finish();
                        }
                    });
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "picture filePath is not nil, but couldn't access the picture! The reason might be no permissions! path:%s", str);
                intent2.putExtra("key_pick_local_pic_fail_reason", "can't have access to the image!");
                openFileChooserUI.setResult(1, intent2);
                openFileChooserUI.finish();
                return;
            }
            openFileChooserUI.f173580o = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "videoFilePath:%s", str);
            if (!openFileChooserUI.T6(openFileChooserUI.f173581p)) {
                String str3 = f1VarA.f219649c;
                if (openFileChooserUI.T6(str3)) {
                    openFileChooserUI.f173581p = str3;
                }
            }
            com.tencent.mm.vfs.r6 r6Var = TextUtils.isEmpty(openFileChooserUI.f173580o) ? null : new com.tencent.mm.vfs.r6(openFileChooserUI.f173580o);
            if (r6Var != null && r6Var.m()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "video file is exist! path:%s", openFileChooserUI.f173580o);
                openFileChooserUI.N6(openFileChooserUI.f173580o);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenFileChooserUI", "video file is not exist! path:%s", openFileChooserUI.f173580o);
        }
        Intent intent3 = new Intent();
        intent3.putExtra("key_pick_local_media_show_memory_warning", openFileChooserUI.f173585t);
        openFileChooserUI.setResult(1, intent3);
        openFileChooserUI.finish();
    }
}
