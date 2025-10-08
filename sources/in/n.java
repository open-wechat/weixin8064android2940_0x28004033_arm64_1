package in;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes7.dex */
public final class n implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.c0 f271174a;

    /* renamed from: b, reason: collision with root package name */
    public final h f271175b = new h();

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f271176c = oh5.h.a(k.f271168d);

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f271177d = oh5.h.a(l.f271171d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f271178e = oh5.h.a(new m(this));

    /* renamed from: f, reason: collision with root package name */
    public sx4.b f271179f;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f271174a == null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.duv, (ViewGroup) null);
            hl.c0 c0Var = new hl.c0(viewInflate);
            this.f271174a = c0Var;
            RecyclerView recyclerViewA = c0Var.a();
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(viewInflate.getContext());
            linearLayoutManager.Q(0);
            recyclerViewA.setLayoutManager(linearLayoutManager);
            recyclerViewA.N(new j(c0Var));
            recyclerViewA.setAdapter(this.f271175b);
        }
        hl.c0 c0Var2 = this.f271174a;
        kotlin.jvm.internal.o.d(c0Var2);
        View view = c0Var2.f262521a;
        kotlin.jvm.internal.o.f(view, "getInflateRootView(...)");
        return view;
    }

    @Override // yw0.n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(sx4.b bVar) {
        ConstraintLayout constraintLayout;
        TextView textView;
        TextView textView2;
        TextView textView3;
        this.f271179f = bVar;
        hl.c0 c0Var = this.f271174a;
        if (c0Var != null) {
            if (c0Var.f262525e == null) {
                c0Var.f262525e = (ConstraintLayout) c0Var.f262521a.findViewById(R.id.f40411i34);
            }
            constraintLayout = c0Var.f262525e;
        } else {
            constraintLayout = null;
        }
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(bVar != null ? bVar.f359512f : null);
            ((GradientDrawable) ((oh5.n) this.f271176c).getValue()).setColor(bVar != null ? bVar.f359513g : 0);
            ((GradientDrawable) ((oh5.n) this.f271177d).getValue()).setColor(bVar != null ? bVar.f359514h : 0);
            constraintLayout.setBackground((StateListDrawable) ((oh5.n) this.f271178e).getValue());
        }
        hl.c0 c0Var2 = this.f271174a;
        if (c0Var2 != null) {
            if (c0Var2.f262522b == null) {
                c0Var2.f262522b = (TextView) c0Var2.f262521a.findViewById(R.id.okp);
            }
            textView = c0Var2.f262522b;
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setMinWidth(bVar != null ? bVar.f359510d : 0);
            textView.setMaxWidth(bVar != null ? bVar.f359511e : Integer.MAX_VALUE);
            textView.setText(bVar != null ? bVar.f359515i : null);
            textView.setMaxLines(bVar != null ? bVar.f359516m : 0);
            textView.setVisibility(bVar != null ? bVar.f359517n : 0);
        }
        hl.c0 c0Var3 = this.f271174a;
        if (c0Var3 != null) {
            if (c0Var3.f262524d == null) {
                c0Var3.f262524d = (TextView) c0Var3.f262521a.findViewById(R.id.s99);
            }
            textView2 = c0Var3.f262524d;
        } else {
            textView2 = null;
        }
        if (textView2 != null) {
            textView2.setMinWidth(bVar != null ? bVar.f359510d : 0);
            textView2.setMaxWidth(bVar != null ? bVar.f359511e : Integer.MAX_VALUE);
            textView2.setText(bVar != null ? bVar.f359518o : null);
            textView2.setMaxLines(bVar != null ? bVar.f359519p : 0);
            textView2.setVisibility(bVar != null ? bVar.f359520q : 8);
        }
        hl.c0 c0Var4 = this.f271174a;
        RecyclerView recyclerViewA = c0Var4 != null ? c0Var4.a() : null;
        if (recyclerViewA != null) {
            recyclerViewA.setVisibility(bVar != null ? bVar.f359522s : 8);
            List list = bVar != null ? bVar.f359521r : null;
            h hVar = this.f271175b;
            hVar.f271161d = list;
            hVar.notifyDataSetChanged();
        }
        hl.c0 c0Var5 = this.f271174a;
        if (c0Var5 != null) {
            if (c0Var5.f262526f == null) {
                c0Var5.f262526f = (TextView) c0Var5.f262521a.findViewById(R.id.s9a);
            }
            textView3 = c0Var5.f262526f;
        } else {
            textView3 = null;
        }
        if (textView3 == null) {
            return;
        }
        textView3.setText(bVar != null ? bVar.f359523t : null);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271179f;
    }
}
