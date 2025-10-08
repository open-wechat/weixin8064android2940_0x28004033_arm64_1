package ao0;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import rq0.d9;
import rq0.gb;
import rq0.k9;
import rq0.l9;
import rq0.n5;
import rq0.p5;
import rq0.pb;
import rq0.u0;
import rq0.w6;
import rq0.y8;

/* loaded from: classes6.dex */
public abstract class p extends UIComponent {

    /* renamed from: d */
    public FrameLayout f8207d;

    /* renamed from: e */
    public final oh5.g f8208e;

    /* renamed from: f */
    public final oh5.g f8209f;

    /* renamed from: g */
    public final oh5.g f8210g;

    /* renamed from: h */
    public final oh5.g f8211h;

    /* renamed from: i */
    public final oh5.g f8212i;

    /* renamed from: m */
    public final oh5.g f8213m;

    /* renamed from: n */
    public final oh5.g f8214n;

    /* renamed from: o */
    public final oh5.g f8215o;

    /* renamed from: p */
    public final oh5.g f8216p;

    /* renamed from: q */
    public final oh5.g f8217q;

    /* renamed from: r */
    public final oh5.g f8218r;

    /* renamed from: s */
    public final oh5.g f8219s;

    /* renamed from: t */
    public final oh5.g f8220t;

    /* renamed from: u */
    public final oh5.g f8221u;

    /* renamed from: v */
    public final oh5.g f8222v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f8208e = oh5.h.a(new i(activity));
        this.f8209f = oh5.h.a(new n(activity));
        this.f8210g = oh5.h.a(new j(this));
        this.f8211h = oh5.h.a(new d(this));
        this.f8212i = oh5.h.a(new l(this));
        this.f8213m = oh5.h.a(new h(this));
        this.f8214n = oh5.h.a(new b(this));
        this.f8215o = oh5.h.a(new c(this));
        this.f8216p = oh5.h.a(new a(this));
        this.f8217q = oh5.h.a(new k(this));
        this.f8218r = oh5.h.a(new o(this));
        this.f8219s = oh5.h.a(new e(this));
        this.f8220t = oh5.h.a(new m(this));
        this.f8221u = oh5.h.a(new f(this));
        this.f8222v = oh5.h.a(new g(this));
    }

    public final rq0.d0 B3() {
        return (rq0.d0) ((oh5.n) this.f8216p).getValue();
    }

    public final u0 C3() {
        return (u0) ((oh5.n) this.f8214n).getValue();
    }

    public final n5 D3() {
        return (n5) ((oh5.n) this.f8211h).getValue();
    }

    public final p5 E3() {
        return (p5) ((oh5.n) this.f8219s).getValue();
    }

    public final w6 F3() {
        return (w6) ((oh5.n) this.f8222v).getValue();
    }

    public final y8 G3() {
        return (y8) ((oh5.n) this.f8208e).getValue();
    }

    public final d9 I3() {
        return (d9) ((oh5.n) this.f8210g).getValue();
    }

    public final k9 J3() {
        return (k9) ((oh5.n) this.f8217q).getValue();
    }

    public final l9 K3() {
        return (l9) ((oh5.n) this.f8212i).getValue();
    }

    public final pb L3() {
        return (pb) ((oh5.n) this.f8209f).getValue();
    }

    public final gb M3() {
        return (gb) ((oh5.n) this.f8218r).getValue();
    }

    public final c1 N3(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(modelClass);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return c1VarA;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onViewCreated(View contentView) {
        kotlin.jvm.internal.o.g(contentView, "contentView");
        View viewFindViewById = contentView.findViewById(R.id.q8n);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f8207d = (FrameLayout) viewFindViewById;
        super.onViewCreated(contentView);
    }
}
