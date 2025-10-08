package xm2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class la implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ui3.z f425044d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f425045e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f425046f;

    /* renamed from: g, reason: collision with root package name */
    public final ka f425047g;

    public la(ViewGroup layout, ui3.z status) {
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(status, "status");
        this.f425044d = status;
        View viewFindViewById = layout.findViewById(R.id.cjo);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f425045e = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = layout.findViewById(R.id.cju);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f425046f = (TextView) viewFindViewById2;
        this.f425047g = new ka(this);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
    }
}
