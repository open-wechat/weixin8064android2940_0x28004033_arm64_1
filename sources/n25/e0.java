package n25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class e0 implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.l0 f308439a;

    /* renamed from: b, reason: collision with root package name */
    public ky4.b f308440b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.l0 l0Var = this.f308439a;
        View view = l0Var != null ? l0Var.f262764a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8t, (ViewGroup) null);
        this.f308439a = new hl.l0(viewInflate);
        c(null, this.f308440b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ky4.b bVar = (ky4.b) pVar;
        ky4.b bVar2 = this.f308440b;
        this.f308440b = bVar;
        c(bVar2, bVar);
    }

    public final void c(ky4.b bVar, ky4.b bVar2) {
        hl.l0 l0Var = this.f308439a;
        if (bVar2 == null || l0Var == null) {
            return;
        }
        TextView textView = l0Var.f262767d;
        View view = l0Var.f262764a;
        if (textView == null) {
            l0Var.f262767d = (TextView) view.findViewById(R.id.f40569ci2);
        }
        l0Var.f262767d.setText(bVar2.k());
        boolean z16 = false;
        if (!e45.x.a(bVar2)) {
            LinkedList linkedListM = bVar2.m();
            if (!(linkedListM == null || linkedListM.isEmpty())) {
                z16 = true;
            }
        }
        if (z16) {
            if (l0Var.f262766c == null) {
                l0Var.f262766c = (LinearLayout) view.findViewById(R.id.che);
            }
            l0Var.f262766c.setOnClickListener(new d0(bVar2));
        } else {
            if (l0Var.f262765b == null) {
                l0Var.f262765b = (TextView) view.findViewById(R.id.cwk);
            }
            l0Var.f262765b.setVisibility(8);
        }
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308440b;
    }
}
