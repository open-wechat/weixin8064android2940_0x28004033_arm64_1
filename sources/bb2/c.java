package bb2;

import ah0.v;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class c implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ d f13993d;

    public c(d dVar) {
        this.f13993d = dVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        if (i16 == i26 && i17 == i27 && i18 == i28 && i19 == i29) {
            return;
        }
        d dVar = this.f13993d;
        m2.j(dVar.getTAG(), "addOnLayoutChangeListener change", null);
        dVar.getClass();
        v.V(new b(dVar));
    }
}
