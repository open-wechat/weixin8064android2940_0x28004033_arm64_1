package dw1;

import android.app.Activity;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import h21.b5;
import s65.a1;

/* loaded from: classes3.dex */
public final class v implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f216841a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f216842b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeImageView f216843c;

    public v(a0 a0Var, TextView textView, WeImageView weImageView) {
        this.f216841a = a0Var;
        this.f216842b = textView;
        this.f216843c = weImageView;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        Activity context = this.f216841a.getContext();
        boolean z16 = b5Var != null;
        kotlin.jvm.internal.o.g(context, "context");
        a1.f(new ew1.f(this.f216842b, z16 ? is4.a.d(context, R.color.Link_100) : is4.a.d(context, R.color.FG_2), this.f216843c));
    }
}
