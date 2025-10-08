package j53;

import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import kotlin.jvm.internal.e0;

/* loaded from: classes3.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PreviewGestureContainer f277330d;

    /* renamed from: e */
    public final /* synthetic */ e0 f277331e;

    /* renamed from: f */
    public final /* synthetic */ e0 f277332f;

    public i(PreviewGestureContainer previewGestureContainer, float f16, e0 e0Var, e0 e0Var2, j55.j jVar) {
        this.f277330d = previewGestureContainer;
        this.f277331e = e0Var;
        this.f277332f = e0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PreviewGestureContainer previewGestureContainer = this.f277330d;
        previewGestureContainer.B(2.0f, previewGestureContainer.getContentViewScale()[0], this.f277331e.f292774d, this.f277332f.f292774d, null);
    }
}
