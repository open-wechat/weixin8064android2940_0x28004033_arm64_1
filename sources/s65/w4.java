package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class w4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f352662e;

    public w4(RefreshLoadMoreLayout refreshLoadMoreLayout, di5.a aVar) {
        this.f352661d = refreshLoadMoreLayout;
        this.f352662e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f352661d;
        refreshLoadMoreLayout.t(new v4(refreshLoadMoreLayout));
        this.f352662e.invoke();
    }
}
