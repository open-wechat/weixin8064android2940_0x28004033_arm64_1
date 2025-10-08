package pp2;

import android.text.TextUtils;
import android.util.Base64;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import wq4.fc2;
import wq4.gc2;
import wq4.k94;
import wq4.l94;
import wq4.ln2;
import wq4.m52;
import wq4.nj4;
import wq4.nm2;
import wq4.om2;
import wq4.po0;
import wq4.qm2;
import wq4.rm2;
import wq4.s12;
import wq4.sm2;
import wq4.um2;
import wq4.vi2;
import wq4.vm2;
import wq4.vp3;
import wq4.wm2;
import wq4.xe5;
import wq4.z04;
import wq4.zj4;
import wq4.zs5;

/* loaded from: classes4.dex */
public abstract class h4 {
    public static String a(int i16, String str) {
        return "<finder><type>" + i16 + "</type><detail>" + str + "</detail></finder>";
    }

    public static int b(Map map, int i16) {
        return map != null ? com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".msg.appmsg.finder.type"), -1) : i16;
    }

    public static String c(s12 s12Var) {
        StringBuilder sb6 = new StringBuilder();
        if (s12Var != null) {
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(s12Var.getString(0))) {
                    sb6.append("<finderLive>");
                    sb6.append("<finderLiveID>");
                    sb6.append(s12Var.getString(0));
                    sb6.append("</finderLiveID>");
                    sb6.append("<finderUsername>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(s12Var.getString(1)));
                    sb6.append("</finderUsername>");
                    sb6.append("<finderObjectID>");
                    sb6.append(s12Var.getString(2));
                    sb6.append("</finderObjectID>");
                    sb6.append("<nickname>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(3)));
                    sb6.append("</nickname>");
                    sb6.append("<desc>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(4)));
                    sb6.append("</desc>");
                    sb6.append("<finderNonceID>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(s12Var.getString(12)));
                    sb6.append("</finderNonceID>");
                    sb6.append("<headUrl>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(11)));
                    sb6.append("</headUrl>");
                    sb6.append("<extFlag>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(String.valueOf(s12Var.getInteger(14))));
                    sb6.append("</extFlag>");
                    sb6.append("<media>");
                    sb6.append("<coverUrl>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(5)));
                    sb6.append("</coverUrl>");
                    sb6.append("<height>");
                    sb6.append(s12Var.getFloat(7));
                    sb6.append("</height>");
                    sb6.append("<width>");
                    sb6.append(s12Var.getFloat(6));
                    sb6.append("</width>");
                    sb6.append("</media>");
                    sb6.append("<liveStatus>");
                    sb6.append(s12Var.getInteger(13));
                    sb6.append("</liveStatus>");
                    sb6.append("<sourceType>");
                    sb6.append(s12Var.getInteger(15));
                    sb6.append("</sourceType>");
                    sb6.append("<liveSourceTypeStr>");
                    sb6.append(s12Var.getInteger(15));
                    sb6.append("</liveSourceTypeStr>");
                    sb6.append("<ecSource>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(16)));
                    sb6.append("</ecSource>");
                    sb6.append("<authIconType>");
                    sb6.append(s12Var.getInteger(18));
                    sb6.append("</authIconType>");
                    sb6.append("<authIconTypeStr>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a("" + s12Var.getInteger(18)));
                    sb6.append("</authIconTypeStr>");
                    sb6.append("<authIconUrl>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(17)));
                    sb6.append("</authIconUrl>");
                    sb6.append("<bindType>");
                    sb6.append(s12Var.getInteger(19));
                    sb6.append("</bindType>");
                    sb6.append("<bizUsername>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(20)));
                    sb6.append("</bizUsername>");
                    sb6.append("<bizNickname>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(21)));
                    sb6.append("</bizNickname>");
                    sb6.append("<chargeFlag>");
                    sb6.append(s12Var.getInteger(22));
                    sb6.append("</chargeFlag>");
                    sb6.append("<liveNickname>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(25)));
                    sb6.append("</liveNickname>");
                    sb6.append("<liveUsername>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(26)));
                    sb6.append("</liveUsername>");
                    sb6.append("<byPassInfoString>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(27)));
                    sb6.append("</byPassInfoString>");
                    sb6.append("<relayIndex>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(28)));
                    sb6.append("</relayIndex>");
                    sb6.append("<eventNickname>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(29)));
                    sb6.append("</eventNickname>");
                    sb6.append("<eventHeadUrl>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(30)));
                    sb6.append("</eventHeadUrl>");
                    sb6.append("<eventId>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(31)));
                    sb6.append("</eventId>");
                    sb6.append("<participantIdentity>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(32)));
                    sb6.append("</participantIdentity>");
                    sb6.append("<eventStatus>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(33)));
                    sb6.append("</eventStatus>");
                    sb6.append("<streamStatus>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(34)));
                    sb6.append("</streamStatus>");
                    sb6.append("<coverEffectType>");
                    sb6.append(s12Var.getInteger(35));
                    sb6.append("</coverEffectType>");
                    sb6.append("<coverEffectText>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(36)));
                    sb6.append("</coverEffectText>");
                    sb6.append("<replayStatus>");
                    sb6.append(s12Var.getInteger(39));
                    sb6.append("</replayStatus>");
                    sb6.append("<tailTagURL>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(40)));
                    sb6.append("</tailTagURL>");
                    sb6.append("<liveFlag>");
                    sb6.append(s12Var.getInteger(38));
                    sb6.append("</liveFlag>");
                    sb6.append("<lastGMsgID>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(41)));
                    sb6.append("</lastGMsgID>");
                    sb6.append("<enterSessionId>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(s12Var.getString(42)));
                    sb6.append("</enterSessionId>");
                    sb6.append("<shareScene>");
                    sb6.append(s12Var.getInteger(44));
                    sb6.append("</shareScene>");
                    if (((vp3) s12Var.getCustom(43)) != null) {
                        sb6.append("<instantDiscountActivityExtra>");
                        sb6.append("<activityKey>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(((vp3) s12Var.getCustom(43)).getString(0)));
                        sb6.append("</activityKey>");
                        sb6.append("<coverMaskImageURL>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(((vp3) s12Var.getCustom(43)).getString(1)));
                        sb6.append("</coverMaskImageURL>");
                        sb6.append("</instantDiscountActivityExtra>");
                    }
                    sb6.append("</finderLive>");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "make content error! %s", e16.getMessage());
            }
        }
        return sb6.toString();
    }

    public static String d(nm2 nm2Var) {
        StringBuilder sb6 = new StringBuilder();
        if (nm2Var != null) {
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(nm2Var.getString(0))) {
                    sb6.append("<finderColumn>");
                    sb6.append("<cardId>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(nm2Var.getString(0)));
                    sb6.append("</cardId>");
                    sb6.append("<title>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(nm2Var.getString(1)));
                    sb6.append("</title>");
                    sb6.append("<secondTitle>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(nm2Var.getString(2)));
                    sb6.append("</secondTitle>");
                    for (int i16 = 0; i16 < nm2Var.getList(3).size(); i16++) {
                        String str = ((String) nm2Var.getList(3).get(i16)) + ((String) nm2Var.getList(4).get(i16));
                        if (i16 == 0) {
                            sb6.append("<iconUrl>");
                            sb6.append(com.tencent.mm.sdk.platformtools.da.a(str));
                            sb6.append("</iconUrl>");
                        } else if (i16 == 1) {
                            sb6.append("<iconUrl_1>");
                            sb6.append(com.tencent.mm.sdk.platformtools.da.a(str));
                            sb6.append("</iconUrl_1>");
                        } else if (i16 == 2) {
                            sb6.append("<iconUrl_2>");
                            sb6.append(com.tencent.mm.sdk.platformtools.da.a(str));
                            sb6.append("</iconUrl_2>");
                        } else if (i16 == 3) {
                            sb6.append("<iconUrl_3>");
                            sb6.append(com.tencent.mm.sdk.platformtools.da.a(str));
                            sb6.append("</iconUrl_3>");
                        }
                    }
                    if (nm2Var.getByteString(5) != null) {
                        String str2 = new String(Base64.encode(nm2Var.getByteString(5).g(), 0));
                        sb6.append("<cardbuffer>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(str2));
                        sb6.append("</cardbuffer>");
                    }
                    sb6.append("</finderColumn>");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "make content error! %s", e16.getMessage());
            }
        }
        return sb6.toString();
    }

    public static String e(om2 om2Var) {
        StringBuilder sb6 = new StringBuilder();
        if (om2Var != null) {
            try {
                if (om2Var.getLong(0) != 0) {
                    sb6.append("<finderCollection>");
                    sb6.append("<feedCount>");
                    sb6.append(om2Var.getInteger(4));
                    sb6.append("</feedCount>");
                    sb6.append("<collectionTopicType>");
                    sb6.append(om2Var.getInteger(5));
                    sb6.append("</collectionTopicType>");
                    sb6.append("<paidCollectionType>");
                    sb6.append(om2Var.getInteger(6));
                    sb6.append("</paidCollectionType>");
                    sb6.append("<price>");
                    sb6.append(om2Var.getInteger(7));
                    sb6.append("</price>");
                    sb6.append("<title>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(om2Var.getString(1)));
                    sb6.append("</title>");
                    sb6.append("<collectionId>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.q0(om2Var.getLong(0)));
                    sb6.append("</collectionId>");
                    sb6.append("<thumbUrl>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(om2Var.getString(3)));
                    sb6.append("</thumbUrl>");
                    sb6.append("<collectionDesc>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(om2Var.getString(2)));
                    sb6.append("</collectionDesc>");
                    sb6.append("<authorUsername>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(om2Var.getString(8)));
                    sb6.append("</authorUsername>");
                    sb6.append("<nickname>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(om2Var.getString(9)));
                    sb6.append("</nickname>");
                    sb6.append("<avatarURL>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(om2Var.getString(10)));
                    sb6.append("</avatarURL>");
                    sb6.append("<authIconURL>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(om2Var.getString(11)));
                    sb6.append("</authIconURL>");
                    sb6.append("<authIconType>");
                    sb6.append(om2Var.getInteger(12));
                    sb6.append("</authIconType>");
                    sb6.append("<sourceCommentScene>");
                    sb6.append(om2Var.getInteger(13));
                    sb6.append("</sourceCommentScene>");
                    sb6.append("</finderCollection>");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "make content error! %s", e16.getMessage());
            }
        }
        return sb6.toString();
    }

    public static String f(um2 um2Var) {
        StringBuilder sb6 = new StringBuilder();
        if (um2Var != null) {
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(um2Var.getString(0))) {
                    if ((um2Var.getInteger(25) & 4) > 0) {
                        um2Var.set(31, 1);
                    }
                    sb6.append("<finderFeed>");
                    sb6.append("<objectId>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.s1(um2Var.getString(0)));
                    sb6.append("</objectId>");
                    sb6.append("<objectNonceId>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.s1(um2Var.getString(8)));
                    sb6.append("</objectNonceId>");
                    sb6.append("<feedType>");
                    sb6.append(um2Var.getInteger(5));
                    sb6.append("</feedType>");
                    sb6.append("<nickname>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(um2Var.getString(2)));
                    sb6.append("</nickname>");
                    sb6.append("<username>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(um2Var.getString(1)));
                    sb6.append("</username>");
                    sb6.append("<avatar>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(um2Var.getString(3)));
                    sb6.append("</avatar>");
                    sb6.append("<desc>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(um2Var.getString(4)));
                    sb6.append("</desc>");
                    sb6.append("<mediaCount>");
                    sb6.append(um2Var.getInteger(6));
                    sb6.append("</mediaCount>");
                    sb6.append("<localId>");
                    sb6.append(um2Var.getLong(9));
                    sb6.append("</localId>");
                    sb6.append("<authIconType>");
                    sb6.append(um2Var.getInteger(13));
                    sb6.append("</authIconType>");
                    sb6.append("<authIconUrl>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(um2Var.getString(14)));
                    sb6.append("</authIconUrl>");
                    sb6.append("<mediaList>");
                    int i16 = 7;
                    Iterator it = um2Var.getList(7).iterator();
                    while (it.hasNext()) {
                        sm2 sm2Var = (sm2) it.next();
                        sb6.append("<media>");
                        sb6.append("<mediaType>");
                        sb6.append(sm2Var.getInteger(0));
                        sb6.append("</mediaType>");
                        sb6.append("<url>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(sm2Var.getString(1)));
                        sb6.append("</url>");
                        sb6.append("<thumbUrl>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(sm2Var.getString(2)));
                        sb6.append("</thumbUrl>");
                        sb6.append("<coverUrl>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(sm2Var.getString(8)));
                        sb6.append("</coverUrl>");
                        sb6.append("<fullCoverUrl>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(sm2Var.getString(6)));
                        sb6.append("</fullCoverUrl>");
                        sb6.append("<fullClipInset>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(sm2Var.getString(i16)));
                        sb6.append("</fullClipInset>");
                        sb6.append("<width>");
                        sb6.append(sm2Var.getFloat(3));
                        sb6.append("</width>");
                        sb6.append("<height>");
                        sb6.append(sm2Var.getFloat(4));
                        sb6.append("</height>");
                        sb6.append("<videoPlayDuration>");
                        sb6.append(sm2Var.getInteger(5));
                        sb6.append("</videoPlayDuration>");
                        sb6.append("</media>");
                        i16 = 7;
                    }
                    sb6.append("</mediaList>");
                    sb6.append("<megaVideo>");
                    sb6.append("<objectId>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.s1(um2Var.getString(10)));
                    sb6.append("</objectId>");
                    sb6.append("<objectNonceId>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.s1(um2Var.getString(11)));
                    sb6.append("</objectNonceId>");
                    sb6.append("</megaVideo>");
                    sb6.append("<bizUsername>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(um2Var.getString(12)));
                    sb6.append("</bizUsername>");
                    sb6.append("<bizNickname>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(um2Var.getString(15)));
                    sb6.append("</bizNickname>");
                    sb6.append("<bizAvatar>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(um2Var.getString(16)));
                    sb6.append("</bizAvatar>");
                    sb6.append("<bizUsernameV2>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(um2Var.getString(17)));
                    sb6.append("</bizUsernameV2>");
                    sb6.append("<bizAuthIconType>");
                    sb6.append(um2Var.getInteger(18));
                    sb6.append("</bizAuthIconType>");
                    sb6.append("<bizAuthIconUrl>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(um2Var.getString(19)));
                    sb6.append("</bizAuthIconUrl>");
                    sb6.append("<coverEffectType>");
                    sb6.append(um2Var.getInteger(20));
                    sb6.append("</coverEffectType>");
                    sb6.append("<coverEffectText>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(um2Var.getString(21)));
                    sb6.append("</coverEffectText>");
                    sb6.append("<finderForwardSource>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(um2Var.getString(22)));
                    sb6.append("</finderForwardSource>");
                    sb6.append("<contactJumpInfoStr>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(um2Var.getString(23)));
                    sb6.append("</contactJumpInfoStr>");
                    sb6.append("<ecSource>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(um2Var.getString(24)));
                    sb6.append("</ecSource>");
                    if (um2Var.getByteString(26) != null) {
                        String str = new String(Base64.encode(um2Var.getByteString(26).e(), 2));
                        sb6.append("<shareBypData>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(str));
                        sb6.append("</shareBypData>");
                    }
                    if (um2Var.getInteger(31) > 0) {
                        sb6.append("<content_type>");
                        sb6.append(um2Var.getInteger(31));
                        sb6.append("</content_type>");
                    }
                    sb6.append("<lastGMsgID>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(um2Var.getString(27)));
                    sb6.append("</lastGMsgID>");
                    if (((zj4) um2Var.getCustom(28)) != null) {
                        sb6.append("<newlifeShareExtInfo>");
                        sb6.append("<content>");
                        sb6.append("<createTime>");
                        sb6.append(((zj4) um2Var.getCustom(28)).getInteger(0));
                        sb6.append("</createTime>");
                        sb6.append("<commentEggCount>");
                        sb6.append(((zj4) um2Var.getCustom(28)).getInteger(4));
                        sb6.append("</commentEggCount>");
                        sb6.append("<activityType>");
                        sb6.append(((zj4) um2Var.getCustom(28)).getInteger(5));
                        sb6.append("</activityType>");
                        sb6.append("<isInnerQuickShare>");
                        sb6.append(((zj4) um2Var.getCustom(28)).getInteger(6));
                        sb6.append("</isInnerQuickShare>");
                        if (((fc2) ((zj4) um2Var.getCustom(28)).getCustom(2)) != null) {
                            sb6.append("<desc>");
                            sb6.append("<fromRichPublisher>");
                            sb6.append(com.tencent.mm.sdk.platformtools.x8.q1(Integer.valueOf(((fc2) ((zj4) um2Var.getCustom(28)).getCustom(2)).getInteger(3))));
                            sb6.append("</fromRichPublisher>");
                            sb6.append("<pictureCutRatio>");
                            sb6.append(((fc2) ((zj4) um2Var.getCustom(28)).getCustom(2)).getDouble(2));
                            sb6.append("</pictureCutRatio>");
                            sb6.append("<pictureCutRatioForFinder>");
                            sb6.append(((fc2) ((zj4) um2Var.getCustom(28)).getCustom(2)).getDouble(6));
                            sb6.append("</pictureCutRatioForFinder>");
                            sb6.append("<richTextJson>");
                            sb6.append(com.tencent.mm.sdk.platformtools.x8.s1(com.tencent.mm.sdk.platformtools.da.a(((fc2) ((zj4) um2Var.getCustom(28)).getCustom(2)).getString(0))));
                            sb6.append("</richTextJson>");
                            sb6.append("<richTextTitle>");
                            sb6.append(com.tencent.mm.sdk.platformtools.x8.s1(com.tencent.mm.sdk.platformtools.da.a(((fc2) ((zj4) um2Var.getCustom(28)).getCustom(2)).getString(1))));
                            sb6.append("</richTextTitle>");
                            Iterator it5 = ((fc2) ((zj4) um2Var.getCustom(28)).getCustom(2)).getList(8).iterator();
                            while (it5.hasNext()) {
                                nj4 nj4Var = (nj4) it5.next();
                                sb6.append("<customCropInfo>");
                                sb6.append("<imageHeight>");
                                sb6.append(nj4Var.getInteger(5));
                                sb6.append("</imageHeight>");
                                sb6.append("<imageWidth>");
                                sb6.append(nj4Var.getInteger(4));
                                sb6.append("</imageWidth>");
                                sb6.append("<cropTop>");
                                sb6.append(nj4Var.getDouble(0));
                                sb6.append("</cropTop>");
                                sb6.append("<cropBottom>");
                                sb6.append(nj4Var.getDouble(2));
                                sb6.append("</cropBottom>");
                                sb6.append("<cropLeft>");
                                sb6.append(nj4Var.getDouble(1));
                                sb6.append("</cropLeft>");
                                sb6.append("<cropRight>");
                                sb6.append(nj4Var.getDouble(3));
                                sb6.append("</cropRight>");
                                sb6.append("</customCropInfo>");
                            }
                            sb6.append("</desc>");
                        }
                        if (((gc2) ((zj4) um2Var.getCustom(28)).getCustom(1)) != null) {
                            sb6.append("<info>");
                            Iterator it6 = ((gc2) ((zj4) um2Var.getCustom(28)).getCustom(1)).getList(9).iterator();
                            while (it6.hasNext()) {
                                nj4 nj4Var2 = (nj4) it6.next();
                                sb6.append("<pictureCropInfo>");
                                sb6.append("<imageHeight>");
                                sb6.append(nj4Var2.getInteger(5));
                                sb6.append("</imageHeight>");
                                sb6.append("<imageWidth>");
                                sb6.append(nj4Var2.getInteger(4));
                                sb6.append("</imageWidth>");
                                sb6.append("<cropTop>");
                                sb6.append(nj4Var2.getDouble(0));
                                sb6.append("</cropTop>");
                                sb6.append("<cropBottom>");
                                sb6.append(nj4Var2.getDouble(2));
                                sb6.append("</cropBottom>");
                                sb6.append("<cropLeft>");
                                sb6.append(nj4Var2.getDouble(1));
                                sb6.append("</cropLeft>");
                                sb6.append("<cropRight>");
                                sb6.append(nj4Var2.getDouble(3));
                                sb6.append("</cropRight>");
                                sb6.append("</pictureCropInfo>");
                            }
                            sb6.append("</info>");
                        }
                        sb6.append("</content>");
                        sb6.append("</newlifeShareExtInfo>");
                    }
                    if (um2Var.getInteger(29) != 0) {
                        sb6.append("<sourceCommentScene>");
                        sb6.append(um2Var.getInteger(29));
                        sb6.append("</sourceCommentScene>");
                    }
                    if (((qm2) um2Var.getCustom(30)) != null) {
                        sb6.append("<finderShareExtInfo>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(((qm2) um2Var.getCustom(30)).toJSON().toString()));
                        sb6.append("</finderShareExtInfo>");
                    }
                    sb6.append("</finderFeed>");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "make content error! %s", e16.getMessage());
            }
        }
        return sb6.toString();
    }

    public static String g(vm2 vm2Var) {
        StringBuilder sb6 = new StringBuilder();
        if (vm2Var != null) {
            sb6.append("<finderpoirelatedstream><longitudeString>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(vm2Var.getString(1)));
            sb6.append("</longitudeString><latitudeString>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(vm2Var.getString(0)));
            sb6.append("</latitudeString><poiName>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(vm2Var.getString(2)));
            sb6.append("</poiName><poiScaleString>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(vm2Var.getString(3)));
            sb6.append("</poiScaleString><address>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(vm2Var.getString(4)));
            sb6.append("</address><infoUrl>");
            sb6.append(com.tencent.mm.sdk.platformtools.da.a(vm2Var.getString(5)));
            sb6.append("</infoUrl><poiClassifyId>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(vm2Var.getString(6)));
            sb6.append("</poiClassifyId><poiCategories>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(vm2Var.getString(7)));
            sb6.append("</poiCategories></finderpoirelatedstream>");
        }
        return sb6.toString();
    }

    public static String h(wm2 wm2Var) {
        StringBuilder sb6 = new StringBuilder();
        if (wm2Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(wm2Var.getString(0))) {
            sb6.append("<finderTopic><topic>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(wm2Var.getString(0)));
            sb6.append("</topic><topicType>");
            sb6.append(wm2Var.getInteger(1));
            sb6.append("</topicType><fromFeedId>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(wm2Var.getString(7)));
            sb6.append("</fromFeedId><iconUrl>");
            sb6.append(com.tencent.mm.sdk.platformtools.da.a(wm2Var.getString(2)));
            sb6.append("</iconUrl><desc>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(wm2Var.getString(3)));
            sb6.append("</desc><patMusicId>");
            sb6.append(com.tencent.mm.sdk.platformtools.x8.p(wm2Var.getString(5)));
            sb6.append("</patMusicId>");
            if (((rm2) wm2Var.getCustom(4)) != null) {
                sb6.append("<location><poiClassifyId>");
                sb6.append(com.tencent.mm.sdk.platformtools.x8.p(((rm2) wm2Var.getCustom(4)).getString(0)));
                sb6.append("</poiClassifyId><longitude>");
                sb6.append(((rm2) wm2Var.getCustom(4)).getFloat(1));
                sb6.append("</longitude><latitude>");
                sb6.append(((rm2) wm2Var.getCustom(4)).getFloat(2));
                sb6.append("</latitude></location>");
            }
            if (((po0) wm2Var.getCustom(6)) != null) {
                sb6.append("<event><topicId>");
                sb6.append(((po0) wm2Var.getCustom(6)).getString(0));
                sb6.append("</topicId><name>");
                sb6.append(com.tencent.mm.sdk.platformtools.x8.p(((po0) wm2Var.getCustom(6)).getString(1)));
                sb6.append("</name><creatorNickName>");
                sb6.append(com.tencent.mm.sdk.platformtools.x8.p(((po0) wm2Var.getCustom(6)).getString(2)));
                sb6.append("</creatorNickName><hiddenMark>");
                sb6.append(((po0) wm2Var.getCustom(6)).getLong(4));
                sb6.append("</hiddenMark><title>");
                sb6.append(com.tencent.mm.sdk.platformtools.x8.p(((po0) wm2Var.getCustom(6)).getString(5)));
                sb6.append("</title></event>");
            }
            if (((z04) wm2Var.getCustom(8)) != null) {
                sb6.append("<templateItem><templateTopicId>");
                sb6.append(((z04) wm2Var.getCustom(8)).getString(0));
                sb6.append("</templateTopicId><templateType>");
                sb6.append(((z04) wm2Var.getCustom(8)).getInteger(1));
                sb6.append("</templateType></templateItem>");
            }
            sb6.append("</finderTopic>");
        }
        return sb6.toString();
    }

    public static String i(l94 l94Var) {
        StringBuilder sb6 = new StringBuilder();
        if (l94Var != null) {
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(l94Var.getString(0))) {
                    sb6.append("<finderMegaVideo>");
                    sb6.append("<objectId>");
                    sb6.append(l94Var.getString(0));
                    sb6.append("</objectId>");
                    sb6.append("<objectNonceId>");
                    sb6.append(l94Var.getString(7));
                    sb6.append("</objectNonceId>");
                    sb6.append("<nickname>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(l94Var.getString(2)));
                    sb6.append("</nickname>");
                    sb6.append("<avatar>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(l94Var.getString(3)));
                    sb6.append("</avatar>");
                    sb6.append("<desc>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(l94Var.getString(4)));
                    sb6.append("</desc>");
                    sb6.append("<username>");
                    sb6.append(com.tencent.mm.sdk.platformtools.x8.p(l94Var.getString(1)));
                    sb6.append("</username>");
                    sb6.append("<mediaCount>");
                    sb6.append(l94Var.getInteger(5));
                    sb6.append("</mediaCount>");
                    sb6.append("<mediaList>");
                    Iterator it = l94Var.getList(6).iterator();
                    while (it.hasNext()) {
                        k94 k94Var = (k94) it.next();
                        String strA = !TextUtils.isEmpty(k94Var.getString(4)) ? com.tencent.mm.sdk.platformtools.da.a(k94Var.getString(4)) : com.tencent.mm.sdk.platformtools.da.a(k94Var.getString(1));
                        sb6.append("<media>");
                        sb6.append("<url>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(k94Var.getString(0)));
                        sb6.append("</url>");
                        sb6.append("<thumbUrl>");
                        sb6.append(com.tencent.mm.sdk.platformtools.da.a(k94Var.getString(1)));
                        sb6.append("</thumbUrl>");
                        sb6.append("<width>");
                        sb6.append(k94Var.getFloat(2));
                        sb6.append("</width>");
                        sb6.append("<height>");
                        sb6.append(k94Var.getFloat(3));
                        sb6.append("</height>");
                        sb6.append("<coverUrl>");
                        sb6.append(strA);
                        sb6.append("</coverUrl>");
                        sb6.append("<videoPlayDuration>");
                        sb6.append(k94Var.getInteger(5));
                        sb6.append("</videoPlayDuration>");
                        sb6.append("</media>");
                    }
                    sb6.append("</mediaList>");
                    sb6.append("<finderFeed>");
                    sb6.append("<objectId>");
                    sb6.append(l94Var.getString(8));
                    sb6.append("</objectId>");
                    sb6.append("<objectNonceId>");
                    sb6.append(l94Var.getString(9));
                    sb6.append("</objectNonceId>");
                    sb6.append("</finderFeed>");
                    sb6.append("</finderMegaVideo>");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "make content error! %s", e16.getMessage());
            }
        }
        return sb6.toString();
    }

    public static String j(m52 m52Var) {
        StringBuilder sb6 = new StringBuilder();
        if (m52Var != null) {
            try {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(m52Var.getString(3))) {
                    sb6.append("<finderThemeLiveStream>");
                    sb6.append("<mainTitle>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(m52Var.getString(0)));
                    sb6.append("</mainTitle>");
                    sb6.append("<subTitle>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(m52Var.getString(1)));
                    sb6.append("</subTitle>");
                    sb6.append("<imgUrl>");
                    sb6.append(com.tencent.mm.sdk.platformtools.da.a(m52Var.getString(2)));
                    sb6.append("</imgUrl>");
                    sb6.append("<themeId>");
                    sb6.append(m52Var.getString(3));
                    sb6.append("</themeId>");
                    sb6.append("</finderThemeLiveStream>");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "make content error! %s", e16.getMessage());
            }
        }
        return sb6.toString();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x05fe -> B:124:0x061d). Please report as a decompilation issue!!! */
    public static um2 k(String str, Map map) {
        um2 um2Var = new um2();
        try {
            String str2 = str + ".finderFeed";
            if (!map.isEmpty()) {
                if (map.containsKey(str2 + ".objectId")) {
                    String str3 = (String) map.get(str2 + ".objectId");
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    int i16 = 0;
                    um2Var.set(0, str3);
                    String str5 = (String) map.get(str2 + ".objectNonceId");
                    if (str5 == null) {
                        str5 = "";
                    }
                    um2Var.set(8, str5);
                    um2Var.set(5, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".feedType"), 0)));
                    String str6 = (String) map.get(str2 + ".nickname");
                    if (str6 == null) {
                        str6 = "";
                    }
                    um2Var.set(2, str6);
                    String str7 = (String) map.get(str2 + ".username");
                    if (str7 == null) {
                        str7 = "";
                    }
                    um2Var.set(1, str7);
                    String str8 = (String) map.get(str2 + ".avatar");
                    if (str8 == null) {
                        str8 = "";
                    }
                    um2Var.set(3, str8);
                    String str9 = (String) map.get(str2 + ".desc");
                    if (str9 != null) {
                        str4 = str9;
                    }
                    um2Var.set(4, str4);
                    um2Var.set(6, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".mediaCount"), 0)));
                    um2Var.set(9, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.E1((String) map.get(str2 + ".localId"))));
                    um2Var.set(13, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".authIconType"), 0)));
                    um2Var.set(14, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".authIconUrl")));
                    int i17 = 0;
                    for (int i18 = 6; i17 < um2Var.getInteger(i18); i18 = 6) {
                        sm2 sm2Var = new sm2();
                        String str10 = str2 + ".mediaList.media";
                        if (i17 > 0) {
                            str10 = str10 + i17;
                        }
                        sm2Var.set(i16, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str10 + ".mediaType"))));
                        sm2Var.set(1, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str10 + ".url")));
                        sm2Var.set(2, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str10 + ".thumbUrl")));
                        sm2Var.set(8, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str10 + ".coverUrl")));
                        sm2Var.set(6, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str10 + ".fullCoverUrl")));
                        sm2Var.set(7, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str10 + ".fullClipInset")));
                        sm2Var.set(3, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1((String) map.get(str10 + ".width"))));
                        sm2Var.set(4, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1((String) map.get(str10 + ".height"))));
                        sm2Var.set(5, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str10 + ".videoPlayDuration"))));
                        um2Var.getList(7).add(sm2Var);
                        i17++;
                        i16 = 0;
                    }
                    String str11 = str2 + ".megaVideo";
                    um2Var.set(10, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str11 + ".objectId")));
                    um2Var.set(11, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str11 + ".objectNonceId")));
                    um2Var.set(12, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".bizUsername")));
                    um2Var.set(15, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".bizNickname")));
                    um2Var.set(16, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".bizAvatar")));
                    um2Var.set(17, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".bizUsernameV2")));
                    um2Var.set(18, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".bizAuthIconType"))));
                    um2Var.set(19, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".bizAuthIconUrl")));
                    um2Var.set(20, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".coverEffectType"))));
                    um2Var.set(21, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".coverEffectText")));
                    um2Var.set(22, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".finderForwardSource")));
                    um2Var.set(23, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".contactJumpInfoStr")));
                    um2Var.set(24, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".ecSource")));
                    um2Var.set(31, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".content_type"))));
                    if (um2Var.getInteger(31) == 1) {
                        um2Var.set(25, Integer.valueOf(um2Var.getInteger(25) | 4));
                    }
                    String strS1 = com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".shareBypData"));
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(strS1)) {
                        um2Var.set(26, new com.tencent.mm.protobuf.g(Base64.decode(strS1, 2)));
                    }
                    um2Var.set(27, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".lastGMsgID")));
                    um2Var.set(29, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".sourceCommentScene"))));
                    String strS12 = com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".finderShareExtInfo"));
                    if (!strS12.isEmpty()) {
                        um2Var.set(30, (qm2) new qm2().fromJson(strS12));
                    }
                    try {
                        if (map.containsKey(str2 + ".newlifeShareExtInfo.content")) {
                            um2Var.set(28, u(map, str2 + ".newlifeShareExtInfo.content", um2Var.getInteger(6)));
                        } else {
                            if (map.containsKey(str2 + ".newlifeShareExtInfo")) {
                                um2Var.set(28, u(map, str2 + ".newlifeShareExtInfo", um2Var.getInteger(6)));
                            }
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "parse newlifeShareExtInfo error! %s", e16.getMessage());
                    }
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "parse error! %s", e17.getMessage());
        }
        return um2Var;
    }

    public static nm2 l(String str, Map map) {
        String str2;
        String str3;
        String str4;
        String str5;
        nm2 nm2Var = new nm2();
        String str6 = str + ".finderColumn";
        if (map.isEmpty()) {
            nm2Var.set(0, "");
            nm2Var.set(1, "");
            nm2Var.set(2, "");
            nm2Var.set(5, null);
        } else {
            String str7 = (String) map.get(str6 + ".cardbuffer");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str7 == null) {
                str7 = "";
            }
            nm2Var.set(5, new com.tencent.mm.protobuf.g(Base64.decode(str7, 0)));
            String str8 = (String) map.get(str6 + ".iconUrl");
            if (str8 == null) {
                str8 = "";
            }
            String str9 = (String) map.get(str6 + ".iconUrl_1");
            if (str9 == null) {
                str9 = "";
            }
            String str10 = (String) map.get(str6 + ".iconUrl_2");
            if (str10 == null) {
                str10 = "";
            }
            String str11 = (String) map.get(str6 + ".iconUrl_3");
            if (str11 == null) {
                str11 = "";
            }
            String[] strArrSplit = str8.split("&token");
            nm2Var.getList(3).add(strArrSplit[0]);
            LinkedList list = nm2Var.getList(4);
            if (strArrSplit.length > 1) {
                str2 = "&token" + strArrSplit[1];
            } else {
                str2 = "";
            }
            list.add(str2);
            String[] strArrSplit2 = str9.split("&token");
            nm2Var.getList(3).add(strArrSplit2[0]);
            LinkedList list2 = nm2Var.getList(4);
            if (strArrSplit2.length > 1) {
                str3 = "&token" + strArrSplit2[1];
            } else {
                str3 = "";
            }
            list2.add(str3);
            String[] strArrSplit3 = str10.split("&token");
            nm2Var.getList(3).add(strArrSplit3[0]);
            LinkedList list3 = nm2Var.getList(4);
            if (strArrSplit3.length > 1) {
                str4 = "&token" + strArrSplit3[1];
            } else {
                str4 = "";
            }
            list3.add(str4);
            String[] strArrSplit4 = str11.split("&token");
            nm2Var.getList(3).add(strArrSplit4[0]);
            LinkedList list4 = nm2Var.getList(4);
            if (strArrSplit4.length > 1) {
                str5 = "&token" + strArrSplit4[1];
            } else {
                str5 = "";
            }
            list4.add(str5);
            String str12 = (String) map.get(str6 + ".cardId");
            if (str12 == null) {
                str12 = "";
            }
            nm2Var.set(0, str12);
            String str13 = (String) map.get(str6 + ".title");
            if (str13 == null) {
                str13 = "";
            }
            nm2Var.set(1, str13);
            String str14 = (String) map.get(str6 + ".secondTitle");
            nm2Var.set(2, str14 != null ? str14 : "");
        }
        return nm2Var;
    }

    public static s12 m(String str, Map map) {
        s12 s12Var = new s12();
        try {
            String str2 = str + ".finderLive";
            if (!map.isEmpty()) {
                if (map.containsKey(str2 + ".finderLiveID")) {
                    String str3 = (String) map.get(str2 + ".finderLiveID");
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    s12Var.set(0, str3);
                    String str5 = (String) map.get(str2 + ".finderUsername");
                    if (str5 == null) {
                        str5 = "";
                    }
                    s12Var.set(1, str5);
                    String str6 = (String) map.get(str2 + ".finderObjectID");
                    if (str6 == null) {
                        str6 = "";
                    }
                    s12Var.set(2, str6);
                    String str7 = (String) map.get(str2 + ".nickname");
                    if (str7 == null) {
                        str7 = "";
                    }
                    s12Var.set(3, str7);
                    String str8 = (String) map.get(str2 + ".desc");
                    if (str8 == null) {
                        str8 = "";
                    }
                    s12Var.set(4, str8);
                    String str9 = (String) map.get(str2 + ".media.coverUrl");
                    if (str9 == null) {
                        str9 = "";
                    }
                    s12Var.set(5, str9.replace("&amp;", "&"));
                    s12Var.set(7, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1((String) map.get(str2 + ".media.height"))));
                    s12Var.set(6, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1((String) map.get(str2 + ".media.width"))));
                    String str10 = (String) map.get(str2 + ".headUrl");
                    if (str10 == null) {
                        str10 = "";
                    }
                    s12Var.set(11, str10);
                    String str11 = (String) map.get(str2 + ".finderNonceID");
                    if (str11 != null) {
                        str4 = str11;
                    }
                    s12Var.set(12, str4);
                    s12Var.set(13, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".liveStatus"), 0)));
                    s12Var.set(15, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".sourceType"), 0)));
                    String str12 = (String) map.get(str2 + ".liveSourceTypeStr");
                    if (s12Var.getInteger(15) == 0 && !com.tencent.mm.sdk.platformtools.x8.K0(str12)) {
                        s12Var.set(15, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1(str12, 0)));
                    }
                    s12Var.set(18, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".authIconType"))));
                    if (s12Var.getInteger(18) == 0) {
                        s12Var.set(18, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1(com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".authIconTypeStr")))));
                    }
                    s12Var.set(17, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".authIconUrl")));
                    s12Var.set(19, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".bindType"))));
                    s12Var.set(20, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".bizUsername")));
                    s12Var.set(21, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".bizNickname")));
                    s12Var.set(22, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".chargeFlag"))));
                    s12Var.set(25, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".liveNickname")));
                    s12Var.set(26, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".liveUsername")));
                    s12Var.set(27, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".byPassInfoString")));
                    s12Var.set(28, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".relayIndex")));
                    s12Var.set(29, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".eventNickname")));
                    s12Var.set(30, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".eventHeadUrl")));
                    s12Var.set(31, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".eventId")));
                    s12Var.set(32, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".participantIdentity")));
                    s12Var.set(33, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".eventStatus")));
                    s12Var.set(34, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".streamStatus")));
                    s12Var.set(35, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".coverEffectType"))));
                    s12Var.set(36, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".coverEffectText")));
                    s12Var.set(37, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".chatroomId")));
                    s12Var.set(38, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".liveFlag"))));
                    s12Var.set(39, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".replayStatus"))));
                    s12Var.set(40, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".tailTagURL")));
                    s12Var.set(41, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".lastGMsgID")));
                    s12Var.set(42, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".enterSessionId")));
                    s12Var.set(44, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".shareScene"))));
                    if (s12Var.getInteger(13) != 1 && s12Var.getInteger(13) != 2) {
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.FinderShareParser", "[parseFinderLive] shareObject.liveStatus = " + s12Var.getInteger(13));
                        s12Var.set(13, 1);
                    }
                    s12Var.set(14, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".extFlag"))));
                    s12Var.set(16, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".ecSource")));
                    String strS1 = com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".instantDiscountActivityExtra.activityKey"));
                    String strS12 = com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".instantDiscountActivityExtra.coverMaskImageURL"));
                    vp3 vp3Var = new vp3();
                    vp3Var.set(0, strS1);
                    vp3Var.set(1, strS12);
                    s12Var.set(43, vp3Var);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "parse error! %s", e16.getMessage());
        }
        return s12Var;
    }

    public static vm2 n(String str, Map map) {
        vm2 vm2Var = new vm2();
        String str2 = str + ".finderpoirelatedstream";
        if (map.isEmpty()) {
            vm2Var.set(1, "");
            vm2Var.set(0, "");
            vm2Var.set(2, "");
            vm2Var.set(3, "");
            vm2Var.set(4, "");
            vm2Var.set(5, "");
            vm2Var.set(6, "");
            vm2Var.set(7, "");
        } else {
            String str3 = (String) map.get(str2 + ".longitudeString");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            vm2Var.set(1, str3);
            String str4 = (String) map.get(str2 + ".latitudeString");
            if (str4 == null) {
                str4 = "";
            }
            vm2Var.set(0, str4);
            String str5 = (String) map.get(str2 + ".poiName");
            if (str5 == null) {
                str5 = "";
            }
            vm2Var.set(2, str5);
            String str6 = (String) map.get(str2 + ".poiScaleString");
            if (str6 == null) {
                str6 = "";
            }
            vm2Var.set(3, str6);
            String str7 = (String) map.get(str2 + ".address");
            if (str7 == null) {
                str7 = "";
            }
            vm2Var.set(4, str7);
            String str8 = (String) map.get(str2 + ".infoUrl");
            if (str8 == null) {
                str8 = "";
            }
            vm2Var.set(5, str8);
            String str9 = (String) map.get(str2 + ".poiClassifyId");
            if (str9 == null) {
                str9 = "";
            }
            vm2Var.set(6, str9);
            String str10 = (String) map.get(str2 + ".poiCategories");
            vm2Var.set(7, str10 != null ? str10 : "");
        }
        return vm2Var;
    }

    public static om2 o(String str, Map map) {
        om2 om2Var = new om2();
        String str2 = str + ".finderCollection";
        if (map != null && !map.isEmpty()) {
            om2Var.set(4, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".feedCount"), 0)));
            om2Var.set(5, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".collectionTopicType"), 0)));
            om2Var.set(6, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".paidCollectionType"), 0)));
            om2Var.set(7, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".price"), 0)));
            String str3 = (String) map.get(str2 + ".title");
            if (str3 == null) {
                str3 = "";
            }
            om2Var.set(1, str3);
            om2Var.set(0, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.p0((String) map.get(str2 + ".collectionId"), 0L)));
            String str4 = (String) map.get(str2 + ".thumbUrl");
            if (str4 == null) {
                str4 = "";
            }
            om2Var.set(3, str4);
            String str5 = (String) map.get(str2 + ".collectionDesc");
            if (str5 == null) {
                str5 = "";
            }
            om2Var.set(2, str5);
            String str6 = (String) map.get(str2 + ".authorUsername");
            if (str6 == null) {
                str6 = "";
            }
            om2Var.set(8, str6);
            String str7 = (String) map.get(str2 + ".nickname");
            if (str7 == null) {
                str7 = "";
            }
            om2Var.set(9, str7);
            String str8 = (String) map.get(str2 + ".avatarURL");
            if (str8 == null) {
                str8 = "";
            }
            om2Var.set(10, str8);
            String str9 = (String) map.get(str2 + ".authIconURL");
            om2Var.set(11, str9 != null ? str9 : "");
            om2Var.set(12, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".authIconType"), 0)));
            om2Var.set(13, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".sourceCommentScene"), 0)));
        }
        return om2Var;
    }

    public static wm2 p(String str, Map map) {
        wm2 wm2Var = new wm2();
        String str2 = str + ".finderTopic";
        if (map.isEmpty()) {
            wm2Var.set(0, "");
            wm2Var.set(1, -1);
            wm2Var.set(2, "");
            wm2Var.set(3, "");
            wm2Var.set(4, new rm2());
            wm2Var.set(7, "");
        } else {
            String str3 = (String) map.get(str2 + ".topic");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            wm2Var.set(0, str3);
            wm2Var.set(1, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".topicType"), -1)));
            String str4 = (String) map.get(str2 + ".iconUrl");
            if (str4 == null) {
                str4 = "";
            }
            wm2Var.set(2, str4);
            String str5 = (String) map.get(str2 + ".desc");
            if (str5 == null) {
                str5 = "";
            }
            wm2Var.set(3, str5);
            String str6 = (String) map.get(str2 + ".patMusicId");
            if (str6 == null) {
                str6 = "";
            }
            wm2Var.set(5, str6);
            String str7 = (String) map.get(str2 + ".fromFeedId");
            if (str7 == null) {
                str7 = "";
            }
            wm2Var.set(7, str7);
            rm2 rm2Var = new rm2();
            rm2Var.set(0, (String) map.get(str2 + ".location.poiClassifyId"));
            rm2Var.set(1, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.K((String) map.get(str2 + ".location.longitude"), 0.0f)));
            rm2Var.set(2, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.K((String) map.get(str2 + ".location.latitude"), 0.0f)));
            wm2Var.set(4, rm2Var);
            if (map.get(str2 + ".event.topicId") != null) {
                po0 po0Var = new po0();
                String str8 = (String) map.get(str2 + ".event.topicId");
                if (str8 == null) {
                    str8 = "";
                }
                po0Var.set(0, str8);
                String str9 = (String) map.get(str2 + ".event.name");
                if (str9 == null) {
                    str9 = "";
                }
                po0Var.set(1, str9);
                String str10 = (String) map.get(str2 + ".event.creatorNickName");
                if (str10 == null) {
                    str10 = "";
                }
                po0Var.set(2, str10);
                po0Var.set(4, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.U((String) map.get(str2 + ".event.hiddenMark"), 0L)));
                String str11 = (String) map.get(str2 + ".event.title");
                if (str11 == null) {
                    str11 = "";
                }
                po0Var.set(5, str11);
                wm2Var.set(6, po0Var);
            }
            if (map.get(str2 + ".templateItem.templateTopicId") != null) {
                z04 z04Var = new z04();
                String str12 = (String) map.get(str2 + ".templateItem.templateTopicId");
                z04Var.set(0, str12 != null ? str12 : "");
                z04Var.set(1, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".templateItem.templateType"), 0)));
                wm2Var.set(8, z04Var);
            }
        }
        return wm2Var;
    }

    public static wm2 q(String str, Map map) {
        wm2 wm2Var = new wm2();
        String str2 = str + ".finderTopicShareItem";
        if (map.isEmpty()) {
            wm2Var.set(0, "");
            wm2Var.set(1, -1);
            wm2Var.set(2, "");
            wm2Var.set(3, "");
            wm2Var.set(4, new rm2());
        } else {
            String str3 = (String) map.get(str2 + ".topic");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            wm2Var.set(0, str3);
            wm2Var.set(1, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".topicType"), -1)));
            String str4 = (String) map.get(str2 + ".iconUrl");
            if (str4 == null) {
                str4 = "";
            }
            wm2Var.set(2, str4);
            String str5 = (String) map.get(str2 + ".desc");
            if (str5 == null) {
                str5 = "";
            }
            wm2Var.set(3, str5);
            String str6 = (String) map.get(str2 + ".fromFeedId");
            if (str6 == null) {
                str6 = "";
            }
            wm2Var.set(7, str6);
            String str7 = (String) map.get(str2 + ".patMusicId");
            if (str7 == null) {
                str7 = "";
            }
            wm2Var.set(5, str7);
            rm2 rm2Var = new rm2();
            rm2Var.set(0, (String) map.get(str2 + ".location.poiClassifyId"));
            rm2Var.set(1, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.K((String) map.get(str2 + ".location.longitude"), 0.0f)));
            rm2Var.set(2, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.K((String) map.get(str2 + ".location.latitude"), 0.0f)));
            wm2Var.set(4, rm2Var);
            if (map.get(str2 + ".event.topicId") != null) {
                po0 po0Var = new po0();
                String str8 = (String) map.get(str2 + ".event.topicId");
                if (str8 == null) {
                    str8 = "";
                }
                po0Var.set(0, str8);
                String str9 = (String) map.get(str2 + ".event.name");
                if (str9 == null) {
                    str9 = "";
                }
                po0Var.set(1, str9);
                String str10 = (String) map.get(str2 + ".event.creatorNickName");
                if (str10 == null) {
                    str10 = "";
                }
                po0Var.set(2, str10);
                po0Var.set(4, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.U((String) map.get(str2 + ".event.hiddenMark"), 0L)));
                String str11 = (String) map.get(str2 + ".event.title");
                if (str11 == null) {
                    str11 = "";
                }
                po0Var.set(5, str11);
                wm2Var.set(6, po0Var);
            }
            if (map.get(str2 + ".templateItem.templateTopicId") != null) {
                z04 z04Var = new z04();
                String str12 = (String) map.get(str2 + ".templateItem.templateTopicId");
                z04Var.set(0, str12 != null ? str12 : "");
                z04Var.set(1, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.O((String) map.get(str2 + ".templateItem.templateType"), 0)));
                wm2Var.set(8, z04Var);
            }
        }
        return wm2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x03c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.um2 r(java.lang.String r18, java.util.Map r19) {
        /*
            Method dump skipped, instructions count: 981
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pp2.h4.r(java.lang.String, java.util.Map):wq4.um2");
    }

    public static m52 s(String str, Map map) {
        m52 m52Var = new m52();
        try {
            String str2 = str + ".finderThemeLiveStream";
            if (!map.isEmpty()) {
                if (map.containsKey(str2 + ".themeId")) {
                    String str3 = (String) map.get(str2 + ".mainTitle");
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    m52Var.set(0, str3);
                    String str5 = (String) map.get(str2 + ".subTitle");
                    if (str5 == null) {
                        str5 = "";
                    }
                    m52Var.set(1, str5);
                    String str6 = (String) map.get(str2 + ".imgUrl");
                    if (str6 == null) {
                        str6 = "";
                    }
                    m52Var.set(2, str6);
                    String str7 = (String) map.get(str2 + ".themeId");
                    if (str7 != null) {
                        str4 = str7;
                    }
                    m52Var.set(3, str4);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "parseLiveTheme: parse error! %s", e16.getMessage());
        }
        return m52Var;
    }

    public static l94 t(String str, Map map) {
        l94 l94Var = new l94();
        try {
            String str2 = str + ".finderMegaVideo";
            if (!map.isEmpty()) {
                if (map.containsKey(str2 + ".objectId")) {
                    String str3 = (String) map.get(str2 + ".objectId");
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    l94Var.set(0, str3);
                    String str5 = (String) map.get(str2 + ".objectNonceId");
                    if (str5 == null) {
                        str5 = "";
                    }
                    l94Var.set(7, str5);
                    String str6 = (String) map.get(str2 + ".nickname");
                    if (str6 == null) {
                        str6 = "";
                    }
                    l94Var.set(2, str6);
                    String str7 = (String) map.get(str2 + ".username");
                    if (str7 == null) {
                        str7 = "";
                    }
                    l94Var.set(1, str7);
                    String str8 = (String) map.get(str2 + ".avatar");
                    if (str8 == null) {
                        str8 = "";
                    }
                    l94Var.set(3, str8);
                    String str9 = (String) map.get(str2 + ".desc");
                    if (str9 == null) {
                        str9 = "";
                    }
                    l94Var.set(4, str9);
                    l94Var.set(5, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".mediaCount"), 0)));
                    int i16 = 0;
                    for (int i17 = 5; i16 < l94Var.getInteger(i17); i17 = 5) {
                        k94 k94Var = new k94();
                        String str10 = str2 + ".mediaList.media";
                        if (i16 > 0) {
                            str10 = str10 + i16;
                        }
                        String str11 = (String) map.get(str10 + ".url");
                        if (str11 == null) {
                            str11 = "";
                        }
                        k94Var.set(0, str11);
                        String str12 = (String) map.get(str10 + ".thumbUrl");
                        if (str12 == null) {
                            str12 = "";
                        }
                        k94Var.set(1, str12);
                        k94Var.set(2, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1((String) map.get(str10 + ".width"))));
                        k94Var.set(3, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1((String) map.get(str10 + ".height"))));
                        String str13 = (String) map.get(str10 + ".coverUrl");
                        if (str13 == null) {
                            str13 = "";
                        }
                        k94Var.set(4, str13);
                        k94Var.set(5, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str10 + ".videoPlayDuration"), 0)));
                        l94Var.getList(6).add(k94Var);
                        i16++;
                    }
                    String str14 = str2 + ".finderFeed";
                    String str15 = (String) map.get(str14 + ".objectId");
                    if (str15 == null) {
                        str15 = "";
                    }
                    l94Var.set(8, str15);
                    String str16 = (String) map.get(str14 + ".objectNonceId");
                    if (str16 != null) {
                        str4 = str16;
                    }
                    l94Var.set(9, str4);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "parse error! %s", e16.getMessage());
        }
        return l94Var;
    }

    public static zj4 u(Map map, String str, int i16) {
        zj4 zj4Var = new zj4();
        int i17 = 0;
        zj4Var.set(0, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str + ".createTime"), 0)));
        zj4Var.set(4, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str + ".commentEggCount"), 0)));
        zj4Var.set(5, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str + ".activityType"), 0)));
        zj4Var.set(6, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str + ".isInnerQuickShare"), 0)));
        if (map.containsKey(str + ".desc")) {
            String str2 = str + ".desc";
            zj4Var.set(2, new fc2());
            ((fc2) zj4Var.getCustom(2)).set(3, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".fromRichPublisher"), 0)));
            ((fc2) zj4Var.getCustom(2)).set(2, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str2 + ".pictureCutRatio"))));
            ((fc2) zj4Var.getCustom(2)).set(6, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str2 + ".pictureCutRatioForFinder"))));
            ((fc2) zj4Var.getCustom(2)).set(0, com.tencent.mm.sdk.platformtools.x8.z1((String) map.get(str2 + ".richTextJson"), new Object[0]));
            ((fc2) zj4Var.getCustom(2)).set(1, com.tencent.mm.sdk.platformtools.x8.z1((String) map.get(str2 + ".richTextTitle"), new Object[0]));
            int i18 = 0;
            while (i18 < i16) {
                nj4 nj4Var = new nj4();
                String str3 = str2 + ".customCropInfo";
                if (i18 > 0) {
                    str3 = str3 + i18;
                }
                nj4Var.set(i17, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str3 + ".cropTop"))));
                nj4Var.set(2, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str3 + ".cropBottom"))));
                nj4Var.set(1, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str3 + ".cropLeft"))));
                nj4Var.set(3, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str3 + ".cropRight"))));
                nj4Var.set(4, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str3 + ".imageWidth"), 0)));
                nj4Var.set(5, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str3 + ".imageHeight"), 0)));
                ((fc2) zj4Var.getCustom(2)).getList(8).add(nj4Var);
                i18++;
                i17 = 0;
            }
        }
        String str4 = str + ".info";
        if (map.containsKey(str4)) {
            gc2 gc2Var = new gc2();
            for (int i19 = 0; i19 < i16; i19++) {
                nj4 nj4Var2 = new nj4();
                String str5 = str4 + ".pictureCropInfo";
                if (i19 > 0) {
                    str5 = str5 + i19;
                }
                nj4Var2.set(0, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str5 + ".cropTop"))));
                nj4Var2.set(2, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str5 + ".cropBottom"))));
                nj4Var2.set(1, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str5 + ".cropLeft"))));
                nj4Var2.set(3, Double.valueOf(com.tencent.mm.sdk.platformtools.x8.A1((String) map.get(str5 + ".cropRight"))));
                nj4Var2.set(4, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str5 + ".imageWidth"), 0)));
                nj4Var2.set(5, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str5 + ".imageHeight"), 0)));
                gc2Var.getList(9).add(nj4Var2);
            }
            zj4Var.set(1, gc2Var);
        }
        return zj4Var;
    }

    public static vi2 v(String str, Map map) {
        vi2 vi2Var = new vi2();
        try {
            String str2 = str + ".finderLiveProductShare";
            if (!map.isEmpty()) {
                vi2Var.set(0, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".finderLiveID")));
                vi2Var.set(1, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".finderUsername")));
                vi2Var.set(2, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".finderObjectID")));
                vi2Var.set(3, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".finderNonceID")));
                vi2Var.set(4, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".liveStatus")));
                vi2Var.set(5, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".appId")));
                vi2Var.set(6, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".pagePath")));
                vi2Var.set(7, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".productId")));
                vi2Var.set(8, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".coverUrl")));
                vi2Var.set(9, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".productTitle")));
                vi2Var.set(10, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".marketPrice"))));
                vi2Var.set(11, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".sellingPrice"))));
                vi2Var.set(12, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".platformHeadImg")));
                vi2Var.set(13, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".platformName")));
                vi2Var.set(14, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".shopWindowId")));
                vi2Var.set(15, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".flashSalePrice"))));
                vi2Var.set(16, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.E1((String) map.get(str2 + ".flashSaleEndTime"))));
                vi2Var.set(17, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".ecSource")));
                vi2Var.set(18, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".sellingPriceWording")));
                vi2Var.set(19, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".platformIconURL")));
                vi2Var.set(20, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".firstProductTagURL")));
                vi2Var.set(21, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1((String) map.get(str2 + ".firstProductTagAspectRatioString"))));
                vi2Var.set(22, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".secondProductTagURL")));
                vi2Var.set(23, Float.valueOf(com.tencent.mm.sdk.platformtools.x8.B1((String) map.get(str2 + ".secondProductTagAspectRatioString"))));
                vi2Var.set(24, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".firstGuaranteeWording")));
                vi2Var.set(25, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".secondGuaranteeWording")));
                vi2Var.set(26, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".thirdGuaranteeWording")));
                vi2Var.set(27, Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.y((String) map.get(str2 + ".isPriceBeginShow"), false)));
                vi2Var.set(28, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".lastGMsgID")));
                vi2Var.set(29, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".discountWording")));
                vi2Var.set(30, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".promoterKey")));
                vi2Var.set(32, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".priceSuffixDescription")));
                vi2Var.set(33, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".productCardKey")));
                vi2Var.set(34, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".isWxShop")));
                vi2Var.set(35, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".brandIconUrl")));
                vi2Var.set(36, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".rIconUrl")));
                vi2Var.set(37, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".rIconUrlDarkMode")));
                vi2Var.set(38, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".topShopIconUrl")));
                vi2Var.set(39, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".topShopIconUrlDarkMode")));
                vi2Var.set(40, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".simplifyTopShopIconUrl")));
                vi2Var.set(41, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".simplifyTopShopIconUrlDarkmode")));
                vi2Var.set(42, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".topShopIconWidth"))));
                vi2Var.set(43, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".topShopIconHeight"))));
                vi2Var.set(44, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".simplifyTopShopIconWidth"))));
                vi2Var.set(45, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.C1((String) map.get(str2 + ".simplifyTopShopIconHeight"))));
                vi2Var.set(46, com.tencent.mm.sdk.platformtools.x8.s1((String) map.get(str2 + ".maskPriceWording")));
                for (int i16 = 0; i16 < 10; i16++) {
                    String str3 = str2 + ".showBoxItemStringList.showBoxItemString";
                    if (i16 > 0) {
                        str3 = str3 + i16;
                    }
                    if (!map.containsKey(str3)) {
                        break;
                    }
                    byte[] bArrDecode = Base64.decode((String) map.get(str3), 2);
                    zs5 zs5Var = new zs5();
                    if (bArrDecode != null) {
                        try {
                            zs5Var.parseFrom(bArrDecode);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "parse error! %s", e16.getMessage());
                        }
                    }
                    vi2Var.getList(31).add(zs5Var);
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "parse error! %s", e17.getMessage());
        }
        return vi2Var;
    }

    public static ln2 w(String str, Map map) {
        ln2 ln2Var = new ln2();
        try {
            String str2 = str + ".finderShopWindowShare";
            if (!map.isEmpty()) {
                String str3 = (String) map.get(str2 + ".finderUsername");
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                ln2Var.set(0, str3);
                String str5 = (String) map.get(str2 + ".avatar");
                if (str5 == null) {
                    str5 = "";
                }
                ln2Var.set(1, str5);
                String str6 = (String) map.get(str2 + ".nickname");
                if (str6 == null) {
                    str6 = "";
                }
                ln2Var.set(2, str6);
                String str7 = (String) map.get(str2 + ".commodityInStockCount");
                if (str7 == null) {
                    str7 = "";
                }
                ln2Var.set(3, str7);
                String str8 = (String) map.get(str2 + ".appId");
                if (str8 == null) {
                    str8 = "";
                }
                ln2Var.set(4, str8);
                String str9 = (String) map.get(str2 + ".path");
                if (str9 == null) {
                    str9 = "";
                }
                ln2Var.set(5, str9);
                String str10 = (String) map.get(str2 + ".appUsername");
                if (str10 == null) {
                    str10 = "";
                }
                ln2Var.set(6, str10);
                ln2Var.set(7, com.tencent.mm.sdk.platformtools.x8.U1((String) map.get(str2 + ".query")));
                String str11 = (String) map.get(str2 + ".liteAppId");
                if (str11 == null) {
                    str11 = "";
                }
                ln2Var.set(8, str11);
                String str12 = (String) map.get(str2 + ".liteAppPath");
                if (str12 == null) {
                    str12 = "";
                }
                ln2Var.set(9, str12);
                ln2Var.set(10, com.tencent.mm.sdk.platformtools.x8.U1((String) map.get(str2 + ".liteAppQuery")));
                String str13 = (String) map.get(str2 + ".platformTagURL");
                if (str13 == null) {
                    str13 = "";
                }
                ln2Var.set(11, str13);
                String str14 = (String) map.get(str2 + ".saleWording");
                if (str14 == null) {
                    str14 = "";
                }
                ln2Var.set(13, str14);
                xe5 xe5Var = new xe5();
                xe5Var.set(0, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".reputationInfo.hasReputationInfo"), 0)));
                xe5Var.set(1, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".reputationInfo.reputationScore"), 0)));
                String str15 = (String) map.get(str2 + ".reputationInfo.reputationWording");
                if (str15 == null) {
                    str15 = "";
                }
                xe5Var.set(2, str15);
                String str16 = (String) map.get(str2 + ".reputationInfo.reputationLevelWording");
                if (str16 == null) {
                    str16 = "";
                }
                xe5Var.set(5, str16);
                String str17 = (String) map.get(str2 + ".reputationInfo.reputationTextColor");
                if (str17 == null) {
                    str17 = "";
                }
                xe5Var.set(4, str17);
                String str18 = (String) map.get(str2 + ".reputationInfo.reputationBackgroundColor");
                if (str18 == null) {
                    str18 = "";
                }
                xe5Var.set(3, str18);
                ln2Var.set(12, xe5Var);
                String str19 = (String) map.get(str2 + ".lastGMsgID");
                if (str19 == null) {
                    str19 = "";
                }
                ln2Var.set(15, str19);
                String str20 = (String) map.get(str2 + ".profileTypeWording");
                if (str20 == null) {
                    str20 = "";
                }
                ln2Var.set(16, str20);
                String str21 = (String) map.get(str2 + ".saleWordingExtra");
                if (str21 == null) {
                    str21 = "";
                }
                ln2Var.set(17, str21);
                String str22 = (String) map.get(str2 + ".isWxShop");
                if (str22 == null) {
                    str22 = "";
                }
                ln2Var.set(18, str22);
                String str23 = (String) map.get(str2 + ".platformIconUrl");
                if (str23 == null) {
                    str23 = "";
                }
                ln2Var.set(19, str23);
                String str24 = (String) map.get(str2 + ".brandIconUrl");
                if (str24 == null) {
                    str24 = "";
                }
                ln2Var.set(20, str24);
                String str25 = (String) map.get(str2 + ".description");
                if (str25 == null) {
                    str25 = "";
                }
                ln2Var.set(22, str25);
                String str26 = (String) map.get(str2 + ".backgroundUrl");
                if (str26 == null) {
                    str26 = "";
                }
                ln2Var.set(21, str26);
                String str27 = (String) map.get(str2 + ".darkModePlatformIconUrl");
                if (str27 == null) {
                    str27 = "";
                }
                ln2Var.set(23, str27);
                String str28 = (String) map.get(str2 + ".rIconUrl");
                if (str28 == null) {
                    str28 = "";
                }
                ln2Var.set(24, str28);
                String str29 = (String) map.get(str2 + ".rIconUrlDarkMode");
                if (str29 == null) {
                    str29 = "";
                }
                ln2Var.set(25, str29);
                String str30 = (String) map.get(str2 + ".rWords");
                if (str30 == null) {
                    str30 = "";
                }
                ln2Var.set(26, str30);
                String str31 = (String) map.get(str2 + ".topShopIconUrl");
                if (str31 == null) {
                    str31 = "";
                }
                ln2Var.set(27, str31);
                String str32 = (String) map.get(str2 + ".topShopIconUrlDarkMode");
                if (str32 == null) {
                    str32 = "";
                }
                ln2Var.set(28, str32);
                String str33 = (String) map.get(str2 + ".simplifyTopShopIconUrl");
                if (str33 == null) {
                    str33 = "";
                }
                ln2Var.set(29, str33);
                String str34 = (String) map.get(str2 + ".simplifyTopShopIconUrlDarkmode");
                if (str34 != null) {
                    str4 = str34;
                }
                ln2Var.set(30, str4);
                ln2Var.set(31, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".topShopIconWidth"), 0)));
                ln2Var.set(32, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".topShopIconHeight"), 0)));
                ln2Var.set(33, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".simplifyTopShopIconWidth"), 0)));
                ln2Var.set(34, Integer.valueOf(com.tencent.mm.sdk.platformtools.x8.D1((String) map.get(str2 + ".simplifyTopShopIconHeight"), 0)));
                for (int i16 = 0; i16 < 3; i16++) {
                    String str35 = str2 + ".productImageURLList.productImageURL";
                    if (i16 > 0) {
                        str35 = str35 + i16;
                    }
                    if (!map.containsKey(str35)) {
                        break;
                    }
                    ln2Var.getList(14).add((String) map.get(str35));
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderShareParser", "parse error! %s", e16.getMessage());
        }
        return ln2Var;
    }
}
