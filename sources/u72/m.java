package u72;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.LinkedList;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a */
    public final Context f370743a;

    /* renamed from: b */
    public final LinkedList f370744b;

    /* renamed from: c */
    public String f370745c;

    /* renamed from: d */
    public String f370746d;

    /* renamed from: e */
    public di5.l f370747e;

    /* renamed from: f */
    public di5.l f370748f;

    /* renamed from: g */
    public di5.l f370749g;

    /* renamed from: h */
    public i1 f370750h;

    /* renamed from: i */
    public final oh5.g f370751i;

    public m(Context context) {
        o.g(context, "context");
        this.f370743a = context;
        this.f370744b = new LinkedList();
        this.f370745c = "";
        this.f370746d = "";
        this.f370751i = oh5.h.a(new g(this));
    }

    public final e a() {
        return (e) ((n) this.f370751i).getValue();
    }

    public final void b(LinkedList list) {
        o.g(list, "list");
        LinkedList linkedList = this.f370744b;
        linkedList.clear();
        linkedList.addAll(list);
        e eVarA = a();
        eVarA.getClass();
        eVarA.f370725d = new LinkedList(linkedList);
        eVarA.f370726e.clear();
        eVarA.notifyDataSetChanged();
    }

    public final void c() {
        if (this.f370750h != null) {
            e eVarA = a();
            LinkedList optionList = this.f370744b;
            eVarA.getClass();
            o.g(optionList, "optionList");
            eVarA.f370725d = new LinkedList(optionList);
            eVarA.f370726e.clear();
            eVarA.notifyDataSetChanged();
            i1 i1Var = this.f370750h;
            if (i1Var != null) {
                i1Var.u();
                return;
            }
            return;
        }
        Context context = this.f370743a;
        this.f370750h = new i1(context, 1, false);
        View viewInflate = View.inflate(context, R.layout.dgz, null);
        o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.RoundedCornerFrameLayout");
        RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) viewInflate;
        roundedCornerFrameLayout.b(lk.a(context, 12), lk.a(context, 12), 0.0f, 0.0f);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) roundedCornerFrameLayout.findViewById(R.id.qd2);
        wxRecyclerView.setLayoutManager(new FinderLinearLayoutManager(context));
        wxRecyclerView.setAdapter(a());
        TextView textView = (TextView) roundedCornerFrameLayout.findViewById(R.id.qd3);
        o.d(textView);
        sj.a(textView);
        textView.setText(this.f370745c);
        TextView textView2 = (TextView) roundedCornerFrameLayout.findViewById(R.id.qcy);
        View viewFindViewById = roundedCornerFrameLayout.findViewById(R.id.qcx);
        o.d(textView2);
        sj.a(textView2);
        textView2.setText(this.f370746d);
        a().f370729h = new h(textView2);
        c0 c0Var = new c0();
        textView2.setOnClickListener(new i(c0Var, this));
        viewFindViewById.setOnClickListener(new j(this));
        i1 i1Var2 = this.f370750h;
        if (i1Var2 != null) {
            i1Var2.f198453d = new k(this, c0Var);
        }
        if (i1Var2 != null) {
            i1Var2.f198461i = new l(this, roundedCornerFrameLayout);
        }
        if (i1Var2 != null) {
            i1Var2.e(true);
        }
        i1 i1Var3 = this.f370750h;
        if (i1Var3 != null) {
            i1Var3.u();
        }
    }
}
