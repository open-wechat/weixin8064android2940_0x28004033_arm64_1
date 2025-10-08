package l0;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f294881d;

    public g(l lVar) {
        this.f294881d = lVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        l lVar = this.f294881d;
        if (!lVar.isShowing() || ((ArrayList) lVar.f294898o).size() <= 0 || ((k) ((ArrayList) lVar.f294898o).get(0)).f294888a.D) {
            return;
        }
        View view = lVar.f294905v;
        if (view == null || !view.isShown()) {
            lVar.dismiss();
            return;
        }
        Iterator it = ((ArrayList) lVar.f294898o).iterator();
        while (it.hasNext()) {
            ((k) it.next()).f294888a.show();
        }
    }
}
