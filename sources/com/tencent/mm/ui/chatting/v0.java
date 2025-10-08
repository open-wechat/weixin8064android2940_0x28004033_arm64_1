package com.tencent.mm.ui.chatting;

import android.app.ProgressDialog;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.viewitems.gt;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class v0 implements View.OnClickListener, com.tencent.mm.pluginsdk.model.app.f3, com.tencent.mm.modelbase.u0 {

    /* renamed from: f */
    public static final String f190245f = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fy9) + "/mp/readtemplate?t=wxm-appmsg-inform&bizusername=%s&tid=%s&mid=%s&mtime=%s&scene=%s#wechat_redirect";

    /* renamed from: d */
    public ProgressDialog f190246d;

    /* renamed from: e */
    public final nx4.c f190247e;

    public v0(nx4.c cVar) {
        this.f190247e = cVar;
    }

    public static void b(v0 v0Var, com.tencent.mm.modelbase.n1 n1Var) {
        v0Var.getClass();
        nt0.n8.e().g(n1Var);
        nx4.c cVar = v0Var.f190247e;
        v0Var.f190246d = tw4.e1.P(cVar.g(), cVar.q().getString(R.string.yv), cVar.q().getString(R.string.zq), true, true, new u0(v0Var, n1Var));
    }

    @Override // com.tencent.mm.pluginsdk.model.app.f3
    public void a(int i16, int i17, String str, com.tencent.mm.pluginsdk.model.app.p3 p3Var) {
        ProgressDialog progressDialog = this.f190246d;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f190246d.dismiss();
            this.f190246d = null;
        }
        com.tencent.mm.pluginsdk.model.app.l5.da().a(2, this);
        nx4.c cVar = this.f190247e;
        if (i16 == 0 && i17 == 0) {
            tw4.e1.S(cVar.g(), cVar.q().getString(R.string.foy));
        } else {
            if (com.tencent.mm.ui.ic.a(cVar.g(), i16, i17, str, 4)) {
                return;
            }
            co.a.makeText(cVar.g(), cVar.q().getString(R.string.fn4, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/AppSpamClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSpamClickListener", "onClick tag is null", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/AppSpamClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean z16 = view.getTag() instanceof gt;
        nx4.c cVar = this.f190247e;
        if (z16) {
            gt gtVar = (gt) view.getTag();
            if (gtVar == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSpamClickListener", "ItemDataTag is null", null);
                ie0.a.h(this, "com/tencent/mm/ui/chatting/AppSpamClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            String str = gtVar.f191165w.f347415d;
            boolean z17 = false;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSpamClickListener", "appId is null or nil", null);
            } else {
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                if (com.tencent.mm.pluginsdk.model.app.w.i(str, false, false) == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSpamClickListener", "get null appinfo : appid = " + str, null);
                } else {
                    z17 = true;
                }
            }
            if (!z17) {
                ie0.a.h(this, "com/tencent/mm/ui/chatting/AppSpamClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            com.tencent.mm.pluginsdk.model.app.f fVarDa = com.tencent.mm.pluginsdk.model.app.l5.da();
            fVarDa.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.pluginsdk.model.app.g(fVarDa, 2, this));
            int i16 = cVar.B() ? 2 : 1;
            String strV = cVar.v();
            if (com.tencent.mm.storage.d3.E4(strV)) {
                strV = nt0.g9.s(gtVar.f180291a.j());
            }
            rn0.q qVar = gtVar.f191165w;
            tw4.e1.z(cVar.g(), cVar.q().getString(R.string.w3), cVar.q().getString(R.string.w4), cVar.q().getString(R.string.bt), cVar.q().getString(R.string.hux), new s0(this, qVar, strV, i16), new t0(this, qVar, strV, i16));
        } else if (view.getTag() instanceof b6) {
            b6 b6Var = (b6) view.getTag();
            if (b6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSpamClickListener", "TemplateItemDataTag is null", null);
                ie0.a.h(this, "com/tencent/mm/ui/chatting/AppSpamClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(b6Var.f186852b) || b6Var.f186853c == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppSpamClickListener", "wrong args, tag is null ? ", Boolean.FALSE);
            } else {
                tw4.e1.h(cVar.g(), null, new String[]{cVar.q().getString(R.string.ju3), cVar.q().getString(R.string.ju4), cVar.q().getString(R.string.sg)}, null, true, new r0(this, b6Var));
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/AppSpamClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ProgressDialog progressDialog = this.f190246d;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f190246d.dismiss();
            this.f190246d = null;
        }
        nt0.n8.e().s(i51.c.CTRL_INDEX, this);
        nx4.c cVar = this.f190247e;
        if (i16 == 0 && i17 == 0) {
            tw4.e1.S(cVar.g(), cVar.q().getString(R.string.foy));
        } else {
            co.a.makeText(cVar.g(), cVar.q().getString(R.string.ju5, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        }
    }
}
