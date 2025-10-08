package wq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f394315d;

    public e(g gVar) {
        this.f394315d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        this.f394315d.d();
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.animproxy.scene.RandomSpriteAnimScene$1");
    }
}
