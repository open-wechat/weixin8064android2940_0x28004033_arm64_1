package com.tencent.mm.plugin.newtips.model;

import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.pay.s1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2encoder;
import java.lang.ref.WeakReference;
import wq4.f96;

/* loaded from: classes9.dex */
public abstract class i {
    public static void a(a aVar) {
        if (aVar == null) {
            m2.e("MicroMsg.NewTips.NewTipsHelper", "clearCompatTag() iNewTipsView == null", null);
            return;
        }
        aVar.p(q.MMNEWTIPS_SHOWTYPE_REDPOINT, false);
        aVar.p(q.MMNEWTIPS_SHOWTYPE_NEW, false);
        aVar.p(q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE, false);
        aVar.p(q.MMNEWTIPS_SHOWTYPE_REDPOINT_ICON, false);
        aVar.p(q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE_ICON, false);
        aVar.p(q.MMNEWTIPS_SHOWTYPE_COUNTER, false);
    }

    public static boolean b(a aVar, q qVar, boolean z16) {
        int i16;
        byte bByteValue = 0;
        if (aVar == null || aVar.h() == null) {
            return false;
        }
        try {
            bByteValue = ((Byte) aVar.h().getTag(R.id.k_6)).byteValue();
        } catch (Exception e16) {
            m2.j("MicroMsg.NewTips.NewTipsHelper", "editOldNewTipsTag() getTag(R.id.new_tips_tag_show_type_old) [%s]", e16.toString());
        }
        aVar.getPath();
        Long.toBinaryString(bByteValue);
        switch (qVar.ordinal()) {
            case 1:
                if (!z16) {
                    i16 = bByteValue & 31;
                    break;
                } else {
                    i16 = bByteValue | 32;
                    break;
                }
            case 2:
                if (!z16) {
                    i16 = bByteValue & 47;
                    break;
                } else {
                    i16 = bByteValue | v2encoder.enumCODEC_vcodec2;
                    break;
                }
            case 3:
                if (!z16) {
                    i16 = bByteValue & 55;
                    break;
                } else {
                    i16 = bByteValue | 8;
                    break;
                }
            case 4:
                if (!z16) {
                    i16 = bByteValue & 59;
                    break;
                } else {
                    i16 = bByteValue | 4;
                    break;
                }
            case 5:
                if (!z16) {
                    i16 = bByteValue & 61;
                    break;
                } else {
                    i16 = bByteValue | 2;
                    break;
                }
            case 6:
                if (!z16) {
                    i16 = bByteValue & 62;
                    break;
                } else {
                    i16 = bByteValue | 1;
                    break;
                }
            default:
                aVar.h().setTag(R.id.k_6, Byte.valueOf(bByteValue));
                aVar.getPath();
                Long.toBinaryString(bByteValue);
                return true;
        }
        bByteValue = (byte) i16;
        aVar.h().setTag(R.id.k_6, Byte.valueOf(bByteValue));
        aVar.getPath();
        Long.toBinaryString(bByteValue);
        return true;
    }

    public static int c(String str) {
        if (x8.D0(str, "me")) {
            return 1;
        }
        if (x8.D0(str, "discovery")) {
            return 2;
        }
        if (x8.D0(str, "plus")) {
            return 3;
        }
        if (x8.D0(str, "plus_receiveorpay")) {
            return 4;
        }
        if (x8.D0(str, "pay_receiveorpay")) {
            return 5;
        }
        if (x8.D0(str, "topstories")) {
            return 6;
        }
        if (x8.D0(str, "topstories_wow")) {
            return 7;
        }
        if (x8.D0(str, "topstories_top")) {
            return 8;
        }
        if (x8.D0(str, oa.a.SEARCH)) {
            return 9;
        }
        if (x8.D0(str, "dining_nearby")) {
            return 10;
        }
        if (x8.D0(str, "shopping")) {
            return 11;
        }
        if (x8.D0(str, "game")) {
            return 12;
        }
        if (x8.D0(str, "pay")) {
            return 13;
        }
        if (x8.D0(str, "card")) {
            return 14;
        }
        if (x8.D0(str, "textstate_history")) {
            return 37;
        }
        if (x8.D0(str, FFmpegMetadataRetriever.METADATA_KEY_ALBUM)) {
            return 36;
        }
        if (x8.D0(str, "wallet")) {
            return 15;
        }
        if (x8.D0(str, "grouppayreddot")) {
            return 16;
        }
        if (x8.D0(str, "facingreceivereddot")) {
            return 17;
        }
        if (x8.D0(str, "facingreceiveremerchantapplydot")) {
            return 40;
        }
        if (x8.D0(str, "facingreceiveremerchantdot")) {
            return 41;
        }
        if (x8.D0(str, "f2fhongbaoreddot")) {
            return 18;
        }
        if (x8.D0(str, "rewardcodereddot")) {
            return 19;
        }
        if (x8.D0(str, "transfertoreddot")) {
            return 20;
        }
        if (x8.D0(str, "transtobankreddot")) {
            return 21;
        }
        if (x8.D0(str, "mobiletransferreddot")) {
            return 22;
        }
        if (x8.D0(str, "finder")) {
            return 24;
        }
        if (x8.D0(str, "chatroom")) {
            return 25;
        }
        if (x8.D0(str, "chatroommgr")) {
            return 26;
        }
        if (x8.D0(str, "useww")) {
            return 27;
        }
        if (x8.D0(str, "finder_tl_hot_tab")) {
            return 28;
        }
        if (x8.D0(str, "finder_tl_nearby_tab")) {
            return 29;
        }
        if (x8.D0(str, "screenShare")) {
            return 35;
        }
        if (x8.D0(str, "setting")) {
            return 30;
        }
        if (x8.D0(str, "about")) {
            return 38;
        }
        if (x8.D0(str, "versionIntro")) {
            return 39;
        }
        if (x8.D0(str, "privacyUpdate")) {
            return 42;
        }
        if (x8.D0(str, "general")) {
            return 31;
        }
        if (x8.D0(str, "wechattools")) {
            return 32;
        }
        if (x8.D0(str, "inputmethod")) {
            return 33;
        }
        if (x8.D0(str, "plugin")) {
            return 34;
        }
        if (x8.D0(str, "weapp")) {
            return 43;
        }
        if (x8.D0(str, "stickernavright")) {
            return 44;
        }
        if (x8.D0(str, "sticker")) {
            return 45;
        }
        if (x8.D0(str, "attach_voiceinput")) {
            return 46;
        }
        if (x8.D0(str, "attach_voiceinput_wxkeyboard")) {
            return 47;
        }
        if (x8.D0(str, "plugin_wxkeyboard")) {
            return 48;
        }
        if (x8.D0(str, "fulltext_input_wxkeyboard")) {
            return 49;
        }
        if (x8.D0(str, "emoti_search_wxkeyboard")) {
            return 50;
        }
        if (x8.D0(str, "account_safe")) {
            return 51;
        }
        if (x8.D0(str, "more_sec_setting")) {
            return 52;
        }
        if (x8.D0(str, "sec_bind_email")) {
            return 53;
        }
        if (x8.D0(str, "custom_emoji_wetype")) {
            return 54;
        }
        if (x8.D0(str, "attach_hongbao_panel")) {
            return 55;
        }
        if (x8.D0(str, "attach_hongbao_panel_bottom")) {
            return 56;
        }
        return x8.D0(str, "attach_hongbao_send") ? 57 : 0;
    }

    public static String d(int i16) {
        if (i16 == 1) {
            return "me";
        }
        if (i16 == 2) {
            return "discovery";
        }
        if (i16 == 3) {
            return "plus";
        }
        if (i16 == 4) {
            return "plus_receiveorpay";
        }
        if (i16 == 5) {
            return "pay_receiveorpay";
        }
        if (i16 == 6) {
            return "topstories";
        }
        if (i16 == 7) {
            return "topstories_wow";
        }
        if (i16 == 8) {
            return "topstories_top";
        }
        if (i16 == 9) {
            return oa.a.SEARCH;
        }
        if (i16 == 10) {
            return "dining_nearby";
        }
        if (i16 == 11) {
            return "shopping";
        }
        if (i16 == 12) {
            return "game";
        }
        if (i16 == 13) {
            return "pay";
        }
        if (i16 == 14) {
            return "card";
        }
        if (i16 == 37) {
            return "textstate_history";
        }
        if (i16 == 36) {
            return FFmpegMetadataRetriever.METADATA_KEY_ALBUM;
        }
        if (i16 == 15) {
            return "wallet";
        }
        if (i16 == 16) {
            return "grouppayreddot";
        }
        if (i16 == 17) {
            return "facingreceivereddot";
        }
        if (i16 == 40) {
            return "facingreceiveremerchantapplydot";
        }
        if (i16 == 41) {
            return "facingreceiveremerchantdot";
        }
        if (i16 == 18) {
            return "f2fhongbaoreddot";
        }
        if (i16 == 19) {
            return "rewardcodereddot";
        }
        if (i16 == 20) {
            return "transfertoreddot";
        }
        if (i16 == 21) {
            return "transtobankreddot";
        }
        if (i16 == 22) {
            return "mobiletransferreddot";
        }
        if (i16 == 24) {
            return "finder";
        }
        if (i16 == 25) {
            return "chatroom";
        }
        if (i16 == 26) {
            return "chatroommgr";
        }
        if (i16 == 27) {
            return "useww";
        }
        if (i16 == 28) {
            return "finder_tl_hot_tab";
        }
        if (i16 == 29) {
            return "finder_tl_nearby_tab";
        }
        if (i16 == 35) {
            return "screenShare";
        }
        if (i16 == 30) {
            return "setting";
        }
        if (i16 == 38) {
            return "about";
        }
        if (i16 == 39) {
            return "versionIntro";
        }
        if (i16 == 42) {
            return "privacyUpdate";
        }
        if (i16 == 31) {
            return "general";
        }
        if (i16 == 32) {
            return "wechattools";
        }
        if (i16 == 33) {
            return "inputmethod";
        }
        if (i16 == 34) {
            return "plugin";
        }
        if (i16 == 43) {
            return "weapp";
        }
        if (i16 == 44) {
            return "stickernavright";
        }
        if (i16 == 45) {
            return "sticker";
        }
        if (i16 == 46) {
            return "attach_voiceinput";
        }
        if (i16 == 47) {
            return "attach_voiceinput_wxkeyboard";
        }
        if (i16 == 48) {
            return "plugin_wxkeyboard";
        }
        if (i16 == 49) {
            return "fulltext_input_wxkeyboard";
        }
        if (i16 == 50) {
            return "emoti_search_wxkeyboard";
        }
        if (i16 == 51) {
            return "account_safe";
        }
        if (i16 == 52) {
            return "more_sec_setting";
        }
        if (i16 == 53) {
            return "sec_bind_email";
        }
        if (i16 == 54) {
            return "custom_emoji_wetype";
        }
        if (i16 == 55) {
            return "attach_hongbao_panel";
        }
        if (i16 == 56) {
            return "attach_hongbao_panel_bottom";
        }
        if (i16 == 57) {
            return "attach_hongbao_send";
        }
        return null;
    }

    public static q e(a aVar) {
        byte bByteValue;
        q qVar = q.MMNEWTIPS_SHOWTYPE_NONE;
        if (aVar == null) {
            m2.j("MicroMsg.NewTips.NewTipsHelper", "getShowNewTipsShowType() curNewTip is null", null);
            return qVar;
        }
        if (aVar.h() == null) {
            m2.j("MicroMsg.NewTips.NewTipsHelper", "getShowNewTipsShowType() path:%s root is null", aVar.getPath());
            return qVar;
        }
        try {
            bByteValue = ((Byte) aVar.h().getTag(R.id.k_4)).byteValue();
        } catch (Exception e16) {
            m2.e("MicroMsg.NewTips.NewTipsHelper", "getShowNewTipsShowType() getTag(R.id.new_tips_tag_show_type_new) [%s]", e16.toString());
            bByteValue = 0;
        }
        m2.j("MicroMsg.NewTips.NewTipsHelper", "getShowNewTipsShowType() path:%s state:%s", aVar.getPath(), Long.toBinaryString(bByteValue));
        return bByteValue != 1 ? bByteValue != 2 ? bByteValue != 4 ? bByteValue != 8 ? bByteValue != 16 ? bByteValue != 32 ? qVar : q.MMNEWTIPS_SHOWTYPE_REDPOINT : q.MMNEWTIPS_SHOWTYPE_NEW : q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE : q.MMNEWTIPS_SHOWTYPE_REDPOINT_ICON : q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE_ICON : q.MMNEWTIPS_SHOWTYPE_COUNTER;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Pair f(a aVar, Pair pair, boolean z16) {
        boolean zI;
        byte b16;
        int i16;
        switch ((q) pair.first) {
            case MMNEWTIPS_SHOWTYPE_NONE:
                g(aVar);
                zI = false;
                b16 = 0;
                break;
            case MMNEWTIPS_SHOWTYPE_REDPOINT:
                zI = aVar.i(z16);
                if (zI && z16) {
                    i16 = 32;
                    b16 = (byte) i16;
                    break;
                }
                b16 = 0;
                break;
            case MMNEWTIPS_SHOWTYPE_NEW:
                zI = aVar.o(z16);
                if (z16) {
                    i16 = 16;
                    b16 = (byte) i16;
                    break;
                }
                b16 = 0;
                break;
            case MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE:
                zI = aVar.m(z16, (f96) pair.second);
                if (z16) {
                    i16 = 8;
                    b16 = (byte) i16;
                    break;
                }
                b16 = 0;
                break;
            case MMNEWTIPS_SHOWTYPE_REDPOINT_ICON:
                zI = aVar.n(z16, (f96) pair.second);
                if (z16) {
                    i16 = 4;
                    b16 = (byte) i16;
                    break;
                }
                b16 = 0;
                break;
            case MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE_ICON:
                zI = aVar.q(z16, (f96) pair.second);
                if (z16) {
                    i16 = 2;
                    b16 = (byte) i16;
                    break;
                }
                b16 = 0;
                break;
            case MMNEWTIPS_SHOWTYPE_COUNTER:
                zI = aVar.k(z16, (f96) pair.second);
                if (z16) {
                    i16 = 1;
                    b16 = (byte) i16;
                    break;
                }
                b16 = 0;
                break;
            default:
                zI = false;
                b16 = 0;
                break;
        }
        aVar.l(z16, (q) pair.first);
        if (z16) {
            aVar.h().setTag(R.id.k_4, Byte.valueOf(b16));
            aVar.h().setTag(R.id.k_5, pair.second);
        } else {
            aVar.h().setTag(R.id.k_4, 0);
            aVar.h().setTag(R.id.k_5, null);
        }
        return new Pair(Byte.valueOf(b16), Boolean.valueOf(zI));
    }

    public static void g(a aVar) {
        q qVarE = e(aVar);
        if (qVarE != q.MMNEWTIPS_SHOWTYPE_NONE) {
            Pair pair = new Pair(qVarE, new f96());
            if (aVar != null) {
                Pair pairF = f(aVar, pair, false);
                Object[] objArr = new Object[6];
                objArr[0] = aVar.getPath();
                Object obj = pair.first;
                if (obj == null) {
                    obj = "null";
                }
                objArr[1] = obj;
                objArr[2] = m((f96) pair.second);
                objArr[3] = Boolean.FALSE;
                objArr[4] = pairF.first;
                objArr[5] = pairF.second;
                m2.j("MicroMsg.NewTips.NewTipsHelper", "showNewTips() path:%s pair:(%s, %s) show:%s state:%s result:%s", objArr);
            }
        }
    }

    public static boolean h(a aVar) {
        byte bByteValue;
        if (aVar == null) {
            m2.j("MicroMsg.NewTips.NewTipsHelper", "isShowCompateNewTips() curNewTip is null", null);
            return true;
        }
        if (aVar.h() == null) {
            m2.j("MicroMsg.NewTips.NewTipsHelper", "isShowCompateNewTips() path:%s root is null", aVar.getPath());
            return true;
        }
        try {
            bByteValue = ((Byte) aVar.h().getTag(R.id.k_6)).byteValue();
        } catch (Exception e16) {
            m2.e("MicroMsg.NewTips.NewTipsHelper", "isShowCompateNewTips() path:%s getTag(R.id.new_tips_tag_show_type_old) [%s]", aVar.getPath(), e16.toString());
            bByteValue = 0;
        }
        m2.j("MicroMsg.NewTips.NewTipsHelper", "isShowCompateNewTips() path:%s state:%s", aVar.getPath(), Long.toBinaryString(bByteValue));
        return bByteValue != 0;
    }

    public static boolean i(int i16) {
        jc3.i.ga().getClass();
        a aVar = null;
        if (i16 == 0) {
            m2.j("MicroMsg.NewTips.NewTipsManager", "getNewTipsView() path == 0", null);
        } else {
            WeakReference weakReference = (WeakReference) p.f143550f.get(Integer.valueOf(i16));
            if (weakReference == null) {
                m2.j("MicroMsg.NewTips.NewTipsManager", "getNewTipsView() weakReference(%s) is null", Integer.valueOf(i16));
            } else {
                a aVar2 = (a) weakReference.get();
                if (aVar2 == null) {
                    m2.j("MicroMsg.NewTips.NewTipsManager", "getNewTipsView() curNewTip(%s) is null", Integer.valueOf(i16));
                } else {
                    aVar = aVar2;
                }
            }
        }
        return j(aVar);
    }

    public static boolean j(a aVar) {
        byte bByteValue;
        if (aVar == null) {
            m2.j("MicroMsg.NewTips.NewTipsHelper", "isShowNewTips() curNewTip is null", null);
            return false;
        }
        if (aVar.h() == null) {
            m2.j("MicroMsg.NewTips.NewTipsHelper", "isShowNewTips() path:%s root is null", aVar.getPath());
            return false;
        }
        try {
            bByteValue = ((Byte) aVar.h().getTag(R.id.k_4)).byteValue();
        } catch (Exception e16) {
            m2.e("MicroMsg.NewTips.NewTipsHelper", "isShowNewTips() getTag(R.id.new_tips_tag_show_type_new) [%s]", e16.toString());
            bByteValue = 0;
        }
        m2.j("MicroMsg.NewTips.NewTipsHelper", "isShowNewTips() path:%s state:%s", aVar.getPath(), Long.toBinaryString(bByteValue));
        return bByteValue != 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean k(nc3.c cVar, q qVar) {
        boolean z16 = false;
        if (cVar == null) {
            return false;
        }
        if (cVar.f309913c || qVar == q.MMNEWTIPS_SHOWTYPE_NONE) {
            return true;
        }
        q qVar2 = q.MMNEWTIPS_SHOWTYPE_REDPOINT_ICON;
        q qVar3 = q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE_ICON;
        q qVar4 = q.MMNEWTIPS_SHOWTYPE_REDPOINT_TITLE;
        q qVar5 = q.MMNEWTIPS_SHOWTYPE_COUNTER;
        q qVar6 = q.MMNEWTIPS_SHOWTYPE_NEW;
        q qVar7 = q.MMNEWTIPS_SHOWTYPE_REDPOINT;
        switch (cVar.f309912b) {
            case 1:
            case 31:
            case 32:
            case 33:
            case 38:
            case 39:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 2:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 3:
            case 25:
            case 26:
            case 27:
            case 35:
            case 36:
            case 37:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                if (qVar == qVar7 || qVar == qVar3 || qVar == qVar4) {
                    return true;
                }
                return z16;
            case 4:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 5:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 6:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4 || qVar == qVar2 || qVar == qVar3 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 7:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 8:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 9:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4 || qVar == qVar2 || qVar == qVar3 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 10:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4 || qVar == qVar2 || qVar == qVar3 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 11:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4 || qVar == qVar2 || qVar == qVar3 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 12:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4 || qVar == qVar2 || qVar == qVar3 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 13:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4 || qVar == qVar2 || qVar == qVar3 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 14:
            case 30:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4 || qVar == qVar2 || qVar == qVar3 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 15:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 40:
            case 41:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4) {
                    return true;
                }
                return z16;
            case 23:
            case 28:
            case 29:
            default:
                return z16;
            case 24:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4 || qVar == qVar2 || qVar == qVar3 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 34:
                if (qVar == qVar7 || qVar == qVar6 || qVar == qVar4 || qVar == qVar5) {
                    return true;
                }
                return z16;
            case 42:
                if (qVar == qVar4) {
                    z16 = true;
                }
                if (qVar != qVar7 || qVar == qVar6 || qVar == qVar4) {
                    return true;
                }
                return z16;
            case 44:
            case 45:
                return qVar != qVar7 ? true : true;
            case 46:
            case 47:
            case 48:
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
                if (qVar == qVar7) {
                    return true;
                }
                return z16;
            case s1.CTRL_INDEX /* 57 */:
                if (qVar == qVar7 || qVar == qVar4) {
                    return true;
                }
                return z16;
        }
    }

    public static boolean l(boolean z16, a aVar) {
        if (!j(aVar)) {
            return false;
        }
        if (!z16) {
            return true;
        }
        g(aVar);
        return false;
    }

    public static String m(f96 f96Var) {
        if (f96Var == null) {
            return "null";
        }
        return "TipsInfo{num=" + f96Var.f398894d + ", title='" + f96Var.f398895e + "', url='" + f96Var.f398896f + "'}";
    }
}
