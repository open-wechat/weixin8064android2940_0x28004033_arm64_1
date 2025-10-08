package cw2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f206559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f206560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f206561f;

    public o(AtomicInteger atomicInteger, LinkedList linkedList, di5.l lVar) {
        this.f206559d = atomicInteger;
        this.f206560e = linkedList;
        this.f206561f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f206559d.incrementAndGet() == 2) {
            StringBuilder sb6 = new StringBuilder("checkSessionIdAndContact success: ");
            LinkedList linkedList = this.f206560e;
            sb6.append((String) linkedList.get(0));
            m2.j("GameLife.PluginGameLife", sb6.toString(), null);
            this.f206561f.invoke(linkedList.get(0));
        }
    }
}
