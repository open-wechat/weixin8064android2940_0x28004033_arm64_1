package s65;

import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class l4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RefreshLoadMoreLayout f352553d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f352554e;

    public l4(RefreshLoadMoreLayout refreshLoadMoreLayout, int i16) {
        this.f352553d = refreshLoadMoreLayout;
        this.f352554e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o3 actionCallback = this.f352553d.getActionCallback();
        if (actionCallback != null) {
            actionCallback.a(this.f352554e);
        }
    }
}
