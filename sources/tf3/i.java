package tf3;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes7.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f364269d;

    public i(a0 a0Var) {
        this.f364269d = a0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g0 g0Var = g0.INSTANCE;
        a0 a0Var = this.f364269d;
        g0Var.c(14553, 2, 4, a0Var.f364244e.h1());
        a0Var.f364248i = true;
        Intent intent = new Intent();
        intent.putExtra("Chat_User", a0Var.f364244e.h1());
        intent.addFlags(67108864);
        oq4.l.u(a0Var.f364243d, ".ui.chatting.ChattingUI", intent, null);
    }
}
