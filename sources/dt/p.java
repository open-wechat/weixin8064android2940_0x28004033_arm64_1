package dt;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingCardMvvmView;
import r53.i3;
import vj.w6;

/* loaded from: classes7.dex */
public final class p extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.e eVar = new ju0.e();
        rn4.a aVarE = ct.a.e(item);
        eVar.f284174d = aVarE;
        eVar.f284175e = R.drawable.f38815d34;
        eVar.f284177g = new n(this, item);
        String strA = aVarE.A();
        if (strA == null || wk5.n0.K(strA)) {
            strA = aVarE.m();
            if (strA == null || wk5.n0.K(strA)) {
                strA = aVarE.o();
            }
        }
        if (strA != null) {
            eVar.f284176f = new o(strA);
        }
        mvvmView.setViewModel(eVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        b8 b8VarI = b8.i(ct.a.e(item).toXml());
        String str = b8VarI.f183259a;
        String str2 = b8VarI.f183260b;
        if (i9.SessionOa.k(view.getContext(), null)) {
            d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true);
            kotlin.jvm.internal.o.f(d3VarN, "get(...)");
            if (((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode()) {
                int iD3 = ((l44.a0) bv4.n0.c(l44.a0.class)).D3();
                boolean zE4 = d3.E4(str);
                if (iD3 == 0 && !d3VarN.u2()) {
                    ((l44.a0) bv4.n0.c(l44.a0.class)).b8(view.getContext());
                    ((w6) rg0.j1.s(w6.class)).r3(zE4 ? 2 : 1, str, str2);
                    return;
                } else if (iD3 == 2) {
                    ((l44.a0) bv4.n0.c(l44.a0.class)).b8(view.getContext());
                    ((w6) rg0.j1.s(w6.class)).r3(zE4 ? 2 : 1, str, str2);
                    return;
                }
            }
            Intent intent = new Intent();
            intent.putExtra("Contact_User", b8VarI.f183259a);
            intent.putExtra("Contact_Alias", b8VarI.f183261c);
            intent.putExtra("Contact_Nick", b8VarI.f183260b);
            intent.putExtra("Contact_QuanPin", b8VarI.f183262d);
            intent.putExtra("Contact_PyInitial", b8VarI.f183263e);
            intent.putExtra("Contact_Uin", b8VarI.f183268j);
            intent.putExtra("Contact_Mobile_MD5", b8VarI.f183266h);
            intent.putExtra("Contact_full_Mobile_MD5", b8VarI.f183267i);
            intent.putExtra("Contact_QQNick", b8VarI.g());
            intent.putExtra("User_From_Fmessage", false);
            intent.putExtra("Contact_Scene", b8VarI.f183265g);
            intent.putExtra("Contact_FMessageCard", true);
            intent.putExtra("Contact_RemarkName", b8VarI.f183270l);
            intent.putExtra("Contact_VUser_Info_Flag", b8VarI.f183275q);
            intent.putExtra("Contact_VUser_Info", b8VarI.f183276r);
            intent.putExtra("Contact_BrandIconURL", b8VarI.f183277s);
            intent.putExtra("Contact_Province", b8VarI.f());
            intent.putExtra("Contact_City", b8VarI.b());
            intent.putExtra("Contact_Sex", b8VarI.f183273o);
            intent.putExtra("Contact_Signature", b8VarI.f183274p);
            intent.putExtra("Contact_ShowUserName", false);
            intent.putExtra("Contact_KSnsIFlag", 0);
            oq4.l.n(view.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", intent, 1);
        }
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingCardMvvmView chattingCardMvvmView = new ChattingCardMvvmView(context, null, 0, 6, null);
        chattingCardMvvmView.setId(R.id.tr_);
        containerView.addView(chattingCardMvvmView, -2, -2);
    }
}
