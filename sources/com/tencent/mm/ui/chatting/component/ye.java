package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;
import wq4.zn4;

@ym.c(exportInterface = hx4.b1.class)
/* loaded from: classes4.dex */
public final class ye extends a implements hx4.b1, ht4.o0 {

    /* renamed from: e, reason: collision with root package name */
    public boolean f188378e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.o3 f188379f;

    /* renamed from: g, reason: collision with root package name */
    public final OpenIMArchiveComponent$OpenIMArchiveSpanHandler f188380g = new URISpanHandlerSet.BaseUriSpanHandler(this) { // from class: com.tencent.mm.ui.chatting.component.OpenIMArchiveComponent$OpenIMArchiveSpanHandler

        /* renamed from: a, reason: collision with root package name */
        public final WeakReference f186933a;

        {
            kotlin.jvm.internal.o.g(this, "component");
            this.f186933a = new WeakReference(this);
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public int[] b() {
            return new int[]{65};
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public xp4.l3 c(String str) {
            kotlin.jvm.internal.o.d(str);
            if (wk5.i0.x(wk5.n0.q0(str).toString(), "wxwork://jump?target=archivepopup", false, 2, null)) {
                return new xp4.l3(str, 65, null);
            }
            return null;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean d(View view, xp4.l3 l3Var, com.tencent.mm.pluginsdk.ui.span.x xVar) {
            kotlin.jvm.internal.o.d(l3Var);
            if (l3Var.f426039d != 65) {
                return false;
            }
            WeakReference weakReference = this.f186933a;
            ye yeVar = (ye) weakReference.get();
            if (yeVar == null || yeVar.f188378e) {
                return false;
            }
            String queryParameter = Uri.parse(l3Var.e()).getQueryParameter("url");
            if (queryParameter == null) {
                return true;
            }
            yeVar.j0(queryParameter, false);
            return true;
        }

        @Override // com.tencent.mm.app.plugin.URISpanHandlerSet.BaseUriSpanHandler
        public boolean f(String str, boolean z16, qo4.m2 m2Var, Bundle bundle) {
            return false;
        }
    };

    public static final void i0(ye yeVar, zn4 zn4Var, int i16) {
        nx4.c cVar = yeVar.f186947d;
        String strV = cVar != null ? cVar.v() : null;
        if (strV == null) {
            strV = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMArchiveComponent", "doubleBtnClick username:%s url:%s status:%s", strV, zn4Var.f416250m, Integer.valueOf(i16));
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(yeVar.f186947d.g(), "", yeVar.f186947d.g().getString(R.string.ggc), true, false, null);
        String privacy_agreement_url = zn4Var.f416250m;
        kotlin.jvm.internal.o.f(privacy_agreement_url, "privacy_agreement_url");
        ma5.g gVarJ = new te(strV, privacy_agreement_url, i16).j();
        Activity activityG = yeVar.f186947d.g();
        kotlin.jvm.internal.o.e(activityG, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        gVarJ.m((MMFragmentActivity) activityG);
        gVarJ.s(new ve(r3VarP, strV, yeVar));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMArchiveComponent", "onChattingExitAnimEnd() called " + hashCode(), null);
        com.tencent.mm.app.plugin.s.l().f51089h.remove(this.f188380g);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = this.f188379f;
        if (o3Var != null) {
            o3Var.z();
        }
        this.f188379f = null;
    }

    public final void j0(String str, boolean z16) {
        nx4.c cVar = this.f186947d;
        String strV = cVar != null ? cVar.v() : null;
        if (strV == null) {
            strV = "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(hashCode());
        sb6.append(" checkArchiveDlg() called with: url = ");
        sb6.append(str);
        sb6.append(", fromNewXml = ");
        sb6.append(z16);
        sb6.append(" reqUserName = ");
        sb6.append(strV);
        sb6.append(" isfinish:");
        Activity activityG = this.f186947d.g();
        sb6.append(activityG != null ? Boolean.valueOf(activityG.isFinishing()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMArchiveComponent", sb6.toString(), null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (!z16) {
            h0Var.f292782d = tw4.e1.P(this.f186947d.g(), "", this.f186947d.g().getString(R.string.ggc), true, false, null);
        }
        ma5.g gVarJ = new re(strV, str).j();
        Activity activityG2 = this.f186947d.g();
        kotlin.jvm.internal.o.e(activityG2, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        gVarJ.m((MMFragmentActivity) activityG2);
        gVarJ.s(new ue(this, strV, h0Var, z16));
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        nx4.c cVar = this.f186947d;
        String strV = cVar != null ? cVar.v() : null;
        if (strV == null) {
            strV = "";
        }
        if (wk5.n0.K(strV)) {
            return;
        }
        if (u0Var != null && u0Var.f264843b == 4) {
            Object obj = u0Var != null ? u0Var.f264845d : null;
            gl.l8 l8Var = obj instanceof gl.l8 ? (gl.l8) obj : null;
            if (kotlin.jvm.internal.o.b(strV, l8Var != null ? l8Var.field_username : null)) {
                Object obj2 = u0Var != null ? u0Var.f264845d : null;
                gl.l8 l8Var2 = obj2 instanceof gl.l8 ? (gl.l8) obj2 : null;
                String str2 = l8Var2 != null ? l8Var2.field_content : null;
                if (str2 == null || wk5.n0.K(str2)) {
                    return;
                }
                j0(str2, true);
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        this.f188378e = false;
        nx4.c cVar = this.f186947d;
        String strV = cVar != null ? cVar.v() : null;
        if (strV == null) {
            strV = "";
        }
        if (wk5.n0.K(strV)) {
            return;
        }
        if (com.tencent.mm.storage.d3.d4(strV) || com.tencent.mm.storage.d3.e4(strV) || nt0.b2.P(strV)) {
            lx0.l lVar = (lx0.l) ((mx0.c0) bv4.n0.c(mx0.c0.class));
            lVar.getClass();
            wx0.e eVar = new wx0.e(strV, null);
            lVar.fa().get(eVar, new String[0]);
            String str = eVar.field_content;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMArchiveComponent", hashCode() + " onChattingResume talker:%s url:%s", strV, str);
            if (!(str == null || wk5.n0.K(str))) {
                kotlin.jvm.internal.o.d(str);
                j0(str, true);
            }
            ((lx0.l) ((mx0.c0) bv4.n0.c(mx0.c0.class))).fa().add(this);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        this.f188378e = true;
        ((lx0.l) ((mx0.c0) bv4.n0.c(mx0.c0.class))).fa().remove(this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenIMArchiveComponent", "onChattingEnterAnimStart() called " + hashCode(), null);
        com.tencent.mm.app.plugin.s.l().f51089h.add(this.f188380g);
    }
}
