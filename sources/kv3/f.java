package kv3;

import com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import y64.f0;

/* loaded from: classes4.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AdAlphaPlayerView f294290d;

    public f(AdAlphaPlayerView adAlphaPlayerView) {
        this.f294290d = adAlphaPlayerView;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$14");
        synchronized (this.f294290d) {
            try {
                try {
                    ((f0) this.f294290d.f153695e).stopAsync();
                    ((f0) this.f294290d.f153695e).release();
                } finally {
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$14");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$14");
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.alphavideo.AdAlphaPlayerView$14");
    }
}
