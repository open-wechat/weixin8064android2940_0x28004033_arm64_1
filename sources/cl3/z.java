package cl3;

import android.view.View;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import nt0.kc;

/* loaded from: classes.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f25021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.d3 f25022e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.e2 f25023f;

    public z(String str, com.tencent.mm.storage.d3 d3Var, com.tencent.mm.storage.e2 e2Var) {
        this.f25021d = str;
        this.f25022e = d3Var;
        this.f25023f = e2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerChatroomDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("\n                username:");
        String str = this.f25021d;
        sb6.append(str);
        sb6.append("\n                nickname:");
        com.tencent.mm.storage.d3 d3Var = this.f25022e;
        sb6.append(d3Var.S0());
        sb6.append("\n                remark:");
        sb6.append(d3Var.f248410r1);
        sb6.append("\n                type:");
        sb6.append(Integer.toBinaryString(d3Var.getType()));
        sb6.append("\n                memberCount:");
        com.tencent.mm.storage.e2 e2Var = this.f25023f;
        sb6.append(e2Var.field_memberCount);
        sb6.append("\n                memberStatus:");
        sb6.append(Integer.toBinaryString(e2Var.field_chatroomStatus));
        sb6.append("\n                memberFlag:");
        sb6.append(Integer.toBinaryString(e2Var.field_chatroomdataflag));
        sb6.append("\n                memberList:");
        sb6.append(e2Var.field_memberlist);
        sb6.append("\n            ");
        String strB = wk5.b0.b(sb6.toString());
        String str2 = String.format("chatroom_info_%s_%s.txt", Arrays.copyOf(new Object[]{str, Long.valueOf(kc.c())}, 2));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
        byte[] bytes = strB.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        ((l80.h) b1Var).Fa(str2, bytes, true);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerChatroomDebugUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
