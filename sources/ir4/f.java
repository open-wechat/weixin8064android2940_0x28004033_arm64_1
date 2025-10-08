package ir4;

/* loaded from: classes9.dex */
public final class f extends com.tencent.matrix.lifecycle.h {
    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        n.f272236a.x("onBackToFront", 0, System.currentTimeMillis());
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        n.f272236a.y("onFrontToBack", 0, System.currentTimeMillis());
    }
}
