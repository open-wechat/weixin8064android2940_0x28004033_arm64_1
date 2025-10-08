package bg4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ n f15724d;

    public m(n nVar) {
        this.f15724d = nVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        m2.j("MicroMsg.OpenECardProcess", "dismiss alert", null);
        this.f15724d.f15725c = null;
    }
}
