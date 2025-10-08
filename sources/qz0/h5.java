package qz0;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.StartUnbindQQ;

/* loaded from: classes7.dex */
public class h5 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j5 f341042d;

    public h5(j5 j5Var) {
        this.f341042d = j5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rg0.j1.d().g(new oz0.e(""));
        j5 j5Var = this.f341042d;
        StartUnbindQQ startUnbindQQ = j5Var.f341055d;
        startUnbindQQ.f68863h = tw4.e1.P(startUnbindQQ, startUnbindQQ.getString(R.string.yv), j5Var.f341055d.getString(R.string.io0), true, true, null);
    }
}
