package ag1;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f3033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f3034e;

    public i(h hVar, l lVar, LinkedList linkedList) {
        this.f3033d = lVar;
        this.f3034e = linkedList;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = this.f3033d;
        if (lVar != null) {
            lVar.l2(this.f3034e);
        }
    }
}
