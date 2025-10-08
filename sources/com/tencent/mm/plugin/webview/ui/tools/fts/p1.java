package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes3.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONArray f174541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174542e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174543f;

    public p1(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI, JSONArray jSONArray, String str) {
        this.f174543f = fTSSOSHomeWebViewUI;
        this.f174541d = jSONArray;
        this.f174542e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f174543f.f173806x0;
        if (!mVar.f247431i) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetVertSearchEntriesData fail, not ready", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onGetVertSearchEntriesData success, ready", null);
        HashMap map = new HashMap();
        map.put("items", this.f174541d);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.f174542e);
        com.tencent.mm.sdk.platformtools.x3.h(new gj4.d1(mVar, gj4.x2.c("onGetVertSearchEntriesData", map, mVar.f247439q, mVar.f247440r)));
    }
}
