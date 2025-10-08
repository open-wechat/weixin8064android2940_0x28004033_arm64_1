package ny4;

import android.view.View;
import bv4.n0;
import com.tencent.mm.repairer.config.chatting.RepairerConfigTimeDetailEnable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.adapter.k;
import com.tencent.mm.ui.chatting.component.f5;
import hx4.w;
import hx4.y0;
import java.util.ArrayList;
import lq1.v;
import oh5.l;
import ph5.c1;

/* loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g f315502d;

    /* renamed from: e */
    public final /* synthetic */ i8 f315503e;

    public d(g gVar, i8 i8Var) {
        this.f315502d = gVar;
        this.f315503e = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/mvvm/MvvmChattingItem$dealItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y0 y0Var = (y0) this.f315502d.f315507f.f315255c.a(y0.class);
        long createTime = this.f315503e.getCreateTime();
        f5 f5Var = (f5) y0Var;
        f5Var.getClass();
        if (qy1.d.g().c(new RepairerConfigTimeDetailEnable()) != 0) {
            f5Var.f187370e = !f5Var.f187370e;
            ((k) ((w) f5Var.f186947d.f315255c.a(w.class))).h(new Object());
            v vVar = (v) n0.c(v.class);
            l[] lVarArr = new l[4];
            lVarArr[0] = new l("view_id", "in_chat_time_button");
            lVarArr[1] = new l("chat_name", f5Var.f186947d.v());
            lVarArr[2] = new l("after_click_time_status", Integer.valueOf(f5Var.f187370e ? 1 : 2));
            lVarArr[3] = new l("message_timestamp", Long.valueOf(createTime));
            ((kq1.a) vVar).lc("view_clk", c1.j(lVarArr), 35480);
            m2.j("MicroMsg.ChattingMsgTimeDetailComponent", "changeShowTimeDetailState: " + f5Var.f187370e, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/mvvm/MvvmChattingItem$dealItemView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
