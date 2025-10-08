package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class e2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174375d;

    public e2(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI) {
        this.f174375d = fTSSOSHomeWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        HashMap map = new HashMap();
        FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI = this.f174375d;
        map.put("sessionId", fTSSOSHomeWebViewUI.f174290r3);
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "" + fTSSOSHomeWebViewUI.K3);
        Context context = fTSSOSHomeWebViewUI.f174193s4.getContext();
        fTSSOSHomeWebViewUI.getClass();
        if (!gp.b.v(context) && !gp.b.e(context)) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            if (pp4.u.a((Activity) context, "android.permission.CAMERA", 18, "", "")) {
                VideoTransPara videoTransPara = new VideoTransPara();
                videoTransPara.f66757h = 10000;
                RecordConfigProvider recordConfigProviderF = RecordConfigProvider.f("", "", videoTransPara, 10000000, 16);
                Boolean bool = Boolean.TRUE;
                recordConfigProviderF.f146467s = bool;
                recordConfigProviderF.f146468t = Boolean.FALSE;
                recordConfigProviderF.f146470v = bool;
                recordConfigProviderF.f146463o.f61696o = fTSSOSHomeWebViewUI.getResources().getString(R.string.hku);
                ((d80.d2) ((e80.w0) bv4.n0.c(e80.w0.class))).aa(fTSSOSHomeWebViewUI, recordConfigProviderF, new l0(fTSSOSHomeWebViewUI));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSSOSHomeWebViewUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
