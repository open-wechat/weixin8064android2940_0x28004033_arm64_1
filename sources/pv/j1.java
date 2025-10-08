package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import com.tencent.pigeon.biz_base.BizBaseCallbackApi;
import com.tencent.pigeon.biz_base.BizFinderLiveInfo;
import java.util.List;
import kotlin.Result;

/* loaded from: classes12.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f330896e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f330897f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f330898g;

    public j1(FlutterBizPlugin flutterBizPlugin, int i16, List list, di5.l lVar) {
        this.f330895d = flutterBizPlugin;
        this.f330896e = i16;
        this.f330897f = list;
        this.f330898g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BizBaseCallbackApi bizBaseCallbackApi = this.f330895d.f62145e;
        List<BizFinderLiveInfo> list = this.f330897f;
        if (bizBaseCallbackApi != null) {
            bizBaseCallbackApi.onBizFinderLiveInfoUpdate(this.f330896e, list, i1.f330891d);
        }
        di5.l lVar = this.f330898g;
        if (lVar != null) {
            Result.Companion companion = Result.INSTANCE;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(ph5.n0.T0(list))));
        }
    }
}
