package qo4;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes9.dex */
public class f0 implements j0 {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f338501a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f338502b;

    public f0(j0 j0Var) {
        this.f338502b = j0Var;
        a();
    }

    @Override // qo4.j0
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "markDeepLinkDoneWillBeCallback#buildWeAppStartCallback", null);
        this.f338502b.a();
    }

    @Override // qo4.j0
    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "onDeepLinkDone#buildWeAppStartCallback", null);
        if (this.f338501a.compareAndSet(false, true)) {
            this.f338502b.c();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "onDeepLinkDone#buildWeAppStartCallback, already callback", null);
        }
    }
}
