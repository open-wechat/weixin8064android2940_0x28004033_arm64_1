package jq0;

import android.widget.TextView;
import com.tencent.mm.ui.wj;

/* loaded from: classes6.dex */
public final class l implements r {

    /* renamed from: a */
    public final /* synthetic */ n f282070a;

    public l(n nVar) {
        this.f282070a = nVar;
    }

    public void a() {
        this.f282070a.f282072a.invalidate();
    }

    public void b(Integer num) {
        n nVar = this.f282070a;
        wj.e(nVar.f282073b, num != null ? num.intValue() - nVar.f282073b.getHeight() : (int) nVar.f282075d);
        TextView textView = nVar.f282073b;
        textView.setLayoutParams(textView.getLayoutParams());
    }

    public void c(String text, boolean z16) {
        kotlin.jvm.internal.o.g(text, "text");
        n nVar = this.f282070a;
        nVar.f282073b.setVisibility(z16 ? 0 : 8);
        nVar.f282073b.setText(text);
    }
}
