package mb2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a */
    public final View f303748a;

    /* renamed from: b */
    public final nb2.a f303749b;

    /* renamed from: c */
    public final ViewGroup f303750c;

    /* renamed from: d */
    public final TextView f303751d;

    public b(View root, nb2.a adapter) {
        o.g(root, "root");
        o.g(adapter, "adapter");
        this.f303748a = root;
        this.f303749b = adapter;
        View viewFindViewById = root.findViewById(R.id.fb4);
        o.f(viewFindViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.f303750c = viewGroup;
        View viewFindViewById2 = root.findViewById(R.id.jk6);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f303751d = (TextView) viewFindViewById2;
        viewGroup.setOnClickListener(new a(this));
    }
}
