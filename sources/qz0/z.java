package qz0;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;

/* loaded from: classes9.dex */
public class z implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f341171d;

    public z(b0 b0Var) {
        this.f341171d = b0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        oz0.d dVar = new oz0.d(1);
        BindLinkedInUI bindLinkedInUI = this.f341171d.f340973d;
        bindLinkedInUI.E = tw4.e1.P(bindLinkedInUI, null, bindLinkedInUI.getString(R.string.ggc), true, false, new y(this, dVar));
        rg0.j1.d().g(dVar);
    }
}
