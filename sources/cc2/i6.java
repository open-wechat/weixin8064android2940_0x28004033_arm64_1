package cc2;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;

/* loaded from: classes.dex */
public final class i6 {

    /* renamed from: a */
    public final Context f22319a;

    /* renamed from: b */
    public final boolean f22320b;

    /* renamed from: c */
    public final oh5.g f22321c;

    /* renamed from: d */
    public final oh5.g f22322d;

    /* renamed from: e */
    public final oh5.g f22323e;

    /* renamed from: f */
    public final oh5.g f22324f;

    /* renamed from: g */
    public final View f22325g;

    /* renamed from: h */
    public final RecyclerView f22326h;

    /* renamed from: i */
    public final RecyclerView f22327i;

    /* renamed from: j */
    public final c6 f22328j;

    /* renamed from: k */
    public final c6 f22329k;

    /* renamed from: l */
    public final c6 f22330l;

    /* renamed from: m */
    public final TextView f22331m;

    /* renamed from: n */
    public final TextView f22332n;

    /* renamed from: o */
    public tw4.o4 f22333o;

    /* renamed from: p */
    public tw4.o4 f22334p;

    /* renamed from: q */
    public tw4.o4 f22335q;

    /* renamed from: r */
    public tw4.r4 f22336r;

    static {
        com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.cn);
    }

    public i6(Context context, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f22319a = context;
        this.f22320b = z16;
        this.f22321c = oh5.h.a(new e6(this));
        this.f22322d = oh5.h.a(new h6(this));
        this.f22323e = oh5.h.a(new f6(this));
        this.f22324f = oh5.h.a(new g6(this));
        View viewInflate = View.inflate(context, R.layout.am7, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f22325g = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.ejl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f22326h = recyclerView;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ejh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewFindViewById2;
        this.f22327i = recyclerView2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ejj);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = viewInflate.findViewById(R.id.ejk);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f22331m = textView;
        View viewFindViewById5 = viewInflate.findViewById(R.id.ejg);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        this.f22332n = textView2;
        View viewFindViewById6 = viewInflate.findViewById(R.id.eji);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        sj.a(textView);
        sj.a(textView2);
        sj.a((TextView) viewFindViewById6);
        c6 c6Var = new c6(this);
        this.f22328j = c6Var;
        c6 c6Var2 = new c6(this);
        this.f22329k = c6Var2;
        c6 c6Var3 = new c6(this);
        this.f22330l = c6Var3;
        b(recyclerView, c6Var);
        b(recyclerView2, c6Var2);
        b((RecyclerView) viewFindViewById3, c6Var3);
    }

    public final com.tencent.mm.plugin.finder.view.w2 a() {
        return (com.tencent.mm.plugin.finder.view.w2) ((oh5.n) this.f22321c).getValue();
    }

    public final void b(RecyclerView recyclerView, c6 c6Var) {
        recyclerView.setFocusable(false);
        recyclerView.setAdapter(c6Var);
        recyclerView.setLayoutManager(new GridLayoutManager(this.f22319a, 5));
    }

    public final void c() {
        a().h();
    }

    public final void d() {
        Dialog dialog;
        tw4.o4 o4Var = this.f22333o;
        oh5.g gVar = this.f22322d;
        if (o4Var != null) {
            o4Var.onCreateMMMenu((tw4.g4) ((oh5.n) gVar).getValue());
        }
        tw4.g4 g4Var = (tw4.g4) ((oh5.n) gVar).getValue();
        c6 c6Var = this.f22328j;
        c6Var.f22136d = g4Var;
        c6Var.notifyDataSetChanged();
        tw4.o4 o4Var2 = this.f22334p;
        oh5.g gVar2 = this.f22323e;
        if (o4Var2 != null) {
            o4Var2.onCreateMMMenu((tw4.g4) ((oh5.n) gVar2).getValue());
        }
        tw4.g4 g4Var2 = (tw4.g4) ((oh5.n) gVar2).getValue();
        c6 c6Var2 = this.f22329k;
        c6Var2.f22136d = g4Var2;
        c6Var2.notifyDataSetChanged();
        tw4.o4 o4Var3 = this.f22335q;
        oh5.g gVar3 = this.f22324f;
        if (o4Var3 != null) {
            o4Var3.onCreateMMMenu((tw4.g4) ((oh5.n) gVar3).getValue());
        }
        tw4.g4 g4Var3 = (tw4.g4) ((oh5.n) gVar3).getValue();
        c6 c6Var3 = this.f22330l;
        c6Var3.f22136d = g4Var3;
        c6Var3.notifyDataSetChanged();
        a().i();
        md2.k4 k4Var = md2.k4.f304092a;
        Context context = this.f22319a;
        if (!k4Var.Z1(context) || (dialog = a().f125214d) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.view.q7.a(dialog, context);
    }
}
