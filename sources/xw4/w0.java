package xw4;

import android.content.DialogInterface;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;
import nt0.n8;

/* loaded from: classes7.dex */
public class w0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ cu0.q0 f428129d;

    public w0(BizChatroomInfoUI bizChatroomInfoUI, cu0.q0 q0Var) {
        this.f428129d = q0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f428129d);
    }
}
