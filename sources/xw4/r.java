package xw4;

import android.content.DialogInterface;
import bu0.x2;
import com.tencent.mm.ui.bizchat.BizChatFavUI;
import rg0.j1;

/* loaded from: classes7.dex */
public class r implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cu0.p0 f428118d;

    public r(BizChatFavUI bizChatFavUI, cu0.p0 p0Var) {
        this.f428118d = p0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        x2.ma().getClass();
        j1.n().f345592b.d(this.f428118d);
    }
}
