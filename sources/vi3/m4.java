package vi3;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class m4 implements ki3.r2 {

    /* renamed from: d, reason: collision with root package name */
    public final li3.a f382626d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewGroup f382627e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f382628f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f382629g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f382630h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f382631i;

    /* renamed from: m, reason: collision with root package name */
    public final Drawable f382632m;

    /* renamed from: n, reason: collision with root package name */
    public final Drawable f382633n;

    /* renamed from: o, reason: collision with root package name */
    public final dj3.d f382634o;

    /* renamed from: p, reason: collision with root package name */
    public float f382635p;

    /* renamed from: q, reason: collision with root package name */
    public int f382636q;

    public m4(li3.a kitContext, ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f382626d = kitContext;
        this.f382627e = parent;
        this.f382628f = oh5.h.a(new z3(this));
        this.f382629g = oh5.h.a(new a4(this));
        this.f382630h = oh5.h.a(new b4(this));
        this.f382631i = oh5.h.a(new c4(this));
        this.f382632m = is4.a.i(parent.getContext(), R.drawable.f37889kd);
        this.f382633n = is4.a.i(parent.getContext(), R.drawable.f37890ke);
        this.f382634o = new dj3.d();
        zi3.h hVar = zi3.h.f445070e;
        this.f382636q = 0;
    }

    public final View a() {
        Object value = ((oh5.n) this.f382628f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final WeImageView b() {
        Object value = ((oh5.n) this.f382629g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WeImageView) value;
    }

    public final View c() {
        Object value = ((oh5.n) this.f382630h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        h4 h4Var = new h4(this);
        li3.a aVar = this.f382626d;
        aVar.D3(12, h4Var);
        aVar.D3(10, new j4(this));
        aVar.E3(new l4(this));
        a().setOnClickListener(d4.f382506d);
        c().setBackground(this.f382633n);
        b().s(R.raw.icons_menu_filter, R.color.f35611gt);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f382627e.getContext());
        linearLayoutManager.Q(0);
        oh5.g gVar = this.f382631i;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((RecyclerView) value).setLayoutManager(linearLayoutManager);
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        dj3.d dVar = this.f382634o;
        ((RecyclerView) value2).setAdapter(dVar);
        Object value3 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value3, "getValue(...)");
        ((RecyclerView) value3).N(new ej3.a(dVar.getItemCount()));
        dVar.f211942f = new e4(this);
        c().setOnClickListener(new g4(this));
    }
}
