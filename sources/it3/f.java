package it3;

import android.webkit.WebView;
import android.widget.FrameLayout;
import b43.z;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes6.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f272393d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar) {
        super(0);
        this.f272393d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz$destroy$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz$destroy$1");
        SnsMethodCalculate.markStartTimeMs("access$getVConsoleInspectorContainer$p", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        h hVar = this.f272393d;
        FrameLayout frameLayout = hVar.f272396y;
        SnsMethodCalculate.markEndTimeMs("access$getVConsoleInspectorContainer$p", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        if (frameLayout != null) {
            SnsMethodCalculate.markStartTimeMs("access$getVConsoleInspector$p", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
            b43.q qVar = hVar.f272395x;
            SnsMethodCalculate.markEndTimeMs("access$getVConsoleInspector$p", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
            if (qVar != null) {
                z zVar = (z) qVar;
                zVar.f11929e = null;
                WebView webView = zVar.f11930f;
                if (webView != null) {
                    frameLayout.removeView(webView);
                }
                b43.d dVar = zVar.f11931g;
                if (dVar != null) {
                    frameLayout.removeView(dVar);
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$setVConsoleInspectorContainer$p", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
            hVar.f272396y = null;
            SnsMethodCalculate.markEndTimeMs("access$setVConsoleInspectorContainer$p", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        }
        SnsMethodCalculate.markStartTimeMs("access$getVConsoleInspector$p", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        b43.q qVar2 = hVar.f272395x;
        SnsMethodCalculate.markEndTimeMs("access$getVConsoleInspector$p", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        if (qVar2 != null) {
            qVar2.b();
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz$destroy$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz$destroy$1");
        return f0Var;
    }
}
