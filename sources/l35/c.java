package l35;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;
import yw0.n;
import yw0.p;

/* loaded from: classes.dex */
public final class c implements n {

    /* renamed from: a, reason: collision with root package name */
    public View f295631a;

    /* renamed from: b, reason: collision with root package name */
    public m35.a f295632b;

    @Override // yw0.n
    public View a(Context context) {
        o.g(context, "context");
        if (this.f295631a == null) {
            this.f295631a = LayoutInflater.from(context).inflate(R.layout.f45166dp2, (ViewGroup) null);
            c(null, this.f295632b);
        }
        View view = this.f295631a;
        o.d(view);
        return view;
    }

    @Override // yw0.n
    public void b(p pVar) {
        m35.a aVar = (m35.a) pVar;
        m35.a aVar2 = this.f295632b;
        this.f295632b = aVar;
        c(aVar2, aVar);
    }

    public final void c(m35.a aVar, m35.a aVar2) {
        View view;
        if (aVar2 == null || (view = this.f295631a) == null) {
            return;
        }
        Button button = (Button) view.findViewById(R.id.oom);
        if (button != null) {
            button.setText(aVar2.f302198d);
            button.setOnClickListener(new a(aVar2));
        }
        Button button2 = (Button) view.findViewById(R.id.q0d);
        if (button2 != null) {
            button2.setText(aVar2.f302200f);
            button2.setOnClickListener(new b(aVar2));
        }
    }

    @Override // yw0.n
    public p getViewModel() {
        return this.f295632b;
    }
}
