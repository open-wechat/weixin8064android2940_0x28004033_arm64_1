package t15;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.matrix.MatrixOpenGLLeakResultUI;
import di5.a;

/* loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MatrixOpenGLLeakResultUI f360254d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(MatrixOpenGLLeakResultUI matrixOpenGLLeakResultUI) {
        super(0);
        this.f360254d = matrixOpenGLLeakResultUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f360254d.findViewById(R.id.kjm);
    }
}
