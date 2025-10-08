package pv;

import com.tencent.mm.autogen.events.FinderLiveSwitchEvent;
import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;

/* loaded from: classes12.dex */
public final class s1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSwitchEvent f330992e;

    public s1(FlutterBizPlugin flutterBizPlugin, FinderLiveSwitchEvent finderLiveSwitchEvent) {
        this.f330991d = flutterBizPlugin;
        this.f330992e = finderLiveSwitchEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f330991d.f62145e;
        if (bizBaseCallbackApi != null) {
            String liveId = this.f330992e.f51644g.f212485b;
            kotlin.jvm.internal.o.f(liveId, "liveId");
            bizBaseCallbackApi.onFinderLiveStatusChange(liveId, r1.f330986d);
        }
    }
}
