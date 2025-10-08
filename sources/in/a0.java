package in;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.tools.l2;
import java.util.Objects;
import ur.u0;
import vr.a2;

/* loaded from: classes7.dex */
public final class a0 implements yw0.n {

    /* renamed from: a */
    public hl.m0 f271126a;

    /* renamed from: b */
    public uy4.b f271127b;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.m0 m0Var = this.f271126a;
        View view = m0Var != null ? m0Var.f262791a : null;
        if (view != null) {
            return view;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e8u, (ViewGroup) null);
        this.f271126a = new hl.m0(viewInflate);
        c(null, this.f271127b);
        return viewInflate;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        uy4.b bVar = (uy4.b) pVar;
        uy4.b bVar2 = this.f271127b;
        this.f271127b = bVar;
        c(bVar2, bVar);
    }

    public final void c(uy4.b bVar, uy4.b bVar2) {
        boolean z16;
        int i16;
        hl.m0 m0Var = this.f271126a;
        if (bVar2 == null || m0Var == null) {
            return;
        }
        if (m2.k()) {
            Objects.toString(bVar2.f376939f);
            Objects.toString(bVar2.f376944n);
        }
        m0Var.a().setText(bVar2.f376939f);
        m0Var.a().setTag(bVar2.f376940g);
        Integer num = bVar2.f376941h;
        if (num != null) {
            m0Var.a().setTextColor(num.intValue());
        }
        Integer num2 = bVar2.f376942i;
        View view = m0Var.f262791a;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (m0Var.f262793c == null) {
                m0Var.f262793c = (RelativeLayout) view.findViewById(R.id.lgy);
            }
            m0Var.f262793c.setBackgroundResource(iIntValue);
        }
        if (bVar2.f376943m) {
            m0Var.a().setVisibility(0);
            m0Var.e().setVisibility(0);
            m0Var.e().setOnLongClickListener(bVar2.f376945o);
            if (bVar2.f376947q != -1) {
                m0Var.b().setOnClickListener(bVar2.f376946p);
                m0Var.e().setOnClickListener(new z(m0Var));
            } else {
                m0Var.e().setOnClickListener(bVar2.f376946p);
            }
            z16 = true;
        } else {
            CharSequence charSequence = bVar2.f376944n;
            if (charSequence == null || wk5.n0.K(charSequence)) {
                m0Var.a().setVisibility(8);
                z16 = false;
            } else {
                z16 = true;
            }
            m0Var.e().setVisibility(8);
        }
        if (m0Var.f262796f == null) {
            m0Var.f262796f = (LinearLayout) view.findViewById(R.id.che);
        }
        m0Var.f262796f.setVisibility(z16 ? 0 : 8);
        if (bVar2.f376947q == -1) {
            Context context = view.getContext();
            m0Var.a().setMaxWidth((int) (lk.a(context, 259) / is4.a.q(a3.f181960a)));
            ViewGroup.LayoutParams layoutParams = m0Var.a().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.rightMargin = lk.e(context, R.dimen.dv);
            layoutParams2.topMargin = lk.e(context, R.dimen.bi);
            layoutParams2.removeRule(10);
            layoutParams2.addRule(15);
            m0Var.a().setGravity(19);
            m0Var.a().setLayoutParams(layoutParams2);
            m0Var.b().setVisibility(8);
            m0Var.c().setVisibility(8);
            m0Var.d().setVisibility(8);
            return;
        }
        Context context2 = view.getContext();
        m0Var.c().setVisibility(0);
        a2 a2Var = (a2) bv4.n0.c(a2.class);
        kotlin.jvm.internal.o.d(context2);
        ((u0) a2Var).getClass();
        d05.z zVar = d05.z.f207384a;
        boolean z17 = context2 instanceof AppCompatActivity;
        if (!z17) {
            throw new IllegalStateException("Check failed.".toString());
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context2;
        ((dw4.j0) zVar.a(appCompatActivity).a(dw4.j0.class)).setValue("quote_img", "");
        if (!z17) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((dw4.u) zVar.a(appCompatActivity).a(dw4.u.class)).setValue("quote_img", "");
        m0Var.a().setMaxWidth((int) (lk.a(context2, 222) / is4.a.q(a3.f181960a)));
        ViewGroup.LayoutParams layoutParams3 = m0Var.a().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        layoutParams4.removeRule(15);
        layoutParams4.addRule(10);
        layoutParams4.topMargin = lk.e(context2, R.dimen.dv);
        layoutParams4.rightMargin = 0;
        m0Var.a().setGravity(48);
        m0Var.a().setIncludeFontPadding(false);
        m0Var.a().setLayoutParams(layoutParams4);
        m0Var.b().setVisibility(0);
        if (bVar2.f376947q == 2) {
            m0Var.d().setVisibility(0);
            i16 = 8;
        } else {
            i16 = 8;
            m0Var.d().setVisibility(8);
        }
        if (bVar2.f376947q == 11) {
            m0Var.c().setVisibility(i16);
        } else {
            m0Var.c().setVisibility(0);
        }
        m0Var.c().setImageBitmap(null);
        l73.m mVar = new l73.m();
        mVar.f296434a = m0Var.c();
        mVar.f296435b = m0Var.d();
        l2 l2Var = new l2(mVar);
        Object obj = bVar2.f376938e;
        if (l73.i.q(context2, null, l2Var, obj instanceof i8 ? (i8) obj : null, true)) {
            return;
        }
        m0Var.c().setImageResource(R.raw.icons_filled_pic_error1);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271127b;
    }
}
