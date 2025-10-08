package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class yr implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f193153d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.q f193154e;

    /* renamed from: f */
    public final /* synthetic */ zr f193155f;

    public yr(zr zrVar, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.ui.chatting.adapter.q qVar) {
        this.f193155f = zrVar;
        this.f193153d = i8Var;
        this.f193154e = qVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindRemind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.storage.i8 i8Var = this.f193153d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.I0())) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindRemind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.ui.chatting.w0 w0VarL0 = ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) this.f193155f.f193223s.f315255c.a(hx4.e2.class))).l0();
        int adapterPosition = this.f193154e.getAdapterPosition();
        if (i8Var == null) {
            w0VarL0.getClass();
        } else {
            w0VarL0.g();
            Boolean bool = (Boolean) nt0.n8.b().q().l(4115, null);
            if (bool == null || !bool.booleanValue()) {
                nt0.n8.b().q().w(4115, Boolean.TRUE);
                w0VarL0.f193246q.V(R.raw.icons_filled_ear, R.color.g, w0VarL0.f193247r.getString(R.string.b4s), 4000L);
            }
            if (((vk.j) w0VarL0.f193240h).b() && i8Var.getMsgId() == w0VarL0.f193241i) {
                w0VarL0.J(true);
            } else {
                w0VarL0.e(i8Var);
                if (i8Var.J0() == 0 && !dw0.x0.n(i8Var)) {
                    w0VarL0.d(adapterPosition + 1);
                }
                w0VarL0.s();
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemVoiceRemindRemind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
