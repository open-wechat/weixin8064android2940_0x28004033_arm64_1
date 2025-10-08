package dw1;

import android.app.Activity;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.y4;
import h21.b5;
import rd5.t0;
import s65.a1;

/* loaded from: classes7.dex */
public final class g implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f216802a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f216803b;

    public g(s sVar, b bVar) {
        this.f216802a = sVar;
        this.f216803b = bVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        if (b5Var != null) {
            ((t0) t0.f344539d).B(new f(this.f216803b, b5Var, this.f216802a));
        }
        Activity context = this.f216802a.getContext();
        TextView textView = this.f216803b.f216773d;
        boolean z16 = b5Var != null;
        kotlin.jvm.internal.o.g(context, "context");
        a1.f(new ew1.f(textView, z16 ? is4.a.d(context, R.color.Link_100) : is4.a.d(context, R.color.FG_2), null));
    }
}
