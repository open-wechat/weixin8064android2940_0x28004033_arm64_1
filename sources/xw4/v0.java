package xw4;

import android.content.DialogInterface;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;
import nt0.n8;

/* loaded from: classes7.dex */
public class v0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ cu0.g0 f428128d;

    public v0(BizChatroomInfoUI bizChatroomInfoUI, cu0.g0 g0Var) {
        this.f428128d = g0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f428128d);
    }
}
