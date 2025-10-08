package cj3;

import com.tencent.mm.plugin.recordvideo.ui.FakeVideoViewLayer;

/* loaded from: classes13.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FakeVideoViewLayer f24204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gk3.g f24205e;

    public b(FakeVideoViewLayer fakeVideoViewLayer, gk3.g gVar) {
        this.f24204d = fakeVideoViewLayer;
        this.f24205e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FakeVideoViewLayer.f146647s;
        this.f24204d.a(this.f24205e);
    }
}
