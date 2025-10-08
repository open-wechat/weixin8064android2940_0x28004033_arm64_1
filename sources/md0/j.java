package md0;

import com.tencent.mm.flutter.ui.FlutterViewEngine;
import io.flutter.embedding.android.ExclusiveAppComponent;

/* loaded from: classes12.dex */
public final class j implements ExclusiveAppComponent {

    /* renamed from: a */
    public final /* synthetic */ FlutterViewEngine f303905a;

    public j(FlutterViewEngine flutterViewEngine) {
        this.f303905a = flutterViewEngine;
    }

    @Override // io.flutter.embedding.android.ExclusiveAppComponent
    public void detachFromFlutterEngine() {
        this.f303905a.h();
    }

    @Override // io.flutter.embedding.android.ExclusiveAppComponent
    public Object getAppComponent() {
        return this.f303905a.f64138m;
    }
}
