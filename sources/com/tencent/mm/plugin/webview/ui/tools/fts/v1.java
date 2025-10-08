package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f174637e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174638f;

    public v1(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI, int i16, int i17) {
        this.f174638f = fTSSOSHomeWebViewUI;
        this.f174636d = i16;
        this.f174637e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f174636d;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = this.f174637e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.FTSSOSHomeWebViewUI", "showNavBarShadow %s %s", numValueOf, Integer.valueOf(i17));
        int i18 = i16 + (i17 * TPMediaCodecProfileLevel.HEVCMainTierLevel62);
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174638f;
        fTSSOSHomeWebViewUI.K4.setBackgroundColor(i18);
        View view = fTSSOSHomeWebViewUI.K4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$19", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$19", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        fTSSOSHomeWebViewUI.K4.setOnClickListener(fTSSOSHomeWebViewUI.f174268x5);
        fTSSOSHomeWebViewUI.f174257m5 = true;
    }
}
