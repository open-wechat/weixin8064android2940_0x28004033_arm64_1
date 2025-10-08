package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFinderLiveMvvmView;

/* loaded from: classes7.dex */
public final class m implements yw0.n {

    /* renamed from: a */
    public hl.i0 f308484a;

    /* renamed from: b */
    public MvvmView f308485b;

    /* renamed from: c */
    public ux4.d f308486c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f308484a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f308484a = i0VarA;
        c(null, this.f308486c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ux4.d dVar = (ux4.d) pVar;
        ux4.d dVar2 = this.f308486c;
        this.f308486c = dVar;
        c(dVar2, dVar);
    }

    public final void c(ux4.d dVar, ux4.d dVar2) {
        String coverUrl;
        hl.i0 i0Var = this.f308484a;
        String strR = null;
        String strK = dVar2 != null ? dVar2.k() : null;
        if (dVar2 == null || i0Var == null || strK == null) {
            return;
        }
        bn4.b bVar = new bn4.b();
        bVar.fromXml(strK);
        dn4.m mVar = (dn4.m) bVar.getCustom(bVar.f17155e + 36);
        if (mVar == null) {
            return;
        }
        dn4.n nVarO = mVar.O();
        if (nVarO != null) {
            dn4.n nVarO2 = mVar.O();
            if (nVarO2 != null && (coverUrl = nVarO2.getCoverUrl()) != null) {
                strR = wk5.i0.r(coverUrl, "&amp;", "&", false);
            }
            nVarO.k(strR);
        }
        if (mVar.getSourceType() == 0) {
            mVar.Z(mVar.L());
        }
        if (mVar.getAuthIconType() == 0) {
            mVar.X(d8.a(mVar.k()));
        }
        if (mVar.getLiveStatus() != 1 && mVar.getLiveStatus() != 2) {
            mVar.Y(1);
        }
        Context context = i0Var.f262668a.getContext();
        ju0.j jVar = new ju0.j();
        jVar.f284224d = mVar;
        jVar.f284225e = new l(mVar, strK);
        MvvmView mvvmView = this.f308485b;
        if (mvvmView == null) {
            bv4.m mVarC = bv4.n0.c(yw0.r.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((yw0.t) ((yw0.r) mVarC)).aa();
            kotlin.jvm.internal.o.d(context);
            this.f308485b = new ChattingFinderLiveMvvmView(context, null, 0, 6, null);
            i0Var.b().addView(this.f308485b, -1, -1);
            MvvmView mvvmView2 = this.f308485b;
            if (mvvmView2 != null) {
                mvvmView2.setViewModel(jVar);
            }
        } else {
            mvvmView.setViewModel(jVar);
        }
        ((com.tencent.mm.feature.finder.live.c) ((s00.p0) bv4.n0.c(s00.p0.class))).aa(mVar.C(), mVar.E());
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308486c;
    }
}
