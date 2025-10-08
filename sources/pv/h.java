package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizFinderLivePlayerPlugin;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes12.dex */
public final class h implements sb5.l {

    /* renamed from: a */
    public final /* synthetic */ FlutterBizFinderLivePlayerPlugin f330879a;

    public h(FlutterBizFinderLivePlayerPlugin flutterBizFinderLivePlayerPlugin) {
        this.f330879a = flutterBizFinderLivePlayerPlugin;
    }

    @Override // sb5.l
    public boolean a() {
        MMActivity mMActivity = this.f330879a.f62126f;
        return (mMActivity == null || mMActivity.isStopped()) ? false : true;
    }
}
