package n25;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public final class c implements yw0.n {

    /* renamed from: a */
    public hl.q0 f308427a;

    /* renamed from: b */
    public ty4.a f308428b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.q0 q0Var = this.f308427a;
        View viewInflate = q0Var != null ? q0Var.f262869a : null;
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.e8y, (ViewGroup) null);
            this.f308427a = new hl.q0(viewInflate);
            c(null, this.f308428b);
        }
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        viewInflate.setScaleX(0.7f);
        viewInflate.setScaleY(0.7f);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ty4.a aVar = (ty4.a) pVar;
        ty4.a aVar2 = this.f308428b;
        this.f308428b = aVar;
        c(aVar2, aVar);
    }

    public final void c(ty4.a aVar, ty4.a aVar2) {
        String strK;
        hl.q0 q0Var = this.f308427a;
        bn4.b bVarK = aVar2 != null ? aVar2.k() : null;
        if (aVar2 == null || q0Var == null || bVarK == null) {
            return;
        }
        View view = q0Var.f262869a;
        Context context = view.getContext();
        if (q0Var.f262872d == null) {
            q0Var.f262872d = (ImageView) view.findViewById(R.id.bk2);
        }
        int iH = is4.a.h(context, R.dimen.db);
        pe0.k kVar = new pe0.k(iH, iH);
        kVar.f326714d = 0.1f;
        int i16 = bVarK.f17155e;
        String string = bVarK.getString(i16 + 14);
        pe0.n0 n0Var = (pe0.n0) bv4.n0.c(pe0.n0.class);
        if (q0Var.f262872d == null) {
            q0Var.f262872d = (ImageView) view.findViewById(R.id.bk2);
        }
        ImageView imageView = q0Var.f262872d;
        kotlin.jvm.internal.o.f(imageView, "getChattingAvatarIvCard(...)");
        String str = "";
        if (string == null) {
            string = "";
        }
        ((qy2.g) n0Var).aa(imageView, string, kVar);
        if (q0Var.f262870b == null) {
            q0Var.f262870b = (MMTextView) view.findViewById(R.id.bpv);
        }
        q0Var.f262870b.setText(bVarK.getString(bVarK.f437858d + 3));
        if (q0Var.f262873e == null) {
            q0Var.f262873e = (MMTextView) view.findViewById(R.id.brd);
        }
        MMTextView mMTextView = q0Var.f262873e;
        ym4.k kVar2 = (ym4.k) bVarK.getCustom(i16 + 40);
        if (kVar2 != null && (strK = kVar2.k()) != null) {
            str = strK;
        }
        mMTextView.setText(str);
        if (q0Var.f262871c == null) {
            q0Var.f262871c = (MMTextView) view.findViewById(R.id.br9);
        }
        q0Var.f262871c.setText(context.getString(R.string.b3b));
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308428b;
    }
}
