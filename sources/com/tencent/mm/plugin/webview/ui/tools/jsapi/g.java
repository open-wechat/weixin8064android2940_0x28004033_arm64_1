package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebViewJSSDKFileItem f175006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175007e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f175008f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f175009g;

    public g(WebViewJSSDKFileItem webViewJSSDKFileItem, y0 y0Var, int i16, boolean z16) {
        this.f175006d = webViewJSSDKFileItem;
        this.f175007e = y0Var;
        this.f175008f = i16;
        this.f175009g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, NumberFormatException, UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f175006d.f172704e);
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_pic_source_type", "camera");
        intent.putExtra("key_pick_local_media_local_ids", this.f175009g ? com.tencent.mm.plugin.webview.model.j5.g(arrayList) : com.tencent.mm.plugin.webview.model.j5.h(arrayList));
        this.f175007e.mmOnActivityResult(this.f175008f, -1, intent);
    }
}
