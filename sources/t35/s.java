package t35;

import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.util.ArrayList;
import r53.i3;
import rg0.j1;
import tw4.u7;

/* loaded from: classes7.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u35.h f360710d;

    /* renamed from: e */
    public final /* synthetic */ u f360711e;

    /* renamed from: f */
    public final /* synthetic */ s0 f360712f;

    public s(u35.h hVar, u uVar, s0 s0Var) {
        this.f360710d = hVar;
        this.f360711e = uVar;
        this.f360712f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/convert/PayPluginTopMsgTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u35.h hVar = this.f360710d;
        String msg_svrId = hVar.f369721u.f399372d;
        kotlin.jvm.internal.o.f(msg_svrId, "msg_svrId");
        long j16 = Long.parseLong(msg_svrId);
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        u uVar = this.f360711e;
        i8 i8VarH2 = k8VarKa.H2(uVar.f360715e.v(), j16);
        if ((i8VarH2.getMsgId() == 0 || i8VarH2.getType() == 268445456) ? false : true) {
            kotlin.jvm.internal.o.d(view);
            uVar.getClass();
            g0.INSTANCE.c(27193, 1, 2);
            nx4.c cVar = uVar.f360715e;
            ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).O0(i8VarH2.V0(), i8VarH2.getMsgId(), false, true, true, is4.a.b(cVar.g(), 120), true, hy4.m.ACTION_POSITION);
            uVar.f360717g.i0();
        } else {
            s0 s0Var = this.f360712f;
            u7.i(s0Var.itemView.getContext(), s0Var.itemView.getContext().getString(R.string.b6_), R.raw.icons_outlined_info);
        }
        ((d73.g) ((mq4.r) n0.c(mq4.r.class))).ga(uVar.f360715e.v(), hVar.f369721u);
        hVar.f369713e = 1;
        ie0.a.h(this, "com/tencent/mm/ui/tipsbar/convert/PayPluginTopMsgTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
