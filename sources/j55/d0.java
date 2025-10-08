package j55;

import com.tencent.mm.ui.widget.cropview.DragExitCropLayout;

/* loaded from: classes3.dex */
public final class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ DragExitCropLayout f277363d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.e0 f277364e;

    /* renamed from: f */
    public final /* synthetic */ float f277365f;

    /* renamed from: g */
    public final /* synthetic */ float f277366g;

    public d0(DragExitCropLayout dragExitCropLayout, kotlin.jvm.internal.e0 e0Var, float f16, float f17) {
        this.f277363d = dragExitCropLayout;
        this.f277364e = e0Var;
        this.f277365f = f16;
        this.f277366g = f17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f16 = this.f277364e.f292774d;
        DragExitCropLayout dragExitCropLayout = this.f277363d;
        dragExitCropLayout.B(f16, dragExitCropLayout.getContentViewScale()[0], this.f277365f, this.f277366g, null);
    }
}
