package b45;

import android.content.DialogInterface;
import android.view.View;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class f3 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12087d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f12088e;

    public f3(SelectConversationUI selectConversationUI, String str, View view) {
        this.f12087d = str;
        this.f12088e = view;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        vt0.n0 n0Var = (vt0.n0) bv4.n0.c(vt0.n0.class);
        ((yb1.j) n0Var).ya(this.f12087d, this.f12088e);
    }
}
