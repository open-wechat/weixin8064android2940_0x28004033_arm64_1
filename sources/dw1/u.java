package dw1;

import android.app.Activity;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import h21.b5;
import rd5.t0;
import s65.a1;

/* loaded from: classes3.dex */
public final class u implements y4 {

    /* renamed from: a */
    public final /* synthetic */ a0 f216838a;

    /* renamed from: b */
    public final /* synthetic */ TextView f216839b;

    /* renamed from: c */
    public final /* synthetic */ WeImageView f216840c;

    public u(a0 a0Var, TextView textView, WeImageView weImageView) {
        this.f216838a = a0Var;
        this.f216839b = textView;
        this.f216840c = weImageView;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        if (b5Var != null) {
            ((t0) t0.f344539d).B(new t(this.f216839b, b5Var, this.f216840c, this.f216838a));
        }
        Activity context = this.f216838a.getContext();
        TextView textView = this.f216839b;
        boolean z16 = b5Var != null;
        kotlin.jvm.internal.o.g(context, "context");
        a1.f(new ew1.f(textView, z16 ? is4.a.d(context, R.color.Link_100) : is4.a.d(context, R.color.FG_2), null));
    }
}
