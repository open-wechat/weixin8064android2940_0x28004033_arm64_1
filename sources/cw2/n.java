package cw2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class n implements dw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f206551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f206552b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f206553c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f206554d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f206555e;

    public n(String str, String str2, Runnable runnable, AtomicInteger atomicInteger, di5.l lVar) {
        this.f206551a = str;
        this.f206552b = str2;
        this.f206553c = runnable;
        this.f206554d = atomicInteger;
        this.f206555e = lVar;
    }

    @Override // dw2.x
    public final void a(Map map) {
        dw2.u uVar = (dw2.u) map.get(this.f206551a);
        if (uVar != null && ((hw2.m) uVar).B) {
            dw2.u uVar2 = (dw2.u) map.get(this.f206552b);
            if (uVar2 != null && ((hw2.m) uVar2).B) {
                this.f206553c.run();
                return;
            }
        }
        if (this.f206554d.getAndSet(-1) >= 0) {
            m2.e("GameLife.PluginGameLife", "checkSessionIdAndContact get contact failed", null);
            this.f206555e.invoke(null);
        }
    }
}
