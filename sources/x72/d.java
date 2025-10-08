package x72;

import android.view.ViewGroup;
import android.widget.TextView;
import oh5.f0;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f421195d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar) {
        super(0);
        this.f421195d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        h hVar = this.f421195d;
        int i16 = hVar.f421209p;
        if (i16 > 0) {
            boolean z16 = i16 >= 3600;
            TextView textView = hVar.f421211r;
            if (textView != null) {
                textView.setText(xi0.l.a(xi0.m.f423963a, i16, ":", z16, false, false, 24, null));
            }
            hVar.f421209p--;
        } else {
            hVar.f421210q.d();
            ViewGroup viewGroup = hVar.f421207n;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
        return f0.f319900a;
    }
}
