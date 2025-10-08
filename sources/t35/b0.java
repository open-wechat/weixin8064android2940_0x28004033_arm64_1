package t35;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.anim.content.AnimTextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import x35.f0;

/* loaded from: classes7.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f360654d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimTextView f360655e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s0 f360656f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u35.n f360657g;

    public b0(e0 e0Var, AnimTextView animTextView, s0 s0Var, u35.n nVar) {
        this.f360654d = e0Var;
        this.f360655e = animTextView;
        this.f360656f = s0Var;
        this.f360657g = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        AnimTextView animTextView;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/convert/TopMsgTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AnimTextView tvCancel = this.f360655e;
        kotlin.jvm.internal.o.f(tvCancel, "$tvCancel");
        e0 e0Var = this.f360654d;
        if (e0Var.q(tvCancel)) {
            f0 f0Var = (f0) n0.c(f0.class);
            Context context = this.f360656f.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            u35.n nVar = this.f360657g;
            f0Var.da(context, 2, nVar.f369731u, null);
            nVar.f369713e = 4;
        } else {
            if (!e0Var.q(tvCancel)) {
                String string = tvCancel.getContext().getResources().getString(R.string.jza);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                int iH = is4.a.h(tvCancel.getContext(), R.dimen.f36490c9);
                int color = tvCancel.getContext().getResources().getColor(R.color.f35552f5);
                tvCancel.tText = string;
                tvCancel.tTextColor = color;
                tvCancel.tPaddingLeft = iH;
                tvCancel.tPaddingRight = iH;
                tvCancel.tBackgroundRes = R.drawable.afm;
                tvCancel.tBackgroundShow = true;
                tvCancel.tDuration = 200L;
                tvCancel.f(true);
                tvCancel.setTag(Boolean.TRUE);
            }
            e0Var.r(tvCancel);
            WeakReference weakReference = e0.f360666h;
            if (weakReference != null && (animTextView = (AnimTextView) weakReference.get()) != null && !kotlin.jvm.internal.o.b(animTextView, tvCancel)) {
                e0Var.p(animTextView, true);
            }
            e0.f360666h = new WeakReference(tvCancel);
        }
        ie0.a.h(this, "com/tencent/mm/ui/tipsbar/convert/TopMsgTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
