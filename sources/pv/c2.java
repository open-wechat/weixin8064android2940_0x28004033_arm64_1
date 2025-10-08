package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import java.util.List;

/* loaded from: classes12.dex */
public final class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f330845e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f330846f;

    public c2(FlutterBizPlugin flutterBizPlugin, int i16, List list) {
        this.f330844d = flutterBizPlugin;
        this.f330845e = i16;
        this.f330846f = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlutterBizPlugin flutterBizPlugin = this.f330844d;
        BizBaseCallbackApi bizBaseCallbackApi = flutterBizPlugin.f62145e;
        if (bizBaseCallbackApi != null) {
            int i16 = this.f330845e;
            bizBaseCallbackApi.onBizFinderLiveInfoUpdate(i16, this.f330846f, new b2(flutterBizPlugin, i16));
        }
    }
}
