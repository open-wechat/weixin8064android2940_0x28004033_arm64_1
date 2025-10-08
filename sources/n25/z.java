package n25;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public final class z implements yw0.n {

    /* renamed from: a */
    public hl.p0 f308537a;

    /* renamed from: b */
    public by4.a f308538b;

    @Override // yw0.n
    public View a(Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        hl.p0 p0Var = this.f308537a;
        View view = p0Var != null ? p0Var.f262847a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8x, (ViewGroup) null);
        this.f308537a = new hl.p0(viewInflate);
        c(null, this.f308538b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) throws Resources.NotFoundException {
        by4.a aVar = (by4.a) pVar;
        by4.a aVar2 = this.f308538b;
        this.f308538b = aVar;
        c(aVar2, aVar);
    }

    public final void c(by4.a aVar, by4.a aVar2) throws Resources.NotFoundException {
        String iconUrl;
        String string;
        en4.c cVar;
        en4.d dVarK;
        en4.c cVar2;
        en4.d dVarK2;
        en4.c cVar3;
        en4.d dVarK3;
        en4.c cVar4;
        en4.d dVarK4;
        hl.p0 p0Var = this.f308537a;
        String strK = null;
        qn4.c cVarK = aVar2 != null ? aVar2.k() : null;
        if (aVar2 == null || p0Var == null || cVarK == null) {
            return;
        }
        View view = p0Var.f262847a;
        Context context = view.getContext();
        if (p0Var.f262850d == null) {
            p0Var.f262850d = (ImageView) view.findViewById(R.id.bk2);
        }
        ImageView imageView = p0Var.f262850d;
        kotlin.jvm.internal.o.f(imageView, "getChattingAvatarIvCard(...)");
        bn4.b bVarM = cVarK.m();
        if (bVarM == null || (cVar4 = (en4.c) bVarM.getCustom(bVarM.f17155e + 39)) == null || (dVarK4 = cVar4.k()) == null || (iconUrl = dVarK4.getIconUrl()) == null) {
            iconUrl = "";
        }
        aw2.v vVar = new aw2.v();
        boolean z16 = true;
        vVar.f10142a = true;
        vVar.f10143b = true;
        vVar.f10148g = 0.1f;
        aw2.y.a().e(imageView, iconUrl, vVar.a(), null);
        if (p0Var.f262848b == null) {
            p0Var.f262848b = (MMTextView) view.findViewById(R.id.bpv);
        }
        MMTextView mMTextView = p0Var.f262848b;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        bn4.b bVarM2 = cVarK.m();
        String strO = (bVarM2 == null || (cVar3 = (en4.c) bVarM2.getCustom(bVarM2.f17155e + 39)) == null || (dVarK3 = cVar3.k()) == null) ? null : dVarK3.o();
        ((w90.e) xVar).getClass();
        mMTextView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strO));
        bn4.b bVarM3 = cVarK.m();
        if (bVarM3 != null && (cVar2 = (en4.c) bVarM3.getCustom(bVarM3.f17155e + 39)) != null && (dVarK2 = cVar2.k()) != null) {
            strK = dVarK2.k();
        }
        if (strK != null && strK.length() != 0) {
            z16 = false;
        }
        if (z16) {
            p0Var.a().setVisibility(8);
        } else {
            p0Var.a().setVisibility(0);
            MMTextView mMTextViewA = p0Var.a();
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            mMTextViewA.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strK));
        }
        bn4.b bVarM4 = cVarK.m();
        if (bVarM4 == null || (cVar = (en4.c) bVarM4.getCustom(bVarM4.f17155e + 39)) == null || (dVarK = cVar.k()) == null || (string = dVarK.p()) == null) {
            string = context.getResources().getString(R.string.fo1);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        if (p0Var.f262849c == null) {
            p0Var.f262849c = (MMTextView) view.findViewById(R.id.br9);
        }
        MMTextView mMTextView2 = p0Var.f262849c;
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        mMTextView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
        sn0.f0 f0Var = sn0.g0.U0;
        int i16 = aVar2.f25376d;
        f0Var.n(aVar2.getString(i16 + 1), aVar2.getLong(i16 + 0));
        view.setOnClickListener(new y(cVarK, context));
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308538b;
    }
}
