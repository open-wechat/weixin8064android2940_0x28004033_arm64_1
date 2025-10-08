package wf5;

import android.content.DialogInterface;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class v implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f391827d;

    public v(w wVar) {
        this.f391827d = wVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        w wVar = this.f391827d;
        boolean z16 = eg5.n.f221260a;
        synchronized (eg5.n.class) {
            if (wVar != null) {
                List list = eg5.n.f221261b;
                if (((ArrayList) list).contains(wVar)) {
                    ((ArrayList) list).remove(wVar);
                }
            }
        }
        w wVar2 = this.f391827d;
        if (wVar2.f391831d) {
            gg5.h0.b(wVar2.f391828a);
        }
    }
}
