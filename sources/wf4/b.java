package wf4;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class b extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f391617d;

    /* renamed from: e, reason: collision with root package name */
    public final View f391618e;

    /* renamed from: f, reason: collision with root package name */
    public final u f391619f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f391617d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.q2m);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391618e = viewFindViewById;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f391619f = new u(context, viewFindViewById);
    }
}
