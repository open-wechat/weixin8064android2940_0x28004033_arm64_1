package fe2;

import android.view.View;

/* loaded from: classes3.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f228279e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f228280f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f228281g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f228282h;

    public q(l5 l5Var, View view, boolean z16, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2) {
        this.f228278d = l5Var;
        this.f228279e = view;
        this.f228280f = z16;
        this.f228281g = f0Var;
        this.f228282h = f0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f228278d.P(this.f228279e, this.f228280f, this.f228281g.f292775d, this.f228282h.f292775d);
    }
}
