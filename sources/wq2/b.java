package wq2;

import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.embedding.engine.renderer.FlutterUiDisplayListener;

/* loaded from: classes12.dex */
public class b implements FlutterUiDisplayListener {
    public b(c cVar) {
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiDisplayed() {
        m2.j("MicroMsg.Flutter.EngineDataReportHandler", "onFlutterUiDisplayed", null);
    }

    @Override // io.flutter.embedding.engine.renderer.FlutterUiDisplayListener
    public void onFlutterUiNoLongerDisplayed() {
    }
}
