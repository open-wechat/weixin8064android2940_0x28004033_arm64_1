package k3;

import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import q2.y1;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f285927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(y1 y1Var) {
        super(0);
        this.f285927d = y1Var;
    }

    @Override // di5.a
    public Object invoke() {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        Object obj = this.f285927d.f332523a;
        kotlin.jvm.internal.o.d(obj);
        View typedView$ui_release = ((h0) obj).getTypedView$ui_release();
        if (typedView$ui_release != null) {
            typedView$ui_release.saveHierarchyState(sparseArray);
        }
        return sparseArray;
    }
}
