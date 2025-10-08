package ck1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.brandservice.ui.ReceiveTemplateMsgMgrUI;

/* loaded from: classes9.dex */
public class a2 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ bk1.a0 f24432d;

    public a2(ReceiveTemplateMsgMgrUI receiveTemplateMsgMgrUI, bk1.a0 a0Var) {
        this.f24432d = a0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f24432d);
    }
}
