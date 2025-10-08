package b32;

import com.tencent.mm.feature.chatbot.IChatBotAgreement$AgreementInfo;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import wq4.du0;
import wq4.ei;
import wq4.g71;
import wq4.ir0;
import wq4.jr0;
import wq4.mj;
import wq4.nr0;

/* loaded from: classes9.dex */
public abstract class d {
    public static final mj a(s1 s1Var, boolean z16) {
        jr0 jr0Var;
        LinkedList list;
        Object next;
        nr0 nr0Var;
        LinkedList list2;
        jr0 jr0Var2;
        LinkedList list3;
        Object next2;
        nr0 nr0Var2;
        LinkedList list4;
        kotlin.jvm.internal.o.g(s1Var, "<this>");
        if (!z16) {
            int i16 = s1Var.B2;
            if ((i16 & 2) > 0 || (i16 & 4) <= 0 || (jr0Var = s1Var.field_bindInfoList) == null || (list = jr0Var.getList(0)) == null) {
                return null;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ir0) next).getInteger(0) == 1) {
                    break;
                }
            }
            ir0 ir0Var = (ir0) next;
            if (ir0Var == null || (nr0Var = (nr0) ir0Var.getCustom(1)) == null || (list2 = nr0Var.getList(0)) == null) {
                return null;
            }
            return (mj) ph5.n0.X(list2);
        }
        int i17 = s1Var.field_user_mode;
        if (!(i17 == 2 || i17 == 1)) {
            s1Var = null;
        }
        if (s1Var == null || (jr0Var2 = s1Var.field_bindInfoList) == null || (list3 = jr0Var2.getList(0)) == null) {
            return null;
        }
        Iterator it5 = list3.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            if (((ir0) next2).getInteger(0) == 1) {
                break;
            }
        }
        ir0 ir0Var2 = (ir0) next2;
        if (ir0Var2 == null || (nr0Var2 = (nr0) ir0Var2.getCustom(1)) == null || (list4 = nr0Var2.getList(0)) == null) {
            return null;
        }
        return (mj) ph5.n0.X(list4);
    }

    public static final mj b(FinderContact finderContact, boolean z16) {
        LinkedList<ir0> bind_info;
        Object next;
        nr0 nr0Var;
        LinkedList list;
        LinkedList<ir0> bind_info2;
        Object next2;
        nr0 nr0Var2;
        LinkedList list2;
        kotlin.jvm.internal.o.g(finderContact, "<this>");
        if (!z16) {
            if ((finderContact.getOne_time_flag() & 2) > 0 || (finderContact.getOne_time_flag() & 4) <= 0 || (bind_info = finderContact.getBind_info()) == null) {
                return null;
            }
            Iterator<T> it = bind_info.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((ir0) next).getInteger(0) == 1) {
                    break;
                }
            }
            ir0 ir0Var = (ir0) next;
            if (ir0Var == null || (nr0Var = (nr0) ir0Var.getCustom(1)) == null || (list = nr0Var.getList(0)) == null) {
                return null;
            }
            return (mj) ph5.n0.X(list);
        }
        if (!(finderContact.getUser_mode() == 2 || finderContact.getUser_mode() == 1)) {
            finderContact = null;
        }
        if (finderContact == null || (bind_info2 = finderContact.getBind_info()) == null) {
            return null;
        }
        Iterator<T> it5 = bind_info2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            if (((ir0) next2).getInteger(0) == 1) {
                break;
            }
        }
        ir0 ir0Var2 = (ir0) next2;
        if (ir0Var2 == null || (nr0Var2 = (nr0) ir0Var2.getCustom(1)) == null || (list2 = nr0Var2.getList(0)) == null) {
            return null;
        }
        return (mj) ph5.n0.X(list2);
    }

    public static /* synthetic */ mj c(s1 s1Var, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        return a(s1Var, z16);
    }

    public static final s1 d(s1 s1Var) {
        kotlin.jvm.internal.o.g(s1Var, "<this>");
        s1 s1VarB = h.f11556a.b(s1Var.O0());
        s1Var.field_retryCount = s1VarB != null ? s1VarB.field_retryCount : 0;
        return s1Var;
    }

    public static final FinderAuthInfo e(mj mjVar) {
        ei eiVar;
        if (mjVar == null || (eiVar = (ei) mjVar.getCustom(5)) == null) {
            return null;
        }
        FinderAuthInfo finderAuthInfo = new FinderAuthInfo();
        finderAuthInfo.setAuthIconType(eiVar.getInteger(0));
        finderAuthInfo.setAuthIconUrl(eiVar.getString(1));
        return finderAuthInfo;
    }

    public static final boolean f(s1 s1Var) {
        return (s1Var == null || (s1Var.field_user_flag & 1) == 0) ? false : true;
    }

    public static final s1 g(FinderContact finderContact, s1 s1Var, boolean z16) {
        String headUrl;
        String nickname;
        kotlin.jvm.internal.o.g(finderContact, "<this>");
        if (!(!x8.K0(finderContact.getUsername()))) {
            finderContact = null;
        }
        if (finderContact == null) {
            m2.e("Finder.FinderContactEx", "error FinderContact username is null " + new c4(), null);
            return new s1();
        }
        if (s1Var == null) {
            s1Var = new s1();
        }
        String username = finderContact.getUsername();
        if (username == null) {
            username = "";
        }
        s1Var.field_username = username;
        mj mjVarB = z16 ? null : b(finderContact, false);
        if (mjVarB == null || (headUrl = mjVarB.getString(2)) == null) {
            headUrl = finderContact.getHeadUrl();
        }
        if (headUrl == null) {
            headUrl = "";
        }
        s1Var.field_avatarUrl = headUrl;
        if (mjVarB == null || (nickname = mjVarB.getString(1)) == null) {
            nickname = finderContact.getNickname();
        }
        if (nickname == null) {
            nickname = "";
        }
        s1Var.field_nickname = nickname;
        String headUrl2 = finderContact.getHeadUrl();
        if (headUrl2 == null) {
            headUrl2 = "";
        }
        s1Var.field_rawAvatarUrl = headUrl2;
        String nickname2 = finderContact.getNickname();
        if (nickname2 == null) {
            nickname2 = "";
        }
        s1Var.field_rawNickname = nickname2;
        s1Var.field_version = finderContact.getSeq();
        String signature = finderContact.getSignature();
        if (signature == null) {
            signature = "";
        }
        s1Var.field_signature = signature;
        s1Var.field_follow_Flag = finderContact.getFollowFlag();
        s1Var.field_followTime = finderContact.getFollowTime();
        String coverImgUrl = finderContact.getCoverImgUrl();
        if (coverImgUrl == null) {
            coverImgUrl = "";
        }
        s1Var.field_coverImg = coverImgUrl;
        s1Var.field_spamStatus = finderContact.getSpamStatus();
        s1Var.field_authInfo = finderContact.getAuthInfo();
        s1Var.field_extInfo = finderContact.getExtInfo();
        s1Var.field_originalFlag = finderContact.getOriginalFlag();
        s1Var.field_originalEntranceFlag = finderContact.getOriginalEntranceFlag();
        s1Var.field_originalInfo = finderContact.getOriginalInfo();
        s1Var.field_extFlag = finderContact.getExtFlag();
        s1Var.field_liveCoverImg = finderContact.getLiveCoverImgUrl();
        s1Var.field_liveStatus = finderContact.getLiveStatus();
        du0 live_info = finderContact.getLive_info();
        s1Var.field_liveAnchorStatusFlag = live_info != null ? live_info.getLong(0) : 0L;
        s1Var.field_friendFollowCount = finderContact.getFriend_follow_count();
        s1Var.field_liveSwitchFlag = finderContact.getLive_info() != null ? r8.getInteger(1) : 0;
        String wx_username_v5 = finderContact.getWx_username_v5();
        s1Var.field_v5username = wx_username_v5 != null ? wx_username_v5 : "";
        s1Var.field_feedCount = finderContact.getFeedCount();
        s1Var.field_user_mode = finderContact.getUser_mode();
        jr0 jr0Var = new jr0();
        jr0Var.set(0, finderContact.getBind_info());
        s1Var.field_bindInfoList = jr0Var;
        s1Var.field_guestInfo = finderContact.getGuest_info();
        s1Var.field_coverUrl = finderContact.getCoverUrl();
        s1Var.field_coverEntranceFlag = finderContact.getCoverEntranceFlag();
        g71 g71Var = new g71();
        g71Var.set(0, finderContact.getMenu());
        s1Var.field_jumpInfoList = g71Var;
        s1Var.B2 = finderContact.getOne_time_flag();
        s1Var.field_messageStatus = finderContact.getStatus();
        s1Var.field_additionalFlag = finderContact.getAdditionalFlag();
        s1Var.field_liveRoomImg = finderContact.getLive_room_img();
        s1Var.field_user_flag = finderContact.getUser_flag();
        s1Var.field_privacyInfo = finderContact.getPrivacy_info();
        return s1Var;
    }

    public static /* synthetic */ s1 h(FinderContact finderContact, s1 s1Var, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            s1Var = null;
        }
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        return g(finderContact, s1Var, z16);
    }

    public static final FinderContact i(s1 s1Var) {
        kotlin.jvm.internal.o.g(s1Var, "<this>");
        FinderContact finderContact = new FinderContact();
        finderContact.setUsername(s1Var.O0());
        finderContact.setHeadUrl(s1Var.I0());
        finderContact.setNickname(s1Var.J0());
        finderContact.setSeq(s1Var.field_version);
        finderContact.setSignature(s1Var.field_signature);
        finderContact.setFollowFlag(s1Var.field_follow_Flag);
        finderContact.setFollowTime(s1Var.field_followTime);
        finderContact.setCoverImgUrl(s1Var.field_coverImg);
        finderContact.setAuthInfo(s1Var.field_authInfo);
        finderContact.setCoverImgUrl(s1Var.field_coverImg);
        finderContact.setSpamStatus(s1Var.field_spamStatus);
        finderContact.setExtInfo(s1Var.field_extInfo);
        finderContact.setOriginalFlag(s1Var.field_originalFlag);
        finderContact.setOriginalEntranceFlag(s1Var.field_originalEntranceFlag);
        finderContact.setOriginalInfo(s1Var.field_originalInfo);
        finderContact.setExtFlag(s1Var.field_extFlag);
        finderContact.setLiveCoverImgUrl(s1Var.field_liveCoverImg);
        finderContact.setLiveStatus(s1Var.field_liveStatus);
        du0 du0Var = new du0();
        du0Var.set(0, Long.valueOf(s1Var.field_liveAnchorStatusFlag));
        du0Var.set(1, Integer.valueOf((int) s1Var.field_liveSwitchFlag));
        finderContact.setLive_info(du0Var);
        finderContact.setFriend_follow_count(s1Var.field_friendFollowCount);
        String str = s1Var.field_v5username;
        if (str == null) {
            str = "";
        }
        finderContact.setWx_username_v5(str);
        finderContact.setUser_mode(s1Var.field_user_mode);
        jr0 jr0Var = s1Var.field_bindInfoList;
        finderContact.setBind_info(jr0Var != null ? jr0Var.getList(0) : null);
        finderContact.setGuest_info(s1Var.field_guestInfo);
        finderContact.setCoverUrl(s1Var.field_coverUrl);
        finderContact.setCoverEntranceFlag(s1Var.field_coverEntranceFlag);
        g71 g71Var = s1Var.field_jumpInfoList;
        finderContact.setMenu(g71Var != null ? g71Var.getList(0) : null);
        finderContact.setStatus(s1Var.field_messageStatus);
        finderContact.setAdditionalFlag(s1Var.field_additionalFlag);
        finderContact.setUser_flag(s1Var.field_user_flag);
        finderContact.setPrivacy_info(s1Var.field_privacyInfo);
        return finderContact;
    }

    public static final boolean j(String chatbotUsername) {
        kotlin.jvm.internal.o.g(chatbotUsername, "chatbotUsername");
        if (!kotlin.jvm.internal.o.b("wxid_wi_1d142z0zdj03", chatbotUsername)) {
            return true;
        }
        String strQ = b2.q();
        if (!wk5.i0.n("CN", strQ, true) && !wk5.i0.n("HK", strQ, true)) {
            return true;
        }
        List listAa = ((bw.g) ((bw.f1) bv4.n0.c(bw.f1.class))).aa(chatbotUsername);
        boolean z16 = false;
        if (!listAa.isEmpty()) {
            Iterator it = listAa.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((IChatBotAgreement$AgreementInfo) it.next()).f62173i) {
                    z16 = true;
                    break;
                }
            }
        }
        return !z16;
    }
}
