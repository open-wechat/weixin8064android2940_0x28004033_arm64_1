package ew4;

import androidx.appcompat.widget.z2;
import l0.r;

/* loaded from: classes12.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f224409d;

    public c(e eVar) {
        this.f224409d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f224409d;
        if (eVar.f224406e == null) {
            eVar.f224406e = eVar.e();
        }
        androidx.appcompat.app.b bVar = eVar.f224406e;
        r rVar = new r(bVar != null ? bVar.m() : eVar.f224405d);
        rVar.f294949h = eVar;
        d dVar = eVar.f224413n;
        if (dVar != null && dVar.onCreatePanelMenu(0, rVar) && dVar.onPreparePanel(0, null, rVar)) {
            if (rVar != eVar.f224410h) {
                eVar.f224410h = rVar;
                androidx.appcompat.app.b bVar2 = eVar.f224406e;
                if (bVar2 != null) {
                    ((z2) ((k) bVar2).f224431e).f(rVar, eVar);
                }
            }
        } else if (eVar.f224410h != null) {
            eVar.f224410h = null;
            androidx.appcompat.app.b bVar3 = eVar.f224406e;
            if (bVar3 != null) {
                ((z2) ((k) bVar3).f224431e).f(null, eVar);
            }
        }
        rVar.p(true);
        eVar.f224414o = false;
    }
}
