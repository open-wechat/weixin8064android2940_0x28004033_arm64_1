package mr2;

import com.tencent.mm.flutter.ui.FlutterViewEngine;
import com.tencent.mm.plugin.flutter.ui.MMFlutterViewActivity;
import io.flutter.embedding.android.FlutterView;
import y45.t2;

/* loaded from: classes12.dex */
public final class k implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMFlutterViewActivity f306333a;

    public k(MMFlutterViewActivity mMFlutterViewActivity) {
        this.f306333a = mMFlutterViewActivity;
    }

    @Override // y45.t2
    public void a(int i16) {
        FlutterViewEngine flutterViewEngine = this.f306333a.f129112g;
        if (flutterViewEngine != null) {
            flutterViewEngine.j();
        }
    }

    @Override // y45.t2
    public void b(int i16, int i17, int i18, int i19, float f16) {
    }

    @Override // y45.t2
    public void c() {
        FlutterViewEngine flutterViewEngine = this.f306333a.f129112g;
        if (flutterViewEngine != null) {
            FlutterView flutterView = flutterViewEngine.f64140o;
            if (flutterView != null) {
                flutterView.setEnableSwitchSurface(true);
            }
            flutterViewEngine.k();
        }
    }
}
