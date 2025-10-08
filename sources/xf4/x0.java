package xf4;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f423194d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f423195e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f423194d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.qc6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f423195e = (LinearLayout) viewFindViewById;
    }
}
