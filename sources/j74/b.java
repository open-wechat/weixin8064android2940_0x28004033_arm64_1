package j74;

import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public class b implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ e f278440d;

    public b(e eVar) {
        this.f278440d = eVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        e eVar = this.f278440d;
        ViewTreeObserver viewTreeObserver = eVar.f278451n;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                eVar.f278451n = eVar.f278450m.getViewTreeObserver();
            }
            eVar.f278451n.removeGlobalOnLayoutListener(eVar);
            eVar.f278451n = null;
        }
        eVar.getClass();
        eVar.f278444d = null;
        eVar.getClass();
        eVar.f278457t.removeAllViews();
        eVar.f278458u.clear();
    }
}
