package q12;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.au0;

/* loaded from: classes9.dex */
public abstract class d {
    public static final c a(FinderContact finderContact) {
        o.g(finderContact, "<this>");
        String username = finderContact.getUsername();
        if (username == null) {
            username = "";
        }
        c cVar = new c(username);
        cVar.field_username = finderContact.getUsername();
        cVar.field_nickname = finderContact.getNickname();
        cVar.field_signature = finderContact.getSignature();
        cVar.field_avatarUrl = finderContact.getHeadUrl();
        cVar.field_coverUrl = finderContact.getCoverUrl();
        cVar.field_liveCoverImgUrl = finderContact.getLiveCoverImgUrl();
        au0 extInfo = finderContact.getExtInfo();
        cVar.field_sex = extInfo != null ? extInfo.getInteger(3) : 0;
        cVar.field_seq = finderContact.getSeq();
        cVar.field_extFlag = finderContact.getExtFlag();
        cVar.field_contact_user_flag = finderContact.getUser_flag();
        cVar.field_spamStatus = finderContact.getSpamStatus();
        cVar.field_authInfo = finderContact.getAuthInfo();
        au0 extInfo2 = finderContact.getExtInfo();
        cVar.field_country = extInfo2 != null ? extInfo2.getString(0) : null;
        au0 extInfo3 = finderContact.getExtInfo();
        cVar.field_province = extInfo3 != null ? extInfo3.getString(1) : null;
        au0 extInfo4 = finderContact.getExtInfo();
        cVar.field_city = extInfo4 != null ? extInfo4.getString(2) : null;
        cVar.field_liveInfo = finderContact.getLive_info();
        cVar.field_originalInfo = finderContact.getOriginalInfo();
        m2.j("FinderAccount", "[toFinderAccount] " + finderContact, null);
        return cVar;
    }
}
