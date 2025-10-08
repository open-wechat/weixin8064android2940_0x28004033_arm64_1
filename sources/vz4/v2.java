package vz4;

import com.tencent.mm.ui.widget.MMPinProgressBtn;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ aw0.t2 f387777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ aw0.t2 f387778e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t64.k f387779f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t64.k f387780g;

    public v2(aw0.t2 t2Var, aw0.t2 t2Var2, t64.k kVar, t64.k kVar2) {
        this.f387777d = t2Var;
        this.f387778e = t2Var2;
        this.f387779f = kVar;
        this.f387780g = kVar2;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        Map map = c3.f387619n;
        aw0.t2 t2Var = this.f387777d;
        WeakReference weakReference = (WeakReference) ((HashMap) map).get(t2Var.d());
        if (weakReference == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoItemHolder", "update status, filename %s, holder not found", t2Var.d());
            return;
        }
        final c3 c3Var = (c3) weakReference.get();
        if (c3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VideoItemHolder", "update status, filename %s, holder gc!", t2Var.d());
            return;
        }
        ju0.v viewModel = c3Var.f387620b.getViewModel();
        c3Var.f387621c.setVisibility(8);
        int i18 = t2Var.f9972i;
        viewModel.f284278h = i18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoItemHolder", "updateStatus videoStatus : " + i18, ",fileName : " + t2Var.d());
        boolean zB = c3.b();
        aw0.t2 t2Var2 = this.f387778e;
        if (zB) {
            c3Var.f387623e.setVisibility(8);
            if (t2Var2 != null && this.f387779f != null) {
                int iK = aw0.b3.k(t2Var);
                if (t2Var2.f9972i == 199) {
                    com.tencent.mm.ui.chatting.gallery.k.f189055a.c(t2Var.f9977n);
                    ju0.u uVar = viewModel.f284285r;
                    if (uVar.f284269d && uVar.f284272g == ju0.t.f284266e) {
                        viewModel.f284278h = i18;
                        uVar.f284269d = false;
                        uVar.a(true);
                        viewModel.f284285r = uVar;
                        c3Var.f387620b.postDelayed(new Runnable() { // from class: vz4.v2$$a
                            @Override // java.lang.Runnable
                            public final void run() {
                                c3 c3Var2 = c3Var;
                                ju0.v viewModel2 = c3Var2.f387620b.getViewModel();
                                viewModel2.f284285r.a(false);
                                c3Var2.f387620b.setViewModel(viewModel2);
                            }
                        }, 3000L);
                    }
                } else {
                    ju0.u uVar2 = viewModel.f284285r;
                    uVar2.f284269d = true;
                    uVar2.f284272g = ju0.t.f284266e;
                    uVar2.a(false);
                    viewModel.f284285r.f284273h = iK;
                }
            } else if (this.f387780g == null || !((i16 = t2Var.f9972i) == 120 || i16 == 199 || i16 == 121 || i16 == 122)) {
                if (aw0.b3.s()) {
                    c3Var.f387623e.setVisibility(8);
                    c3Var.f387620b.setOriginVideoStatusAreaVisibility(0);
                    viewModel.f284288u = aw0.b3.m(t2Var);
                } else {
                    MMPinProgressBtn mMPinProgressBtn = c3Var.f387623e;
                    int i19 = t2Var.f9969f;
                    mMPinProgressBtn.setProgress(i19 == 0 ? 0 : (int) ((t2Var.f9967d * 100) / i19));
                }
                viewModel.f284285r.f284269d = false;
            } else {
                int iF = aw0.b3.f(t2Var);
                if (t2Var.f9972i == 199) {
                    com.tencent.mm.ui.chatting.gallery.o.f189202a.c(t2Var.f9977n);
                    ju0.u uVar3 = viewModel.f284285r;
                    if (uVar3.f284269d && uVar3.f284272g == ju0.t.f284267f) {
                        viewModel.f284278h = i18;
                        uVar3.f284269d = false;
                        uVar3.a(true);
                        viewModel.f284285r = uVar3;
                        c3Var.f387620b.postDelayed(new x2(this, c3Var), 3000L);
                    }
                } else {
                    ju0.u uVar4 = viewModel.f284285r;
                    uVar4.f284269d = true;
                    uVar4.f284272g = ju0.t.f284267f;
                    uVar4.a(false);
                    viewModel.f284285r.f284273h = iF;
                }
            }
        } else {
            c3Var.f387623e.setVisibility(0);
            if (i18 == 112 || i18 == 122 || i18 == 120 || (t2Var2 != null && ((i17 = t2Var2.f9972i) == 120 || i17 == 199))) {
                if (t2Var2 != null) {
                    c3Var.f387623e.setVisibility(8);
                    if (t2Var2.f9972i == 120) {
                        viewModel.f284284q = aw0.b3.k(t2Var);
                        viewModel.f284282o = true;
                    }
                    if (t2Var2.f9972i == 199) {
                        com.tencent.mm.ui.chatting.gallery.k.f189055a.c(t2Var.f9977n);
                        if (viewModel.f284282o) {
                            viewModel.f284278h = i18;
                            viewModel.f284282o = false;
                            viewModel.f284283p = true;
                            c3Var.f387620b.postDelayed(new w2(this, c3Var), 2000L);
                        }
                    }
                } else {
                    c3Var.f387623e.setProgress(aw0.b3.f(t2Var));
                }
            } else if (aw0.b3.s()) {
                c3Var.f387623e.setVisibility(8);
                c3Var.f387620b.setOriginVideoStatusAreaVisibility(0);
                viewModel.f284288u = aw0.b3.m(t2Var);
            } else {
                MMPinProgressBtn mMPinProgressBtn2 = c3Var.f387623e;
                int i26 = t2Var.f9969f;
                mMPinProgressBtn2.setProgress(i26 != 0 ? (int) ((t2Var.f9967d * 100) / i26) : 0);
            }
        }
        c3Var.f387620b.setViewModel(viewModel);
    }
}
