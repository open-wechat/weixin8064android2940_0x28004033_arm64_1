package p05;

import android.view.MenuItem;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.q3;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import dz0.ua;
import lv0.b0;
import nt0.b2;
import nt0.g0;
import nt0.g9;
import nt0.n8;
import s53.h0;
import tw4.e1;
import tw4.t4;
import vj.a8;
import wq4.m80;
import wq4.oh5;

/* loaded from: classes7.dex */
public class s implements t4 {

    /* renamed from: d */
    public final /* synthetic */ t f323630d;

    public s(t tVar) {
        this.f323630d = tVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        t tVar = this.f323630d;
        if (itemId == 0) {
            ((q3) n8.b().s()).k(tVar.f323633f);
            return;
        }
        if (itemId != 1) {
            if (itemId == 2) {
                u uVar = tVar.f323634g;
                String str = tVar.f323633f;
                BaseConversationUI baseConversationUI = uVar.f323635d;
                e1.z(baseConversationUI, baseConversationUI.getString(R.string.c17), "", baseConversationUI.getString(R.string.c16), baseConversationUI.getString(R.string.sg), new p(uVar, str, baseConversationUI), null);
                return;
            }
            if (itemId != 3) {
                return;
            }
            u uVar2 = tVar.f323634g;
            String str2 = tVar.f323633f;
            uVar2.getClass();
            if (((o3) n8.b().r()).n(str2, true) == null) {
                m2.e("EnterpriseConversationPresenter", "changed biz stick status failed, contact is null, talker = " + str2, null);
                return;
            } else if (((q3) n8.b().s()).M(str2)) {
                b2.y0(str2, true, true);
                return;
            } else {
                g0.a(str2, true);
                return;
            }
        }
        u uVar3 = tVar.f323634g;
        String str3 = tVar.f323633f;
        uVar3.getClass();
        if (x8.K0(str3)) {
            m2.e("EnterpriseConversationPresenter", "Delete Conversation and messages fail because username is null or nil.", null);
            return;
        }
        i8 i8VarR7 = ((k8) n8.b().v()).r7(str3);
        m80 m80Var = new m80();
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str3 == null ? "" : str3;
        oh5Var.f406578e = true;
        m80Var.f404751d = oh5Var;
        m80Var.f404753f = i8VarR7.P0();
        ((b0) n8.b().x()).f(new h0(8, m80Var));
        uVar3.f323638g = false;
        BaseConversationUI baseConversationUI2 = uVar3.f323635d;
        g9.h(str3, new r(uVar3, e1.P(baseConversationUI2, baseConversationUI2.getString(R.string.yv), baseConversationUI2.getString(R.string.zq), true, true, new q(uVar3))));
        ((o90.e) ((p90.j) n0.c(p90.j.class))).getClass();
        h1.L(str3, 15);
        ((q3) n8.b().s()).k(str3);
        n8.b().l().b(x2.Ka().g1(str3).field_enterpriseFather);
        ((ua) ((a8) n0.c(a8.class))).da(str3);
    }
}
