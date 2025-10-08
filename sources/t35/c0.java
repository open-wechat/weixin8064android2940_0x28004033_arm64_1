package t35;

import android.content.res.Resources;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.anim.content.AnimTextView;
import java.util.ArrayList;
import nt0.s1;
import r53.i3;
import rg0.j1;
import tw4.u7;
import x35.f0;

/* loaded from: classes7.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f360658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AnimTextView f360659e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u35.n f360660f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s0 f360661g;

    public c0(e0 e0Var, AnimTextView animTextView, u35.n nVar, s0 s0Var) {
        this.f360658d = e0Var;
        this.f360659e = animTextView;
        this.f360660f = nVar;
        this.f360661g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/convert/TopMsgTipsBarConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AnimTextView tvCancel = this.f360659e;
        kotlin.jvm.internal.o.f(tvCancel, "$tvCancel");
        e0 e0Var = this.f360658d;
        if (e0Var.q(tvCancel)) {
            kotlin.jvm.internal.o.f(tvCancel, "$tvCancel");
            e0Var.p(tvCancel, true);
            ie0.a.h(this, "com/tencent/mm/ui/tipsbar/convert/TopMsgTipsBarConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        u35.n nVar = this.f360660f;
        i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2("msginfo@fakeuser", nVar.f369731u.F0().f409741f);
        boolean z16 = !s1.C(e0Var.f360667e.v(), tf1.a.a());
        if ((i8VarH2.getMsgId() == 0 || i8VarH2.getType() == 268445456) ? false : true) {
            kotlin.jvm.internal.o.d(view);
            nx4.c cVar = e0Var.f360667e;
            ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).O0(i8VarH2.V0(), i8VarH2.getMsgId(), false, true, true, is4.a.b(cVar.g(), 120), true, hy4.m.ACTION_POSITION);
            e0Var.f360669g.i0();
        } else {
            s0 s0Var = this.f360661g;
            u7.i(s0Var.itemView.getContext(), s0Var.itemView.getContext().getString(R.string.b6_), R.raw.icons_outlined_info);
        }
        if (z16) {
            f0 f0Var = (f0) n0.c(f0.class);
            String strY0 = nVar.f369731u.y0();
            kotlin.jvm.internal.o.f(strY0, "getChatRoomName(...)");
            f0Var.aa(strY0, nVar.f369731u.D0());
            nVar.f369713e = 1;
        }
        ie0.a.h(this, "com/tencent/mm/ui/tipsbar/convert/TopMsgTipsBarConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
