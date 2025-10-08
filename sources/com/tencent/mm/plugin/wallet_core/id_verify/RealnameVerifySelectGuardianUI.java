package com.tencent.mm.plugin.wallet_core.id_verify;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RealnameVerifyGuardianResultEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import com.tencent.mm.ui.contact.e5;
import com.tencent.mm.ui.contact.h5;
import com.tencent.mm.ui.contact.n4;
import com.tencent.mm.ui.contact.z4;
import com.tencent.rtmp.TXLiveConstants;
import dl.mt;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.Metadata;
import wq4.d96;
import wq4.jh5;
import wq4.ko;
import wq4.l6;

@tw4.a(19)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/wallet_core/id_verify/RealnameVerifySelectGuardianUI;", "Lcom/tencent/mm/ui/contact/MMBaseSelectContactUI;", "<init>", "()V", "com/tencent/mm/plugin/wallet_core/id_verify/x", "com/tencent/mm/plugin/wallet_core/id_verify/c0", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes7.dex */
public final class RealnameVerifySelectGuardianUI extends MMBaseSelectContactUI {
    public static final x F = new x(null);
    public final ArrayList D;
    public final c0 E;

    public RealnameVerifySelectGuardianUI() {
        ArrayList arrayList = new ArrayList();
        this.D = arrayList;
        this.E = new c0();
        HashSet hashSet = new HashSet();
        hashSet.addAll(h5.b());
        hashSet.addAll(nt0.b2.g());
        hashSet.add(nt0.w1.s());
        arrayList.addAll(hashSet);
    }

    public static final void n7(RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, jh5 jh5Var) {
        d96 d96Var;
        String str;
        realnameVerifySelectGuardianUI.getClass();
        if (jh5Var != null && (str = jh5Var.f402374e) != null) {
            com.tencent.mm.wallet_core.ui.r1.Y(realnameVerifySelectGuardianUI.getContext(), str, true);
        }
        if (jh5Var == null || (d96Var = jh5Var.f402375f) == null) {
            return;
        }
        com.tencent.mm.wallet_core.ui.r1.d0(d96Var.f397241d, d96Var.f397242e, d96Var.f397243f, TXLiveConstants.PUSH_EVT_ROOM_OUT);
    }

    public static final Boolean o7(RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, String str, String str2) {
        realnameVerifySelectGuardianUI.getClass();
        if (str == null) {
            return null;
        }
        if (!(str.length() > 0)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealnameVerifySelectGuardianUI", "will send text message", null);
        SendMsgEvent sendMsgEvent = new SendMsgEvent();
        mt mtVar = sendMsgEvent.f52094g;
        mtVar.f213611a = str2;
        mtVar.f213612b = str;
        mtVar.f213613c = 1;
        mtVar.f213614d = 0;
        return Boolean.valueOf(sendMsgEvent.e());
    }

    public static final void p7(RealnameVerifySelectGuardianUI realnameVerifySelectGuardianUI, l6 l6Var) {
        realnameVerifySelectGuardianUI.getClass();
        if (x8.K0(l6Var.f403783d)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RealnameVerifySelectGuardianUI", "show alert: " + l6Var.f403783d, null);
        AppCompatActivity context = realnameVerifySelectGuardianUI.getContext();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = l6Var.f403783d;
        ko koVar = l6Var.f403784e;
        if (koVar != null) {
            aVar.f198339w = koVar.f403299h;
            aVar.F = new m0(realnameVerifySelectGuardianUI, koVar);
        }
        ko koVar2 = l6Var.f403785f;
        if (koVar2 != null) {
            aVar.f198338v = koVar2.f403299h;
            aVar.E = new n0(realnameVerifySelectGuardianUI, koVar2);
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void q7(com.tencent.mm.plugin.wallet_core.id_verify.RealnameVerifySelectGuardianUI r3, java.lang.String r4) {
        /*
            androidx.appcompat.app.AppCompatActivity r0 = r3.getContext()
            com.tencent.mm.ui.widget.dialog.a r1 = new com.tencent.mm.ui.widget.dialog.a
            r1.<init>()
            if (r4 == 0) goto L1a
            int r2 = r4.length()
            if (r2 <= 0) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = 0
        L14:
            if (r2 == 0) goto L17
            goto L18
        L17:
            r4 = 0
        L18:
            if (r4 != 0) goto L26
        L1a:
            r4 = 2131779187(0x7f105e73, float:1.9189924E38)
            java.lang.String r4 = r3.getString(r4)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.o.f(r4, r3)
        L26:
            r1.f198335s = r4
            android.content.res.Resources r3 = c05.b.a(r0)
            r4 = 2131756216(0x7f1004b8, float:1.9143333E38)
            java.lang.String r3 = r3.getString(r4)
            r1.f198339w = r3
            com.tencent.mm.ui.widget.dialog.g0 r3 = new com.tencent.mm.ui.widget.dialog.g0
            r4 = 2131821904(0x7f110550, float:1.9276564E38)
            r3.<init>(r0, r4)
            r3.e(r1)
            com.tencent.mm.ui.widget.dialog.a0 r4 = r1.f198329m
            if (r4 == 0) goto L49
            android.widget.EditText r0 = r3.f198412r
            r4.a(r0)
        L49:
            r3.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.id_verify.RealnameVerifySelectGuardianUI.q7(com.tencent.mm.plugin.wallet_core.id_verify.RealnameVerifySelectGuardianUI, java.lang.String):void");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public void N6() {
        if (getIntent().getBooleanExtra("under_age_verify_from_liteapp", false)) {
            RealnameVerifyGuardianResultEvent realnameVerifyGuardianResultEvent = new RealnameVerifyGuardianResultEvent();
            realnameVerifyGuardianResultEvent.f51996g.f214007a = 0;
            realnameVerifyGuardianResultEvent.e();
        }
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public z4 Q6() {
        d90.j1 j1Var = (d90.j1) bv4.n0.c(d90.j1.class);
        ArrayList arrayList = this.D;
        com.tencent.mm.ui.contact.i0 i0Var = new com.tencent.mm.ui.contact.i0();
        ((c90.z0) j1Var).getClass();
        return new com.tencent.mm.ui.contact.h0(this, arrayList, true, false, i0Var);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public n4 R6() {
        return new e5(this, this.D, false, this.B);
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public int[] U6() {
        return new int[]{131072};
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public String X6() {
        String string = getString(R.string.l4i);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0053  */
    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y6(android.widget.AdapterView r2, android.view.View r3, int r4, long r5) {
        /*
            r1 = this;
            android.widget.ListView r2 = r1.f193522e
            int r2 = r2.getHeaderViewsCount()
            int r4 = r4 - r2
            if (r4 >= 0) goto La
            return
        La:
            com.tencent.mm.ui.contact.o4 r2 = r1.S6()
            com.tencent.mm.ui.contact.item.d r2 = r2.getItem(r4)
            if (r2 != 0) goto L15
            return
        L15:
            r3 = 2
            int r5 = r2.f193910a
            if (r5 == r3) goto L1b
            return
        L1b:
            java.lang.String r2 = r2.f193927r
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            r5 = 0
            if (r3 == 0) goto L38
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "empty username selected at "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MicroMsg.RealnameVerifySelectGuardianUI"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r5)
            return
        L38:
            android.content.Intent r3 = r1.getIntent()
            java.lang.String r4 = "under_age_msg_preview_text"
            java.lang.String r3 = r3.getStringExtra(r4)
            if (r3 == 0) goto L53
            int r4 = r3.length()
            if (r4 <= 0) goto L4d
            r4 = 1
            goto L4e
        L4d:
            r4 = 0
        L4e:
            if (r4 == 0) goto L51
            r5 = r3
        L51:
            if (r5 != 0) goto L76
        L53:
            androidx.appcompat.app.AppCompatActivity r3 = r1.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "["
            r4.<init>(r5)
            r5 = 2131780664(0x7f106438, float:1.919292E38)
            java.lang.String r3 = r3.getString(r5)
            r4.append(r3)
            r3 = 93
            r4.append(r3)
            java.lang.String r5 = r4.toString()
        L76:
            kotlin.jvm.internal.o.d(r5)
            java.lang.Class<qo4.o1> r3 = qo4.o1.class
            bv4.m r3 = bv4.n0.c(r3)
            qo4.o1 r3 = (qo4.o1) r3
            androidx.appcompat.app.AppCompatActivity r4 = r1.getContext()
            r6 = 2131756283(0x7f1004fb, float:1.914347E38)
            java.lang.String r6 = r1.getString(r6)
            com.tencent.mm.plugin.wallet_core.id_verify.e0 r0 = new com.tencent.mm.plugin.wallet_core.id_verify.e0
            r0.<init>(r1, r2)
            xp4.j1 r3 = (xp4.j1) r3
            r3.getClass()
            xp4.h1 r3 = new xp4.h1
            r3.<init>(r4)
            r3.l(r2)
            r3.i(r5)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r3.g(r2)
            r3.f425981d = r6
            r3.a(r0)
            com.tencent.mm.ui.widget.dialog.g0 r2 = r3.f425980c
            r2.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.wallet_core.id_verify.RealnameVerifySelectGuardianUI.Y6(android.widget.AdapterView, android.view.View, int, long):void");
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean c7() {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.MMBaseSelectContactUI
    public boolean d7() {
        return true;
    }
}
