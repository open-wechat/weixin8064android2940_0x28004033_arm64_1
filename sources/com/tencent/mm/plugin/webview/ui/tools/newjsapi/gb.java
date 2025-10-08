package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class gb implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176078d;

    public gb(gj4.j jVar) {
        this.f176078d = jVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        ib ibVar = ib.f176126d;
        gj4.j jVar = this.f176078d;
        switch (itemId) {
            case 2147483645:
                HashMap mapE = ib.e(ibVar, ib.f176128f);
                Context context = jVar.f247396a;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
                ((WebViewUI) context).C1.g0().j0(0, mapE, 2);
                break;
            case 2147483646:
                HashMap mapE2 = ib.e(ibVar, ib.f176127e);
                Context context2 = jVar.f247396a;
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
                ((WebViewUI) context2).C1.g0().h0(mapE2, 3);
                break;
            default:
                HashMap map = new HashMap();
                CharSequence title = menuItem.getTitle();
                kotlin.jvm.internal.o.d(title);
                map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, title);
                map.put(gl.d4.COL_ID, Integer.valueOf(menuItem.getItemId()));
                gj4.g gVar = jVar.f247399d;
                kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
                ((gj4.m) gVar).n("onShareCustomMenuItemClick", map);
                break;
        }
    }
}
