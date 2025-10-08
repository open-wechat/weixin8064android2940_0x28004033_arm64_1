package uf5;

import io.flutter.embedding.android.ExclusiveAppComponent;

/* loaded from: classes12.dex */
public class j implements ExclusiveAppComponent {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f372740a;

    public j(a aVar) {
        this.f372740a = aVar;
    }

    @Override // io.flutter.embedding.android.ExclusiveAppComponent
    public void detachFromFlutterEngine() {
    }

    @Override // io.flutter.embedding.android.ExclusiveAppComponent
    public Object getAppComponent() {
        return this.f372740a.f372718c.getActivity();
    }
}
