package y45;

import android.graphics.Matrix;
import com.tencent.mm.ui.widget.TouchMediaPreviewLayout;

/* loaded from: classes3.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ float f429893d;

    /* renamed from: e */
    public final /* synthetic */ float f429894e;

    /* renamed from: f */
    public final /* synthetic */ TouchMediaPreviewLayout f429895f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(float f16, float f17, TouchMediaPreviewLayout touchMediaPreviewLayout) {
        super(1);
        this.f429893d = f16;
        this.f429894e = f17;
        this.f429895f = touchMediaPreviewLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Matrix it = (Matrix) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.postTranslate(this.f429893d, this.f429894e);
        this.f429895f.G = true;
        return Boolean.TRUE;
    }
}
