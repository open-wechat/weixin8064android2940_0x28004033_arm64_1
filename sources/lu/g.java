package lu;

import com.tencent.mm.feature.brandecs.flutter.FlutterBrsFinderLivePlayerPlugin;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes12.dex */
public final class g implements sb5.l {

    /* renamed from: a */
    public final /* synthetic */ FlutterBrsFinderLivePlayerPlugin f300535a;

    public g(FlutterBrsFinderLivePlayerPlugin flutterBrsFinderLivePlayerPlugin) {
        this.f300535a = flutterBrsFinderLivePlayerPlugin;
    }

    @Override // sb5.l
    public boolean a() {
        MMActivity mMActivity = this.f300535a.f62111f;
        return (mMActivity == null || mMActivity.isStopped()) ? false : true;
    }
}
