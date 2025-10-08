package cw2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class m implements dw2.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f206537a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f206538b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LinkedList f206539c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f206540d;

    public m(AtomicInteger atomicInteger, di5.l lVar, LinkedList linkedList, Runnable runnable) {
        this.f206537a = atomicInteger;
        this.f206538b = lVar;
        this.f206539c = linkedList;
        this.f206540d = runnable;
    }

    @Override // dw2.d0
    public final void a(String str) {
        if (!(str == null || str.length() == 0)) {
            this.f206539c.add(str);
            this.f206540d.run();
        } else if (this.f206537a.getAndSet(-1) >= 0) {
            m2.e("GameLife.PluginGameLife", "checkSessionIdAndContact get session failed", null);
            this.f206538b.invoke(null);
        }
    }
}
