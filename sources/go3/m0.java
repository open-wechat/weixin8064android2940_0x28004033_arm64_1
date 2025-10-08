package go3;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class m0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.scanner.view.r f254945d;

    public m0(p pVar, com.tencent.mm.plugin.scanner.view.r rVar) {
        this.f254945d = rVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.plugin.scanner.view.r rVar = this.f254945d;
        if (rVar != null) {
            rVar.a(null);
        }
    }
}
