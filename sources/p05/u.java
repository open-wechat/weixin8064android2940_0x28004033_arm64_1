package p05;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import bu0.x2;
import bu0.z;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.bizchat.BizChatConversationUI;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import com.tencent.mm.ui.conversation.p7;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import lv0.b0;
import nt0.n8;
import s53.h0;
import wq4.f56;
import wq4.f65;
import wq4.g56;
import wq4.mc4;
import yt.u2;

/* loaded from: classes7.dex */
public class u implements v, u0 {

    /* renamed from: d, reason: collision with root package name */
    public final BaseConversationUI f323635d;

    /* renamed from: e, reason: collision with root package name */
    public final String f323636e;

    /* renamed from: f, reason: collision with root package name */
    public r3 f323637f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f323638g = false;

    /* renamed from: h, reason: collision with root package name */
    public final t f323639h = new t(this);

    public u(BaseConversationUI baseConversationUI, String str) {
        this.f323635d = baseConversationUI;
        this.f323636e = str;
    }

    @Override // p05.v
    public boolean a(View view, Point point, int i16, long j16, p7 p7Var) throws Resources.NotFoundException {
        t tVar = this.f323639h;
        tVar.f323631d = new o55.r(tVar.f323634g.f323635d);
        tVar.f323632e = new s(tVar);
        int i17 = point.x;
        int i18 = point.y;
        p3 p3Var = p7Var.f195086c;
        tVar.getClass();
        if (p3Var == null) {
            return true;
        }
        tVar.f323633f = p3Var.l1();
        tVar.f323631d.g(view, i16, j16, tVar, tVar.f323632e, i17, i18);
        return true;
    }

    @Override // p05.v
    public void b(p7 p7Var) {
        p3 p3Var = p7Var.f195086c;
        if (p3Var == null) {
            return;
        }
        u2 u2Var = (u2) n0.c(u2.class);
        String strL1 = p3Var.l1();
        ((xt.o) u2Var).getClass();
        boolean zF = z.f(strL1);
        BaseConversationUI baseConversationUI = this.f323635d;
        if (zF) {
            Intent intent = new Intent(baseConversationUI, (Class<?>) BizChatConversationUI.class);
            intent.putExtra("Contact_User", p3Var.l1());
            intent.putExtra("biz_chat_from_scene", 7);
            intent.addFlags(67108864);
            BaseConversationUI baseConversationUI2 = this.f323635d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(baseConversationUI2, arrayList.toArray(), "com/tencent/mm/ui/conversation/presenter/EnterpriseConversationPresenter", "onItemClick", "(Lcom/tencent/mm/ui/conversation/MergeBizChatConversationAdapter$BizChatConversationHolder;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            baseConversationUI2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(baseConversationUI2, "com/tencent/mm/ui/conversation/presenter/EnterpriseConversationPresenter", "onItemClick", "(Lcom/tencent/mm/ui/conversation/MergeBizChatConversationAdapter$BizChatConversationHolder;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (!z.k(p3Var.l1())) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("key_is_biz_chat", false);
            baseConversationUI.startChatting(p3Var.l1(), bundle, true);
            c(z.b(p3Var.l1()), 1, p3Var.g1());
            return;
        }
        vj.o oVarB = z.b(p3Var.l1());
        String strI0 = oVarB == null ? null : oVarB.I0();
        if (strI0 == null) {
            strI0 = "";
        }
        Intent intent2 = new Intent();
        intent2.putExtra("rawUrl", strI0);
        intent2.putExtra("useJs", true);
        intent2.putExtra("srcUsername", p3Var.l1());
        intent2.putExtra("bizofstartfrom", "enterpriseHomeSubBrand");
        intent2.putExtra("geta8key_scene", 51);
        intent2.addFlags(67108864);
        oq4.l.j(baseConversationUI, "webview", ".ui.tools.WebViewUI", intent2, null);
        c(oVarB, 2, p3Var.g1());
    }

    public final void c(vj.o oVar, int i16, int i17) {
        bu0.m mVarX0 = x2.Ia().x0(this.f323636e);
        g0.INSTANCE.c(14507, Long.valueOf(mVarX0 != null ? mVarX0.field_wwCorpId : 0L), Long.valueOf(oVar != null ? oVar.F0() : 0L), Long.valueOf(mVarX0 != null ? mVarX0.field_wwUserVid : 0L), 1, Integer.valueOf(i17 > 0 ? 1 : 2), Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        f65 f65Var;
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.protobuf.f fVar2;
        r3 r3Var = this.f323637f;
        if (r3Var != null && r3Var.isShowing()) {
            this.f323637f.dismiss();
        }
        if (i16 == 0 && i17 == 0 && n1Var.getType() == 1394) {
            g56 g56Var = null;
            com.tencent.mm.modelbase.o oVar = ((vf3.f) n1Var).f381399e;
            f56 f56Var = (oVar == null || (fVar2 = oVar.f66620a.f66594a) == null) ? null : (f56) fVar2;
            if (oVar != null && (fVar = oVar.f66621b.f66604a) != null) {
                g56Var = (g56) fVar;
            }
            if (g56Var == null || (f65Var = g56Var.f399650d) == null || f65Var.f398833d != 0) {
                if (g56Var == null || g56Var.f399650d == null) {
                    m2.s("EnterpriseConversationPresenter", "chuangchen onSceneEnd type:%s, err:resp == null", Integer.valueOf(n1Var.getType()));
                    return;
                } else {
                    m2.s("EnterpriseConversationPresenter", "chuangchen onSceneEnd type:%s, err:code:%s", Integer.valueOf(n1Var.getType()), Integer.valueOf(g56Var.f399650d.f398833d));
                    return;
                }
            }
            if (f56Var.f398809e) {
                vj.o oVarB = z.b(f56Var.f398808d);
                oVarB.field_brandFlag |= 1;
                mc4 mc4Var = new mc4();
                mc4Var.f404841d = oVarB.field_brandFlag;
                mc4Var.f404842e = f56Var.f398808d;
                ((b0) n8.b().x()).f(new h0(47, mc4Var));
                x2.Ka().update(oVarB, new String[0]);
                ((q3) n8.b().s()).k(oVarB.field_username);
                if (((q3) n8.b().s()).u(oVarB.field_enterpriseFather) <= 0) {
                    ((q3) n8.b().s()).k(oVarB.field_enterpriseFather);
                } else {
                    n8.b().l().b(oVarB.field_enterpriseFather);
                }
            }
        }
    }
}
