package oz2;

import android.content.Context;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class s4 implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u4 f323437a;

    public s4(u4 u4Var) {
        this.f323437a = u4Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c0m, viewGroup, false);
        u4 u4Var = this.f323437a;
        n4 n4Var = u4Var.E;
        kotlin.jvm.internal.o.e(n4Var, "null cannot be cast to non-null type com.tencent.mm.plugin.label.ui.HeaderLabelDataItem.HeaderLabelViewHolder");
        kotlin.jvm.internal.o.d(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.d98);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        n4Var.f323379a = (MMEditText) viewFindViewById;
        u4Var.G = Integer.valueOf(is4.a.h(n4Var.a().getContext(), R.dimen.f36665h2));
        View viewFindViewById2 = viewInflate.findViewById(R.id.f40661ct2);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        n4Var.f323380b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.dhb);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        n4Var.f323381c = (TextView) viewFindViewById3;
        n4Var.a();
        u4 u4Var2 = n4Var.f323382d;
        u4Var2.getClass();
        n4Var.a().setFilters(new InputFilter[]{new m4(n4Var)});
        n4Var.a().requestFocus();
        n4Var.a().addTextChangedListener(new o4(u4Var, n4Var));
        new q3().postDelayed(new p4(n4Var), 0L);
        ImageView imageView = n4Var.f323380b;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("mDeleteBtn");
            throw null;
        }
        imageView.setOnClickListener(new q4(n4Var, u4Var));
        n4Var.b();
        n4Var.b().setOnTouchListener(new r4(n4Var));
        String text = u4Var.B;
        kotlin.jvm.internal.o.g(text, "text");
        n4Var.a();
        if (!x8.K0(text)) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = n4Var.a().getContext();
            Integer num = u4Var2.G;
            kotlin.jvm.internal.o.d(num);
            n4Var.a().setText(((w90.e) xVar).Ia(context2, text, num.intValue()));
        }
        n4Var.a().setHint(n4Var.a().getContext().getString(R.string.g8z));
        viewInflate.setTag(n4Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b bVar, com.tencent.mm.ui.contact.item.d dVar, boolean z16, boolean z17) {
    }
}
