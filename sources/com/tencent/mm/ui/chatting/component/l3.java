package com.tencent.mm.ui.chatting.component;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@ym.c(exportInterface = hx4.u.class)
/* loaded from: classes7.dex */
public class l3 extends a implements hx4.u {

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f187702e;

    /* renamed from: f, reason: collision with root package name */
    public String f187703f;

    /* renamed from: g, reason: collision with root package name */
    public String f187704g;

    /* renamed from: h, reason: collision with root package name */
    public Set f187705h;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        k0(false);
    }

    public final void i0(boolean z16) {
        Set set = this.f187705h;
        if (set == null || ((HashSet) set).isEmpty()) {
            return;
        }
        Iterator it = ((HashSet) this.f187705h).iterator();
        while (it.hasNext()) {
            hx4.t tVar = (hx4.t) it.next();
            if (tVar != null) {
                tVar.a(z16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005c A[PHI: r2 r10
  0x005c: PHI (r2v9 int) = (r2v6 int), (r2v10 int) binds: [B:42:0x0088, B:28:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x005c: PHI (r10v9 boolean) = (r10v4 boolean), (r10v11 boolean) binds: [B:42:0x0088, B:28:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[PHI: r2 r10
  0x0060: PHI (r2v7 int) = (r2v6 int), (r2v6 int), (r2v10 int), (r2v10 int) binds: [B:40:0x007e, B:42:0x0088, B:26:0x0050, B:28:0x005a] A[DONT_GENERATE, DONT_INLINE]
  0x0060: PHI (r10v8 boolean) = (r10v4 boolean), (r10v4 boolean), (r10v11 boolean), (r10v11 boolean) binds: [B:40:0x007e, B:42:0x0088, B:26:0x0050, B:28:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final sx0.a j0(ax0.f r9, java.lang.String r10) {
        /*
            r8 = this;
            r0 = 0
            if (r10 != 0) goto L5
            r1 = r0
            goto L9
        L5:
            android.net.Uri r1 = android.net.Uri.parse(r10)
        L9:
            if (r9 == 0) goto L17
            java.lang.CharSequence r9 = r9.f10213d
            if (r9 == 0) goto L17
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r9 = r9.toString()
            r4 = r9
            goto L18
        L17:
            r4 = r0
        L18:
            r9 = 0
            if (r10 == 0) goto L90
            java.lang.String r2 = "weixin://dl/businessWebview"
            boolean r2 = r10.startsWith(r2)
            r3 = 1
            if (r2 == 0) goto L31
            if (r1 == 0) goto L2e
            java.lang.String r10 = "url"
            java.lang.String r0 = r1.getQueryParameter(r10)
        L2e:
            r6 = r9
            goto L92
        L31:
            java.lang.String r2 = "weixin://dl/openWxa"
            boolean r2 = r10.startsWith(r2)
            java.lang.String r5 = "isModal"
            java.lang.String r6 = "isTransparent"
            java.lang.String r7 = "1"
            if (r2 == 0) goto L65
            if (r1 == 0) goto L4e
            java.lang.String r10 = r1.getQueryParameter(r6)
            boolean r10 = r7.equals(r10)
            if (r10 == 0) goto L4e
            r10 = r3
            goto L4f
        L4e:
            r10 = r9
        L4f:
            r2 = 2
            if (r1 == 0) goto L60
            java.lang.String r1 = r1.getQueryParameter(r5)
            boolean r1 = r7.equals(r1)
            if (r1 == 0) goto L60
        L5c:
            r6 = r10
            r5 = r0
            r7 = r3
            goto L63
        L60:
            r7 = r9
            r6 = r10
            r5 = r0
        L63:
            r3 = r2
            goto L94
        L65:
            java.lang.String r2 = "weixin://dl/openLiteApp"
            boolean r10 = r10.startsWith(r2)
            if (r10 == 0) goto L8b
            if (r1 == 0) goto L7c
            java.lang.String r10 = r1.getQueryParameter(r6)
            boolean r10 = r7.equals(r10)
            if (r10 == 0) goto L7c
            r10 = r3
            goto L7d
        L7c:
            r10 = r9
        L7d:
            r2 = 3
            if (r1 == 0) goto L60
            java.lang.String r1 = r1.getQueryParameter(r5)
            boolean r1 = r7.equals(r1)
            if (r1 == 0) goto L60
            goto L5c
        L8b:
            r10 = 4
            r6 = r9
            r7 = r6
            r3 = r10
            goto L93
        L90:
            r3 = r9
            r6 = r3
        L92:
            r7 = r6
        L93:
            r5 = r0
        L94:
            sx0.a r9 = new sx0.a
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.l3.j0(ax0.f, java.lang.String):sx0.a");
    }

    public void k0(boolean z16) {
        if (z16) {
            this.f187703f = null;
            this.f187704g = null;
        }
        ViewGroup viewGroup = this.f187702e;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            if (z16) {
                this.f187702e.removeAllViews();
            }
            i0(false);
        }
    }

    public void l0(boolean z16) {
        ViewGroup viewGroup = this.f187702e;
        if (viewGroup == null) {
            return;
        }
        if (!z16) {
            if (viewGroup.getChildCount() <= 0) {
                k0(false);
                return;
            } else {
                this.f187702e.setVisibility(0);
                i0(true);
                return;
            }
        }
        String strV = this.f186947d.v();
        boolean z17 = (TextUtils.isEmpty(this.f187704g) || TextUtils.equals(this.f187704g, strV)) ? false : true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterToolbarComponent", "showToolbar() called needReload hideToolbarNeedReset:%s lastUsernameOfXml:%s lastUsername:%s", Boolean.valueOf(z17), this.f187704g, strV);
        k0(z17);
        m3 m3Var = new m3(this, strV);
        com.tencent.mm.storage.d3 d3VarS = this.f186947d.s();
        String strH1 = d3VarS == null ? null : d3VarS.h1();
        if (strH1 == null || strH1.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingFooterToolbarComponent", "reloadToolbarDsl, talker invalid, username: " + strH1 + ", contact: " + d3VarS, null);
            m3Var.a(null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterToolbarComponent", "reloadToolbarDsl, username: ".concat(strH1), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (com.tencent.mm.storage.d3.g4(strH1)) {
            if (strH1.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingFooterToolbarComponent", "fetchToolbarDslForOpenIMKeFu, username invalid: ".concat(strH1), null);
                m3Var.a(null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingFooterToolbarComponent", "fetchToolbarDslForOpenIMKeFu, username: ".concat(strH1), null);
            mx0.h0 h0Var = new mx0.h0(0, strH1, null);
            h0Var.f307445e = true;
            mx0.y yVar = (mx0.y) bv4.n0.c(mx0.y.class);
            n3 n3Var = new n3(this, m3Var, strH1);
            ((ox0.t1) yVar).getClass();
            nx0.g1.b(h0Var, new ox0.r1(h0Var, n3Var));
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (this.f187702e == null) {
            View viewC = this.f186947d.c(R.id.f40337rf5);
            if (viewC instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) viewC;
                this.f187702e = viewGroup;
                viewGroup.setVisibility(8);
                i0(false);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingFooterToolbarComponent", "initView, foundView is not a ViewGroup!!!", null);
            }
        }
        l0(true);
    }
}
