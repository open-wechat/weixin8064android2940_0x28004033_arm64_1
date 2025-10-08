package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class c4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352373d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f352374e;

    public c4(RefreshLoadMoreLayout refreshLoadMoreLayout, boolean z16) {
        this.f352373d = refreshLoadMoreLayout;
        this.f352374e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kotlin.jvm.internal.e0 e0Var = new kotlin.jvm.internal.e0();
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352373d;
        e0Var.f292774d = refreshLoadMoreLayout.getTranslationY();
        kotlin.jvm.internal.e0 e0Var2 = new kotlin.jvm.internal.e0();
        e0Var2.f292774d = refreshLoadMoreLayout.getTranslationY();
        refreshLoadMoreLayout.q(this.f352374e, new a4(e0Var, refreshLoadMoreLayout, e0Var2), new b4(refreshLoadMoreLayout, e0Var, e0Var2));
    }
}
