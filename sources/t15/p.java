package t15;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.matrix.MatrixMemoryHookResultUI;
import di5.a;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MatrixMemoryHookResultUI f360275d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(MatrixMemoryHookResultUI matrixMemoryHookResultUI) {
        super(0);
        this.f360275d = matrixMemoryHookResultUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f360275d.findViewById(R.id.f42277jg5);
    }
}
