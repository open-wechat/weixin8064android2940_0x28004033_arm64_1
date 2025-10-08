package ji4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class i extends ci4.e implements rh4.a {

    /* renamed from: g, reason: collision with root package name */
    public boolean f280274g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f280275h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f280276i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(mh4.l0 config) {
        super(config);
        kotlin.jvm.internal.o.g(config, "config");
        this.f280274g = true;
        this.f280275h = oh5.h.a(new h(this, config));
        this.f280276i = oh5.h.a(g.f280269d);
    }

    @Override // ci4.e
    public ci4.h a() {
        return f();
    }

    @Override // ci4.e
    public int b() {
        return R.layout.e7q;
    }

    @Override // ci4.e
    public void d() {
        f().h();
    }

    @Override // ci4.e
    public void e(RecyclerView recyclerView, ViewGroup teachContainer) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(teachContainer, "teachContainer");
        super.e(recyclerView, teachContainer);
        View viewFindViewById = teachContainer.findViewById(R.id.t77);
        ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        TextView textView = viewGroup != null ? (TextView) viewGroup.findViewById(R.id.f41565t74) : null;
        TextView textView2 = textView instanceof TextView ? textView : null;
        if (textView2 != null) {
            textView2.setOnClickListener(new e(this));
        }
        f().d().w();
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new f(recyclerView, this, viewGroup));
    }

    public final o0 f() {
        return (o0) ((oh5.n) this.f280275h).getValue();
    }
}
