package ag1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f3035d;

    public j(k kVar) {
        this.f3035d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar;
        k kVar = this.f3035d;
        m2.j("MicroMsg.BackupCalculator", "run: isCalculatorCancel:%s callbackConvForChoose:%s", Boolean.valueOf(kVar.f3038f.f3024a), kVar.f3036d);
        if (kVar.f3038f.f3024a || (lVar = kVar.f3036d) == null) {
            return;
        }
        lVar.l2(kVar.f3037e);
    }
}
