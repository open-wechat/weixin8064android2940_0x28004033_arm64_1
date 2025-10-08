package cl1;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import tw4.o4;
import yt.n2;

/* loaded from: classes6.dex */
public final class m implements n2 {

    /* renamed from: a */
    public final Context f24632a;

    /* renamed from: b */
    public final oh5.g f24633b;

    /* renamed from: c */
    public final oh5.g f24634c;

    /* renamed from: d */
    public final oh5.g f24635d;

    /* renamed from: e */
    public final oh5.g f24636e;

    /* renamed from: f */
    public final oh5.g f24637f;

    /* renamed from: g */
    public final oh5.g f24638g;

    /* renamed from: h */
    public final View f24639h;

    /* renamed from: i */
    public final NestedScrollView f24640i;

    /* renamed from: j */
    public final RecyclerView f24641j;

    /* renamed from: k */
    public final RecyclerView f24642k;

    /* renamed from: l */
    public final RecyclerView f24643l;

    /* renamed from: m */
    public final c f24644m;

    /* renamed from: n */
    public final c f24645n;

    /* renamed from: o */
    public final c f24646o;

    /* renamed from: p */
    public final TextView f24647p;

    /* renamed from: q */
    public final TextView f24648q;

    /* renamed from: r */
    public final TextView f24649r;

    /* renamed from: s */
    public final a f24650s;

    /* renamed from: t */
    public final a f24651t;

    /* renamed from: u */
    public final a f24652u;

    /* renamed from: v */
    public o4 f24653v;

    /* renamed from: w */
    public o4 f24654w;

    /* renamed from: x */
    public o4 f24655x;

    public m(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f24632a = context;
        this.f24633b = oh5.h.a(new h(this));
        this.f24634c = oh5.h.a(new d(this));
        this.f24635d = oh5.h.a(new f(this));
        this.f24636e = oh5.h.a(new l(this));
        this.f24637f = oh5.h.a(new g(this));
        this.f24638g = oh5.h.a(new j(this));
        this.f24650s = new a(this);
        this.f24651t = new a(this);
        this.f24652u = new a(this);
        View viewInflate = View.inflate(context, R.layout.dyc, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f24639h = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.sfo);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f24640i = (NestedScrollView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.sfu);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.f24641j = recyclerView;
        View viewFindViewById3 = viewInflate.findViewById(R.id.sfq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewFindViewById3;
        this.f24642k = recyclerView2;
        View viewFindViewById4 = viewInflate.findViewById(R.id.sfs);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        RecyclerView recyclerView3 = (RecyclerView) viewFindViewById4;
        this.f24643l = recyclerView3;
        View viewFindViewById5 = viewInflate.findViewById(R.id.sft);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById5;
        this.f24647p = textView;
        View viewFindViewById6 = viewInflate.findViewById(R.id.sfp);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById6;
        this.f24648q = textView2;
        View viewFindViewById7 = viewInflate.findViewById(R.id.sfr);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById7;
        this.f24649r = textView3;
        sj.a(textView);
        sj.a(textView2);
        sj.a(textView3);
        textView.setText("");
        textView.setVisibility(8);
        recyclerView.setVisibility(8);
        textView2.setText("");
        textView2.setVisibility(8);
        recyclerView2.setVisibility(8);
        textView3.setText("");
        textView3.setVisibility(8);
        recyclerView3.setVisibility(8);
        c cVar = new c(this);
        this.f24644m = cVar;
        c cVar2 = new c(this);
        this.f24645n = cVar2;
        c cVar3 = new c(this);
        this.f24646o = cVar3;
        b(recyclerView, cVar);
        b(recyclerView2, cVar2);
        b(recyclerView3, cVar3);
    }

    public final int a() {
        return ((Number) this.f24633b.getValue()).intValue();
    }

    public final void b(RecyclerView recyclerView, c cVar) {
        recyclerView.setFocusable(false);
        recyclerView.setAdapter(cVar);
        oh5.g gVar = this.f24634c;
        int iIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue();
        Context context = this.f24632a;
        recyclerView.setLayoutManager(new GridLayoutManager(context, iIntValue));
        recyclerView.setNestedScrollingEnabled(true);
        int iA = a();
        int dimension = (int) context.getResources().getDimension(R.dimen.dn);
        int dimension2 = (int) context.getResources().getDimension(R.dimen.dv);
        int iIntValue2 = ((Number) ((oh5.n) gVar).getValue()).intValue();
        recyclerView.setPadding(0, recyclerView.getPaddingTop(), 0, recyclerView.getPaddingBottom());
        recyclerView.setClipToPadding(false);
        recyclerView.N(new dl1.a(iIntValue2, iA, dimension, dimension2));
    }
}
