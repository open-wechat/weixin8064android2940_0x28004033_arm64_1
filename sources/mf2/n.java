package mf2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberFanListUI;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.a82;
import wq4.au0;
import wq4.eu0;

/* loaded from: classes2.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberFanListUI f304813d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(FinderMemberFanListUI finderMemberFanListUI) {
        super(2);
        this.f304813d = finderMemberFanListUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean z16;
        FinderContact finderContact;
        String string;
        eu0 msgInfo;
        String nickname;
        String headUrl;
        String signature;
        String string2;
        String string3;
        String string4;
        eu0 msgInfo2;
        String wx_username_v5;
        au0 extInfo;
        au0 extInfo2;
        au0 extInfo3;
        au0 extInfo4;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g((View) obj, "<anonymous parameter 0>");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (!z16) {
            FinderMemberFanListUI finderMemberFanListUI = this.f304813d;
            Object obj3 = finderMemberFanListUI.f114471u.f304779e.get(iIntValue);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            a82 a82Var = (a82) obj3;
            Intent intent = new Intent();
            FinderContact finderContact2 = a82Var.f394520d;
            String str = "";
            if ((finderContact2 == null || (string = finderContact2.getUsername()) == null) && ((finderContact = a82Var.f394520d) == null || (msgInfo = finderContact.getMsgInfo()) == null || (string = msgInfo.getString(0)) == null)) {
                string = "";
            }
            intent.putExtra("Username", string);
            FinderContact finderContact3 = a82Var.f394520d;
            if (finderContact3 == null || (nickname = finderContact3.getNickname()) == null) {
                nickname = "";
            }
            intent.putExtra("Nickname", nickname);
            FinderContact finderContact4 = a82Var.f394520d;
            if (finderContact4 == null || (headUrl = finderContact4.getHeadUrl()) == null) {
                headUrl = "";
            }
            intent.putExtra("Avatar", headUrl);
            FinderContact finderContact5 = a82Var.f394520d;
            if (finderContact5 == null || (signature = finderContact5.getSignature()) == null) {
                signature = "";
            }
            intent.putExtra("Signature", signature);
            FinderContact finderContact6 = a82Var.f394520d;
            intent.putExtra("Sex", (finderContact6 == null || (extInfo4 = finderContact6.getExtInfo()) == null) ? 0 : extInfo4.getInteger(3));
            FinderContact finderContact7 = a82Var.f394520d;
            if (finderContact7 == null || (extInfo3 = finderContact7.getExtInfo()) == null || (string2 = extInfo3.getString(1)) == null) {
                string2 = "";
            }
            intent.putExtra("Province", string2);
            FinderContact finderContact8 = a82Var.f394520d;
            if (finderContact8 == null || (extInfo2 = finderContact8.getExtInfo()) == null || (string3 = extInfo2.getString(2)) == null) {
                string3 = "";
            }
            intent.putExtra("City", string3);
            FinderContact finderContact9 = a82Var.f394520d;
            if (finderContact9 == null || (extInfo = finderContact9.getExtInfo()) == null || (string4 = extInfo.getString(0)) == null) {
                string4 = "";
            }
            intent.putExtra("Country", string4);
            FinderContact finderContact10 = a82Var.f394520d;
            if (finderContact10 != null && (wx_username_v5 = finderContact10.getWx_username_v5()) != null) {
                str = wx_username_v5;
            }
            intent.putExtra("V5UserName", str);
            FinderContact finderContact11 = a82Var.f394520d;
            intent.putExtra("ContactMsgInfo", (finderContact11 == null || (msgInfo2 = finderContact11.getMsgInfo()) == null) ? null : msgInfo2.toByteArray());
            intent.putExtra("IsPoster", true);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            FinderContact finderContact12 = a82Var.f394520d;
            j0Var.Dh(finderMemberFanListUI, finderContact12 != null ? finderContact12.getUsername() : null, intent, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
