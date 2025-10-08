package vz4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.l5;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f387594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f387595e;

    public a1(nx4.c cVar, i8 i8Var) {
        this.f387594d = cVar;
        this.f387595e = i8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgRecordMvvm$Companion$fillRecordView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i8 i8Var = this.f387595e;
        String strY1 = i8Var.Y1();
        if (strY1 == null) {
            strY1 = i8Var.G0();
        }
        hs.b0 b0Var = (hs.b0) bv4.n0.c(hs.b0.class);
        String strV0 = i8Var.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        boolean zSa = ((gs.m) b0Var).Sa(strV0);
        nx4.c cVar = this.f387594d;
        if (zSa) {
            pz4.l.d(cVar, i8Var);
        } else {
            Intent intent = new Intent();
            intent.putExtra("message_id", i8Var.getMsgId());
            intent.putExtra("message_talker", i8Var.V0());
            intent.putExtra("Retr_Security_Msg_Id", i8Var.getMsgId());
            intent.putExtra("Retr_Security_Msg_Talker", i8Var.V0());
            intent.putExtra("big_appmsg", false);
            intent.putExtra("blacklist_file_md5", pz4.i0.a(i8Var));
            int iA = nt0.e2.a(strY1, cVar.v());
            intent.putExtra("prePublishId", "msg_" + i8Var.P0());
            intent.putExtra("preUsername", strY1);
            intent.putExtra("preChatName", cVar.v());
            intent.putExtra("preChatTYPE", iA);
            intent.putExtra("msgUsername", strY1);
            intent.putExtra("serverMsgID", String.valueOf(i8Var.P0()));
            intent.putExtra("chatTypeForAppbrand", vt0.d.a(cVar.v()));
            l5.b(intent, cVar, i8Var);
            com.tencent.mm.modelstat.b.a(i8Var);
            oq4.l.j(cVar.g(), "record", ".ui.RecordMsgDetailUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmitem/ChattingItemAppMsgRecordMvvm$Companion$fillRecordView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
