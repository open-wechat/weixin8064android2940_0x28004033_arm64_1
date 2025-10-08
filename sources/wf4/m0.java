package wf4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class m0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f391688d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f391689e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f391688d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.py7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391689e = (TextView) viewFindViewById;
    }
}
