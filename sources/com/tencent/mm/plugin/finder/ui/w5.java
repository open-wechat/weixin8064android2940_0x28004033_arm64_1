package com.tencent.mm.plugin.finder.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.au0;
import wq4.eu0;
import wq4.gx0;

/* loaded from: classes2.dex */
public abstract class w5 {
    public static final com.tencent.mm.plugin.finder.view.w2 a(gx0 fansContact, Context context, di5.l lVar) {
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
        kotlin.jvm.internal.o.g(fansContact, "fansContact");
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent = new Intent();
        FinderContact finderContact2 = (FinderContact) fansContact.getCustom(0);
        String str = "";
        if ((finderContact2 == null || (string = finderContact2.getUsername()) == null) && ((finderContact = (FinderContact) fansContact.getCustom(0)) == null || (msgInfo = finderContact.getMsgInfo()) == null || (string = msgInfo.getString(0)) == null)) {
            string = "";
        }
        intent.putExtra("Username", string);
        FinderContact finderContact3 = (FinderContact) fansContact.getCustom(0);
        if (finderContact3 == null || (nickname = finderContact3.getNickname()) == null) {
            nickname = "";
        }
        intent.putExtra("Nickname", nickname);
        FinderContact finderContact4 = (FinderContact) fansContact.getCustom(0);
        if (finderContact4 == null || (headUrl = finderContact4.getHeadUrl()) == null) {
            headUrl = "";
        }
        intent.putExtra("Avatar", headUrl);
        FinderContact finderContact5 = (FinderContact) fansContact.getCustom(0);
        if (finderContact5 == null || (signature = finderContact5.getSignature()) == null) {
            signature = "";
        }
        intent.putExtra("Signature", signature);
        FinderContact finderContact6 = (FinderContact) fansContact.getCustom(0);
        intent.putExtra("Sex", (finderContact6 == null || (extInfo4 = finderContact6.getExtInfo()) == null) ? 0 : extInfo4.getInteger(3));
        FinderContact finderContact7 = (FinderContact) fansContact.getCustom(0);
        if (finderContact7 == null || (extInfo3 = finderContact7.getExtInfo()) == null || (string2 = extInfo3.getString(1)) == null) {
            string2 = "";
        }
        intent.putExtra("Province", string2);
        FinderContact finderContact8 = (FinderContact) fansContact.getCustom(0);
        if (finderContact8 == null || (extInfo2 = finderContact8.getExtInfo()) == null || (string3 = extInfo2.getString(2)) == null) {
            string3 = "";
        }
        intent.putExtra("City", string3);
        FinderContact finderContact9 = (FinderContact) fansContact.getCustom(0);
        if (finderContact9 == null || (extInfo = finderContact9.getExtInfo()) == null || (string4 = extInfo.getString(0)) == null) {
            string4 = "";
        }
        intent.putExtra("Country", string4);
        if (fansContact.getInteger(4) == 0) {
            intent.putExtra("Action", 1);
        }
        intent.putExtra("FansId", fansContact.getString(2));
        FinderContact finderContact10 = (FinderContact) fansContact.getCustom(0);
        if (finderContact10 != null && (wx_username_v5 = finderContact10.getWx_username_v5()) != null) {
            str = wx_username_v5;
        }
        intent.putExtra("V5UserName", str);
        FinderContact finderContact11 = (FinderContact) fansContact.getCustom(0);
        intent.putExtra("ContactMsgInfo", (finderContact11 == null || (msgInfo2 = finderContact11.getMsgInfo()) == null) ? null : msgInfo2.toByteArray());
        intent.putExtra("IsPoster", true);
        return ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Dh(context, fansContact.getString(5), intent, 1, lVar);
    }
}
