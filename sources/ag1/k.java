package ag1;

import com.tencent.mm.repairer.config.backup.RepairerConfigBackupConvCalcuDelay;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.LinkedList;
import v55.c1;

/* loaded from: classes14.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f3036d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f3037e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f3038f;

    public k(h hVar, l lVar, LinkedList linkedList) {
        this.f3038f = hVar;
        this.f3036d = lVar;
        this.f3037e = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        try {
            Thread.sleep(c1.f378898a.g(new RepairerConfigBackupConvCalcuDelay()));
        } catch (InterruptedException unused) {
        }
        x3.h(new j(this));
    }
}
