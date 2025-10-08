package r55;

import android.content.res.Resources;
import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t f342618d;

    public d(t tVar) {
        this.f342618d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        t tVar = this.f342618d;
        if (tVar.E) {
            kk.a("SelectableTextHelper", "isReInit, return.", new Object[0]);
            return;
        }
        kk.a("SelectableTextHelper", "in mShowSelectViewRunnable. opener: %s, inScrolling: %s.", Boolean.valueOf(tVar.f342658J), Boolean.valueOf(tVar.K));
        if (tVar.f342665g == null) {
            if (!tVar.H) {
                tVar.m();
            }
            if (tVar.I) {
                return;
            }
            tVar.k();
            return;
        }
        if (tVar.f342658J) {
            if (!tVar.L) {
                kk.a("SelectableTextHelper", "Oh, bypass the judge logic! Don't worry, that's reasonable.", new Object[0]);
                return;
            }
            tVar.L = false;
            kk.a("SelectableTextHelper", "judge result(delay), click outside.", new Object[0]);
            q qVar = tVar.R;
            if (qVar != null) {
                qVar.a();
                return;
            }
            return;
        }
        tVar.f342658J = true;
        if (tVar.K) {
            kk.a("SelectableTextHelper", "menu is hide: %s, cursor is hide: %s.", Boolean.valueOf(tVar.H), Boolean.valueOf(tVar.I));
            if (!tVar.H) {
                tVar.m();
            }
            if (!tVar.I) {
                tVar.k();
                s sVar = tVar.f342661c;
                tVar.i(sVar.f342655a, sVar.f342656b);
            }
            r rVar = tVar.f342665g;
            if (rVar != null && tVar.H && !tVar.I) {
                rVar.f(tVar.f342664f);
            }
        }
        tVar.K = false;
    }
}
