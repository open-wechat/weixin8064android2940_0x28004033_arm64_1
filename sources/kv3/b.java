package kv3;

import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import f4.a;
import y64.f0;

/* loaded from: classes4.dex */
public class b implements ITPPlayerListener.IOnPreparedListener {

    /* renamed from: d */
    public final /* synthetic */ y64.c f294285d;

    /* renamed from: e */
    public final /* synthetic */ AdAlphaPlayerView f294286e;

    public b(AdAlphaPlayerView adAlphaPlayerView, y64.c cVar) {
        this.f294286e = adAlphaPlayerView;
        this.f294285d = cVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer iTPPlayer) {
        SnsMethodCalculate.markStartTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$10");
        StringBuilder sb6 = new StringBuilder("onGLComponentsInited: videosize(");
        f0 f0Var = (f0) this.f294285d;
        sb6.append(f0Var.getVideoWidth());
        sb6.append(", ");
        sb6.append(f0Var.getVideoHeight());
        sb6.append(")");
        w.e("AdAlphaPlayerView", sb6.toString());
        int i16 = AdAlphaPlayerView.f153693u;
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        AdAlphaPlayerView adAlphaPlayerView = this.f294286e;
        adAlphaPlayerView.f153701n = true;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        a aVar = adAlphaPlayerView.f153703p;
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        if (aVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            a aVar2 = adAlphaPlayerView.f153703p;
            SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            aVar2.accept(null);
            SnsMethodCalculate.markStartTimeMs("access$702", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
            adAlphaPlayerView.f153703p = null;
            SnsMethodCalculate.markEndTimeMs("access$702", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView");
        }
        SnsMethodCalculate.markEndTimeMs("onPrepared", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$10");
    }
}
