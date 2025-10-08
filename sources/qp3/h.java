package qp3;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import rg0.j1;

/* loaded from: classes7.dex */
public class h implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ p90.g f338785d;

    public h(i iVar, p90.g gVar) {
        this.f338785d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.d().d((n1) this.f338785d);
    }
}
