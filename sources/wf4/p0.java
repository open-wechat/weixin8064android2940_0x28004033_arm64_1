package wf4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f391709d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f391710e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f391709d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.pyk);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391710e = (TextView) viewFindViewById;
    }
}
