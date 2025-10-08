package b45;

import android.content.DialogInterface;
import android.view.View;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes7.dex */
public class m3 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f12205e;

    public m3(SelectConversationUI selectConversationUI, String str, View view) {
        this.f12204d = str;
        this.f12205e = view;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        vt0.n0 n0Var = (vt0.n0) bv4.n0.c(vt0.n0.class);
        ((yb1.j) n0Var).ya(this.f12204d, this.f12205e);
    }
}
