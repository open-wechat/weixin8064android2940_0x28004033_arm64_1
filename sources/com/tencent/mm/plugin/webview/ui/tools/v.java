package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f176762d;

    /* renamed from: e */
    public final /* synthetic */ boolean f176763e;

    /* renamed from: f */
    public final /* synthetic */ List f176764f;

    /* renamed from: g */
    public final /* synthetic */ int f176765g;

    /* renamed from: h */
    public final /* synthetic */ OpenFileChooserUI f176766h;

    public v(OpenFileChooserUI openFileChooserUI, ArrayList arrayList, boolean z16, List list, int i16) {
        this.f176766h = openFileChooserUI;
        this.f176762d = arrayList;
        this.f176763e = z16;
        this.f176764f = list;
        this.f176765g = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String strG;
        String str;
        OpenFileChooserUI openFileChooserUI = this.f176766h;
        boolean z16 = openFileChooserUI.f173586u;
        boolean z17 = this.f176763e;
        if (z16) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f176762d.iterator();
            while (it.hasNext()) {
                GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
                if (galleryItem$MediaItem.getClass() == GalleryItem$ImageMediaItem.class) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "it is a image not live", null);
                    WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(galleryItem$MediaItem.f130043d);
                    String str2 = webViewJSSDKFileItemD.f172704e;
                    webViewJSSDKFileItemD.f172716t = z17;
                    com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "now filepath is : %s, local id is : %s", galleryItem$MediaItem.f130043d, str2);
                    if (com.tencent.mm.sdk.platformtools.x8.D0(openFileChooserUI.f173582q, com.tencent.mm.plugin.appbrand.jsapi.media.c3.NAME)) {
                        jSONArray.put(str2);
                    } else {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(gl.d4.COL_LOCALID, str2);
                        } catch (JSONException e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenFileChooserUI", e16, "", new Object[0]);
                        }
                        jSONArray.put(jSONObject);
                    }
                }
                if (galleryItem$MediaItem.getClass() == GalleryItem$LivePhotoMediaItem.class) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "it is a livephoto", null);
                    boolean z18 = true;
                    if (((GalleryItem$LivePhotoMediaItem) galleryItem$MediaItem).C != 1) {
                        str = "";
                        yo.u0 u0VarDa = ((br.q) ((vj.u7) bv4.n0.c(vj.u7.class))).da(galleryItem$MediaItem.f130047h, galleryItem$MediaItem.f130043d, galleryItem$MediaItem.f130046g);
                        z18 = u0VarDa.f438078a.f438063a;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "livePhoto is no parse >> parse result :%b errCode: %s", Boolean.valueOf(z18), u0VarDa.toString());
                    } else {
                        str = "";
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "isParsedVideo == 1!", null);
                    }
                    if (z18) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "getVideoMetaData success", null);
                        WebViewJSSDKVideoItem webViewJSSDKVideoItemB = com.tencent.mm.plugin.webview.model.h4.b(galleryItem$MediaItem.f130043d);
                        String str3 = webViewJSSDKVideoItemB.f172704e;
                        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKVideoItemB);
                        WebViewJSSDKFileItem webViewJSSDKFileItemD2 = com.tencent.mm.plugin.webview.model.h4.d(galleryItem$MediaItem.f130046g);
                        String str4 = webViewJSSDKFileItemD2.f172704e;
                        webViewJSSDKFileItemD2.f172716t = z17;
                        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD2);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "now filepath is : %s, local id is : %s videolocal id is : %s", galleryItem$MediaItem.f130043d, str4, str3);
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put(gl.d4.COL_LOCALID, str4);
                            jSONObject2.put("videoLocalId", str3);
                        } catch (JSONException e17) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenFileChooserUI", e17, str, new Object[0]);
                        }
                        jSONArray.put(jSONObject2);
                    } else {
                        String str5 = str;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "getVideoMetaData fail", null);
                        WebViewJSSDKFileItem webViewJSSDKFileItemD3 = com.tencent.mm.plugin.webview.model.h4.d(galleryItem$MediaItem.f130046g);
                        String str6 = webViewJSSDKFileItemD3.f172704e;
                        webViewJSSDKFileItemD3.f172716t = z17;
                        com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD3);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "now filepath is : %s, local id is : %s", galleryItem$MediaItem.f130046g, str6);
                        if (com.tencent.mm.sdk.platformtools.x8.D0(openFileChooserUI.f173582q, com.tencent.mm.plugin.appbrand.jsapi.media.c3.NAME)) {
                            jSONArray.put(str6);
                        } else {
                            JSONObject jSONObject3 = new JSONObject();
                            try {
                                jSONObject3.put(gl.d4.COL_LOCALID, str6);
                            } catch (JSONException e18) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenFileChooserUI", e18, str5, new Object[0]);
                            }
                            jSONArray.put(jSONObject3);
                        }
                    }
                }
            }
            strG = jSONArray.toString();
        } else {
            ArrayList arrayList = new ArrayList();
            for (String str7 : this.f176764f) {
                WebViewJSSDKFileItem webViewJSSDKFileItemD4 = com.tencent.mm.plugin.webview.model.h4.d(str7);
                String str8 = webViewJSSDKFileItemD4.f172704e;
                webViewJSSDKFileItemD4.f172716t = z17;
                com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD4);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "now filepath is : %s, local id is : %s", str7, str8);
                arrayList.add(str8);
            }
            strG = com.tencent.mm.sdk.platformtools.x8.D0(openFileChooserUI.f173582q, com.tencent.mm.plugin.appbrand.jsapi.media.c3.NAME) ? com.tencent.mm.plugin.webview.model.j5.g(arrayList) : com.tencent.mm.plugin.webview.model.j5.h(arrayList);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenFileChooserUI", "after parse to json data : %s", strG);
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_media_local_ids", strG);
        intent.putExtra("key_pick_local_media_show_memory_warning", openFileChooserUI.f173585t);
        intent.putExtra("key_pick_local_media_callback_type", 2);
        intent.putExtra("key_pick_local_pic_source_type", openFileChooserUI.f173583r ? "camera" : FFmpegMetadataRetriever.METADATA_KEY_ALBUM);
        openFileChooserUI.setResult(this.f176765g, intent);
        openFileChooserUI.finish();
    }
}
