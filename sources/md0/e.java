package md0;

import io.flutter.embedding.android.FlutterView;

/* loaded from: classes12.dex */
public final class e implements FlutterView.FontScaleDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f303895a;

    public e(di5.a aVar) {
        this.f303895a = aVar;
    }

    @Override // io.flutter.embedding.android.FlutterView.FontScaleDelegate
    public float getFontScale() {
        return ((Number) this.f303895a.invoke()).floatValue();
    }
}
