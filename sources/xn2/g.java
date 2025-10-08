package xn2;

import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes7.dex */
public class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f425469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f425470e;

    public g(g0 g0Var, com.tencent.mm.ui.widget.dialog.g gVar) {
        this.f425469d = g0Var;
        this.f425470e = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f425469d.dismiss();
        com.tencent.mm.ui.widget.dialog.g gVar = this.f425470e;
        if (gVar != null) {
            gVar.a(false, null, 0);
        }
    }
}
