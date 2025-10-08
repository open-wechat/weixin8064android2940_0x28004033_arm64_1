package dw1;

import android.app.Activity;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.y4;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import h21.b5;
import s65.a1;

/* loaded from: classes7.dex */
public final class h implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f216804a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f216805b;

    public h(s sVar, b bVar) {
        this.f216804a = sVar;
        this.f216805b = bVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        Activity context = this.f216804a.getContext();
        b bVar = this.f216805b;
        TextView textView = bVar.f216773d;
        WeImageView weImageView = bVar.f216772c;
        boolean z16 = b5Var != null;
        kotlin.jvm.internal.o.g(context, "context");
        a1.f(new ew1.f(textView, z16 ? is4.a.d(context, R.color.Link_100) : is4.a.d(context, R.color.FG_2), weImageView));
    }
}
