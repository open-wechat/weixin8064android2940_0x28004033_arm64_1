package wf4;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class d extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f391636d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f391637e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f391636d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.q2q);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391637e = (LinearLayout) viewFindViewById;
    }
}
