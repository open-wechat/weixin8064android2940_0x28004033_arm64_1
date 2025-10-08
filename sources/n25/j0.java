package n25;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.api.q6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.feature.emoji.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import wq4.fa0;

/* loaded from: classes7.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f308471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f308472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qn4.c f308473f;

    public j0(k0 k0Var, Context context, qn4.c cVar) {
        this.f308471d = k0Var;
        this.f308472e = context;
        this.f308473f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strQ;
        String strK;
        String strK2;
        String strM;
        String iconUrl;
        String strK3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ChattingUrlView$onUpdateViewModel$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f308472e;
        kotlin.jvm.internal.o.f(context, "$context");
        this.f308471d.getClass();
        bn4.b bVarM = this.f308473f.m();
        if (bVarM != null) {
            int i16 = bVarM.f437858d;
            int integer = bVarM.getInteger(i16 + 6);
            strQ = "";
            int i17 = bVarM.f17155e;
            if (integer == 15) {
                ym4.e eVar = (ym4.e) bVarM.getCustom(i17 + 19);
                if (eVar != null && (strK = eVar.k()) != null) {
                    strQ = strK;
                }
                if (TextUtils.isEmpty(strQ)) {
                    strQ = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).Q(bVarM.getString(i16 + 9));
                    kotlin.jvm.internal.o.f(strQ, "getProductIdByUrl(...)");
                }
                if (TextUtils.isEmpty(strQ)) {
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", bVarM.getString(i16 + 9));
                    intent.putExtra("showShare", false);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                } else {
                    boolean z16 = x8.f182599a;
                    vj.c0 c0Var = new vj.c0(strQ);
                    c0Var.f383170a = 22;
                    c0Var.f383223f = 122;
                    p6 p6Var = (p6) bv4.n0.c(p6.class);
                    if (p6Var == null) {
                        m2.e("MicroMsg.ForwardChattingItemClickHelper", "emoticon liteapp service not found", null);
                    } else {
                        ((t3) p6Var).aa(context, c0Var);
                    }
                }
            } else if (integer == 25) {
                int i18 = i17 + 20;
                ym4.b bVar = (ym4.b) bVarM.getCustom(i18);
                int iO = bVar != null ? bVar.o() : 0;
                ym4.b bVar2 = (ym4.b) bVarM.getCustom(i18);
                if (bVar2 == null || (strK2 = bVar2.k()) == null) {
                    strK2 = "";
                }
                ym4.b bVar3 = (ym4.b) bVarM.getCustom(i18);
                if (bVar3 == null || (strM = bVar3.m()) == null) {
                    strM = "";
                }
                if (iO != 0) {
                    vj.v vVar = new vj.v();
                    String string = bVarM.getString(i16 + 9);
                    boolean z17 = x8.f182599a;
                    vVar.f383027s = string != null ? string : "";
                    vVar.f383014f = x8.q1(Integer.valueOf(iO));
                    vVar.f383017i = strK2;
                    vVar.f383023o = strM;
                    vVar.f383170a = 22;
                    vVar.f383022n = true;
                    vVar.f383171b = true;
                    vVar.f383030v = true;
                    q6 q6Var = (q6) bv4.n0.c(q6.class);
                    if (q6Var == null) {
                        m2.e("MicroMsg.ForwardChattingItemClickHelper", "emoticon page service not found", null);
                    } else {
                        ((v3) q6Var).aa(context, vVar);
                    }
                }
            } else if (integer != 97) {
                String string2 = bVarM.getString(i16 + 9);
                if (x8.K0(string2)) {
                    m2.e("MicroMsg.ForwardChattingItemClickHelper", "open Url but url is Empty: " + bVarM.toXml(), null);
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("rawUrl", string2);
                    intent2.putExtra("showShare", false);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent2, null);
                }
            } else {
                String string3 = bVarM.getString(i16 + 2);
                if (string3 == null) {
                    string3 = "";
                }
                String string4 = bVarM.getString(i16 + 3);
                if (string4 == null) {
                    string4 = "";
                }
                int i19 = i17 + 21;
                ym4.d dVar = (ym4.d) bVarM.getCustom(i19);
                if (dVar == null || (iconUrl = dVar.getIconUrl()) == null) {
                    iconUrl = "";
                }
                ym4.d dVar2 = (ym4.d) bVarM.getCustom(i19);
                if (dVar2 != null && (strK3 = dVar2.k()) != null) {
                    strQ = strK3;
                }
                if (x8.K0(strQ)) {
                    m2.j("MicroMsg.ForwardChattingItemClickHelper", "setKey is null.", null);
                } else {
                    fa0 fa0Var = new fa0();
                    fa0Var.f398914d = strQ;
                    fa0Var.f398916f = string3;
                    fa0Var.f398917g = string4;
                    fa0Var.f398915e = iconUrl;
                    vj.a0 a0Var = new vj.a0(fa0Var);
                    p6 p6Var2 = (p6) bv4.n0.c(p6.class);
                    if (p6Var2 == null) {
                        m2.e("MicroMsg.ForwardChattingItemClickHelper", "unable to get emoticon liteapp feature service", null);
                    } else {
                        ((t3) p6Var2).aa(context, a0Var);
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ChattingUrlView$onUpdateViewModel$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
