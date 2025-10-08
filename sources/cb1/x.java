package cb1;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;
import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class x extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final k6 f21705d;

    /* renamed from: e, reason: collision with root package name */
    public final View f21706e;

    /* renamed from: f, reason: collision with root package name */
    public final View f21707f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(k6 runtime) {
        super(runtime.U());
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f21705d = runtime;
        View viewInflate = View.inflate(getContext(), R.layout.aln, this);
        View viewFindViewById = viewInflate.findViewById(R.id.qtu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R.id.qts);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f21706e = viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.qtt);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f21707f = viewFindViewById3;
        ((TextView) viewFindViewById).setText(runtime.a0().D1.R);
        viewFindViewById2.setOnClickListener(new w(this));
        WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener = runtime.a0().D1.S;
        if (weAppHalfScreenHeaderTipsListener != null) {
            weAppHalfScreenHeaderTipsListener.b();
        }
    }
}
