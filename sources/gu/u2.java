package gu;

import com.tencent.mm.autogen.events.FinderLiveSwitchEvent;
import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;

/* loaded from: classes12.dex */
public final class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBrandEcsPlugin f256061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSwitchEvent f256062e;

    public u2(FlutterBrandEcsPlugin flutterBrandEcsPlugin, FinderLiveSwitchEvent finderLiveSwitchEvent) {
        this.f256061d = flutterBrandEcsPlugin;
        this.f256062e = finderLiveSwitchEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f256061d.f62087e;
        if (bizBaseCallbackApi != null) {
            String liveId = this.f256062e.f51644g.f212485b;
            kotlin.jvm.internal.o.f(liveId, "liveId");
            bizBaseCallbackApi.onFinderLiveStatusChange(liveId, t2.f256054d);
        }
    }
}
