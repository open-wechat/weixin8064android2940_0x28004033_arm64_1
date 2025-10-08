package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.view.MenuItem;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class hb implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f176094d;

    public hb(gj4.j jVar) {
        this.f176094d = jVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        HashMap map = new HashMap();
        CharSequence title = menuItem.getTitle();
        kotlin.jvm.internal.o.d(title);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, title);
        map.put(gl.d4.COL_ID, Integer.valueOf(menuItem.getItemId()));
        gj4.g gVar = this.f176094d.f247399d;
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.jsapi.JsApiHandler");
        ((gj4.m) gVar).n("onShareCustomMenuItemClick", map);
    }
}
