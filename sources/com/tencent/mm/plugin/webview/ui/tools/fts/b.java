package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f174342d;

    public b(c cVar) {
        this.f174342d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.BaseSOSWebViewUI", "onClickCancelBtn js api run onSOSCancelButtonClick", null);
        c cVar = this.f174342d;
        gj4.m mVarE9 = cVar.f174351d.e9();
        int i16 = cVar.f174351d.K3;
        mVarE9.getClass();
        HashMap map = new HashMap();
        map.put("isCancelButtonClick", 1);
        map.put("isInputChange", 1);
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(i16));
        mVarE9.g0("onSearchInputChange", map, null);
        BaseSOSWebViewUI baseSOSWebViewUI = cVar.f174351d;
        baseSOSWebViewUI.E4 = false;
        baseSOSWebViewUI.X9();
    }
}
