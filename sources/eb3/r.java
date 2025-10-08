package eb3;

import android.content.DialogInterface;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class r implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ w f220134d;

    public r(w wVar) {
        this.f220134d = wVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Object next;
        w wVar = this.f220134d;
        di5.l lVar = wVar.f220142q;
        Iterator it = wVar.f220140o.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((xa3.b) next).f421871a, wVar.f220139n)) {
                    break;
                }
            }
        }
        lVar.invoke(next);
        wVar.dismiss();
    }
}
