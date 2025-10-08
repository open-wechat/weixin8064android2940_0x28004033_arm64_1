package xw4;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;
import wq4.mi;
import wq4.ni;
import xp4.c2;
import xp4.t1;

/* loaded from: classes7.dex */
public class x0 implements c2 {

    /* renamed from: a */
    public final /* synthetic */ BizChatroomInfoUI f428131a;

    public x0(BizChatroomInfoUI bizChatroomInfoUI) {
        this.f428131a = bizChatroomInfoUI;
    }

    @Override // xp4.c2
    public void a(ViewGroup viewGroup, View view, int i16) {
        cu0.a0 a0Var;
        int i17 = BizChatroomInfoUI.I;
        BizChatroomInfoUI bizChatroomInfoUI = this.f428131a;
        ContactListExpandPreference contactListExpandPreference = bizChatroomInfoUI.f186348h;
        zw.f fVar = contactListExpandPreference.L;
        if (((fVar == null || !((t1) fVar).f426119f.g(i16)) ? null : ((t1) contactListExpandPreference.L).f426119f.getItem(i16)) instanceof cu0.a0) {
            ContactListExpandPreference contactListExpandPreference2 = bizChatroomInfoUI.f186348h;
            zw.f fVar2 = contactListExpandPreference2.L;
            a0Var = (cu0.a0) ((fVar2 == null || !((t1) fVar2).f426119f.g(i16)) ? null : ((t1) contactListExpandPreference2.L).f426119f.getItem(i16));
        } else {
            a0Var = null;
        }
        if (a0Var == null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(a0Var == null);
            m2.s("MicroMsg.BizChatroomInfoUI", "onItemNormalClick userInfo == null:%s", objArr);
            return;
        }
        m2.j("MicroMsg.BizChatroomInfoUI", "onItemNormalClick field_userId:%s", a0Var.field_userId);
        String str = a0Var.field_userId;
        ni niVar = new ni();
        mi miVar = new mi();
        miVar.f404916d = str;
        niVar.f405662d.add(miVar);
        bizChatroomInfoUI.O6(null, niVar);
    }

    @Override // xp4.c2
    public void b(ViewGroup viewGroup, View view, int i16) {
    }

    @Override // xp4.c2
    public void c(ViewGroup viewGroup, View view, int i16) {
        int i17 = BizChatroomInfoUI.I;
        BizChatroomInfoUI bizChatroomInfoUI = this.f428131a;
        bizChatroomInfoUI.getClass();
        Intent intent = new Intent();
        if (!bizChatroomInfoUI.f186358u) {
            cu0.a0 a0Var = bizChatroomInfoUI.A;
            if (a0Var == null || x8.K0(a0Var.field_addMemberUrl)) {
                m2.s("MicroMsg.BizChatroomInfoUI", "dealAddMemberBtn: addMemberUrl is null", null);
                co.a.makeText(bizChatroomInfoUI, bizChatroomInfoUI.getString(R.string.ao1), 0).show();
                return;
            }
            intent.putExtra("rawUrl", bizChatroomInfoUI.A.field_addMemberUrl);
        } else {
            if (x8.K0(bizChatroomInfoUI.f186363z.field_addMemberUrl)) {
                m2.s("MicroMsg.BizChatroomInfoUI", "dealAddMemberBtn: addMemberUrl is null", null);
                co.a.makeText(bizChatroomInfoUI, bizChatroomInfoUI.getString(R.string.ao1), 0).show();
                return;
            }
            intent.putExtra("rawUrl", bizChatroomInfoUI.f186363z.field_addMemberUrl);
        }
        intent.putExtra("useJs", true);
        oq4.l.n(bizChatroomInfoUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, 1);
    }

    @Override // xp4.c2
    public void d(ViewGroup viewGroup, View view, int i16) {
        ContactListExpandPreference contactListExpandPreference = this.f428131a.f186348h;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.V();
        }
    }

    @Override // xp4.c2
    public void e(ViewGroup viewGroup, View view, int i16) {
        cu0.a0 a0Var;
        BizChatroomInfoUI bizChatroomInfoUI = this.f428131a;
        ContactListExpandPreference contactListExpandPreference = bizChatroomInfoUI.f186348h;
        zw.f fVar = contactListExpandPreference.L;
        if (((fVar == null || !((t1) fVar).f426119f.g(i16)) ? null : ((t1) contactListExpandPreference.L).f426119f.getItem(i16)) instanceof cu0.a0) {
            ContactListExpandPreference contactListExpandPreference2 = bizChatroomInfoUI.f186348h;
            zw.f fVar2 = contactListExpandPreference2.L;
            a0Var = (cu0.a0) ((fVar2 == null || !((t1) fVar2).f426119f.g(i16)) ? null : ((t1) contactListExpandPreference2.L).f426119f.getItem(i16));
        } else {
            a0Var = null;
        }
        if (a0Var == null || x8.K0(a0Var.field_profileUrl)) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(a0Var == null);
            m2.s("MicroMsg.BizChatroomInfoUI", "onItemNormalClick userInfo == null:%s", objArr);
        } else {
            m2.j("MicroMsg.BizChatroomInfoUI", "onItemNormalClick Url:%s", a0Var.field_profileUrl);
            x2.ma().i(a0Var.field_userId, a0Var.field_brandUserName, bizChatroomInfoUI);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", a0Var.field_profileUrl);
            intent.putExtra("useJs", true);
            oq4.l.j(bizChatroomInfoUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }
}
