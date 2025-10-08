package ci4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import mh4.l0;

/* loaded from: classes9.dex */
public abstract class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f23915a;

    /* renamed from: b, reason: collision with root package name */
    public gi4.e f23916b;

    /* renamed from: c, reason: collision with root package name */
    public ViewGroup f23917c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f23918d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f23919e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f23920f;

    public e(l0 config) {
        kotlin.jvm.internal.o.g(config, "config");
        this.f23915a = config;
        this.f23918d = oh5.h.a(new d(this));
        this.f23919e = oh5.h.a(new a(this));
        this.f23920f = oh5.h.a(new b(this));
    }

    public abstract h a();

    public int b() {
        return R.layout.f45183e84;
    }

    public final void c() {
        l0 l0Var = this.f23915a;
        View viewFindViewById = l0Var.getActivity().findViewById(l0Var.i());
        ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        if (viewGroup == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(l0Var.getActivity()).inflate(b(), (ViewGroup) null);
        ViewGroup viewGroup2 = viewInflate instanceof ViewGroup ? (ViewGroup) viewInflate : null;
        if (viewGroup2 == null) {
            return;
        }
        this.f23917c = viewGroup2;
        RecyclerView recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.t7a);
        recyclerView.setBackground(null);
        e(recyclerView, viewGroup2);
        viewGroup.addView(viewGroup2);
        d();
    }

    public abstract void d();

    public void e(RecyclerView recyclerView, ViewGroup teachContainer) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(teachContainer, "teachContainer");
        recyclerView.setOnTouchListener(new c(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f23915a.getActivity()));
        recyclerView.setAdapter((p) ((oh5.n) this.f23919e).getValue());
        recyclerView.setItemAnimator(null);
        this.f23916b = new gi4.e(recyclerView, new gi4.a((k) ((oh5.n) this.f23920f).getValue()));
    }
}
