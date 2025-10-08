package d52;

import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import wq4.ey0;
import wq4.ht0;
import wq4.hw3;
import wq4.l61;
import wq4.oc2;
import wq4.p82;
import wq4.r82;
import wq4.u51;
import wq4.v82;
import wq4.x82;
import wq4.z20;

/* loaded from: classes14.dex */
public final class c {
    private String field_aggregateTitle;
    private r82 field_aggregatedContacts;
    private FinderContact field_authorContact;
    private int field_businessType;
    private String field_clientMsgId;
    private z20 field_commentContentInfo;
    private int field_commentContentType;
    private long field_commentId;
    private ht0 field_commentMentionedUser;
    private FinderContact field_contact;
    private String field_content;
    private int field_createTime;
    private String field_description;
    private int field_extFlag;
    private v82 field_extInfo;
    private long field_fansId;
    private l61 field_finderIdentity;
    private String field_finderUserName;
    private int field_flag;
    private long field_followExpireTime;
    private int field_followFlag;
    private long field_followId;
    private ey0 field_followReason;
    private int field_forceUseContent;
    private String field_headUrl;
    private u51 field_help_promotion_info;
    private long field_id;
    private int field_interactionCount;
    private int field_isSilentMention;
    private FinderJumpInfo field_jumpInfo;
    private int field_jumpType;
    private long field_likeId;
    private hw3 field_likeInfo;
    private int field_likeType;
    private int field_mediaType;
    private String field_memberProviderFinderusername;
    private int field_mentionSubtype;
    private String field_nickname;
    private oc2 field_notify;
    private long field_objectId;
    private String field_objectNonceId;
    private long field_objectType;
    private int field_orderCount;
    private String field_refContent;
    private long field_refVideoObjectId;
    private String field_refVideoObjectNonceId;
    private int field_relationType;
    private String field_replayNickname;
    private String field_replayUsername;
    private FinderContact field_replyContact;
    private long field_rootCommentId;
    private String field_silentMentionEntityId;
    private int field_sourceType;
    private p82 field_svrMention;
    private long field_svrMentionId;
    private String field_svrReportInfo;
    private int field_thankIconType;
    private x82 field_thankInfo;
    private String field_thumbUrl;
    private int field_type;
    private int field_userVersion;
    private String field_username;

    public c(String str, String str2, int i16, String str3, int i17, String str4, long j16, long j17, long j18, int i18, String str5, int i19, int i26, String str6, oc2 oc2Var, String str7, String str8, String str9, int i27, String str10, FinderContact finderContact, FinderContact finderContact2, r82 r82Var, long j19, String str11, long j26, long j27, long j28, String str12, long j29, long j36, FinderContact finderContact3, int i28, ht0 ht0Var, int i29, v82 v82Var, long j37, String str13, int i36, hw3 hw3Var, x82 x82Var, int i37, l61 l61Var, int i38, int i39, ey0 ey0Var, int i46, int i47, String str14, int i48, long j38, String str15, int i49, u51 u51Var, p82 p82Var, int i56, String str16, String str17, int i57, z20 z20Var, int i58, FinderJumpInfo finderJumpInfo, int i59, int i66, i iVar) {
        String str18 = (i59 & 1) != 0 ? null : str;
        String str19 = (i59 & 2) != 0 ? null : str2;
        int i67 = (i59 & 4) != 0 ? 0 : i16;
        String str20 = (i59 & 8) != 0 ? null : str3;
        int i68 = (i59 & 16) != 0 ? 0 : i17;
        String str21 = (i59 & 32) != 0 ? null : str4;
        long j39 = (i59 & 64) != 0 ? 0L : j16;
        long j46 = (i59 & 128) != 0 ? 0L : j17;
        long j47 = (i59 & 256) != 0 ? 0L : j18;
        int i69 = (i59 & 512) != 0 ? 0 : i18;
        String str22 = (i59 & 1024) != 0 ? null : str5;
        int i76 = (i59 & 2048) != 0 ? 0 : i19;
        int i77 = (i59 & 4096) != 0 ? 0 : i26;
        String str23 = (i59 & 8192) != 0 ? null : str6;
        oc2 oc2Var2 = (i59 & 16384) != 0 ? null : oc2Var;
        String str24 = (i59 & 32768) != 0 ? null : str7;
        String str25 = (i59 & 65536) != 0 ? null : str8;
        String str26 = (i59 & 131072) != 0 ? null : str9;
        int i78 = (i59 & 262144) != 0 ? 0 : i27;
        String str27 = (i59 & 524288) != 0 ? null : str10;
        FinderContact finderContact4 = (i59 & 1048576) != 0 ? null : finderContact;
        FinderContact finderContact5 = (i59 & 2097152) != 0 ? null : finderContact2;
        r82 r82Var2 = (i59 & 4194304) != 0 ? null : r82Var;
        long j48 = (i59 & 8388608) != 0 ? 0L : j19;
        String str28 = (i59 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? null : str11;
        long j49 = (i59 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? 0L : j26;
        long j56 = (i59 & 67108864) != 0 ? 0L : j27;
        long j57 = (i59 & 134217728) != 0 ? 0L : j28;
        String str29 = (i59 & 268435456) != 0 ? null : str12;
        long j58 = (i59 & 536870912) != 0 ? 0L : j29;
        long j59 = (i59 & 1073741824) != 0 ? 0L : j36;
        FinderContact finderContact6 = (i59 & Integer.MIN_VALUE) != 0 ? null : finderContact3;
        int i79 = (i66 & 1) != 0 ? 0 : i28;
        ht0 ht0Var2 = (i66 & 2) != 0 ? null : ht0Var;
        int i86 = (i66 & 4) != 0 ? 0 : i29;
        v82 v82Var2 = (i66 & 8) != 0 ? null : v82Var;
        long j66 = (i66 & 16) != 0 ? 0L : j37;
        String str30 = (i66 & 32) != 0 ? null : str13;
        int i87 = (i66 & 64) != 0 ? 0 : i36;
        FinderContact finderContact7 = finderContact6;
        hw3 hw3Var2 = (i66 & 128) != 0 ? null : hw3Var;
        x82 x82Var2 = (i66 & 256) != 0 ? null : x82Var;
        int i88 = (i66 & 512) != 0 ? 0 : i37;
        l61 l61Var2 = (i66 & 1024) != 0 ? null : l61Var;
        int i89 = (i66 & 2048) != 0 ? 0 : i38;
        int i96 = (i66 & 4096) != 0 ? 0 : i39;
        ey0 ey0Var2 = (i66 & 8192) != 0 ? null : ey0Var;
        int i97 = (i66 & 16384) != 0 ? 0 : i46;
        int i98 = (i66 & 32768) != 0 ? 0 : i47;
        String str31 = (i66 & 65536) != 0 ? null : str14;
        int i99 = (i66 & 131072) != 0 ? 0 : i48;
        long j67 = (i66 & 262144) != 0 ? 0L : j38;
        String str32 = (i66 & 524288) != 0 ? null : str15;
        int i100 = (i66 & 1048576) != 0 ? 0 : i49;
        u51 u51Var2 = (i66 & 2097152) != 0 ? null : u51Var;
        p82 p82Var2 = (i66 & 4194304) != 0 ? null : p82Var;
        int i101 = (i66 & 8388608) != 0 ? 0 : i56;
        String str33 = (i66 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? null : str16;
        String str34 = (i66 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? null : str17;
        int i102 = (i66 & 67108864) != 0 ? 0 : i57;
        z20 z20Var2 = (i66 & 134217728) != 0 ? null : z20Var;
        int i103 = (i66 & 268435456) != 0 ? 0 : i58;
        FinderJumpInfo finderJumpInfo2 = (i66 & 536870912) != 0 ? null : finderJumpInfo;
        this.field_headUrl = str18;
        this.field_nickname = str19;
        this.field_type = i67;
        this.field_content = str20;
        this.field_createTime = i68;
        this.field_thumbUrl = str21;
        this.field_id = j39;
        this.field_objectId = j46;
        this.field_commentId = j47;
        this.field_flag = i69;
        this.field_refContent = str22;
        this.field_extFlag = i76;
        this.field_mediaType = i77;
        this.field_description = str23;
        this.field_notify = oc2Var2;
        this.field_replayUsername = str24;
        this.field_replayNickname = str25;
        this.field_objectNonceId = str26;
        this.field_userVersion = i78;
        this.field_username = str27;
        this.field_contact = finderContact4;
        this.field_replyContact = finderContact5;
        this.field_aggregatedContacts = r82Var2;
        this.field_followExpireTime = j48;
        this.field_clientMsgId = str28;
        this.field_followId = j49;
        this.field_objectType = j56;
        this.field_refVideoObjectId = j57;
        this.field_refVideoObjectNonceId = str29;
        this.field_likeId = j58;
        this.field_fansId = j59;
        this.field_authorContact = finderContact7;
        this.field_likeType = i79;
        this.field_commentMentionedUser = ht0Var2;
        this.field_relationType = i86;
        this.field_extInfo = v82Var2;
        this.field_svrMentionId = j66;
        this.field_finderUserName = str30;
        this.field_followFlag = i87;
        this.field_likeInfo = hw3Var2;
        this.field_thankInfo = x82Var2;
        this.field_businessType = i88;
        this.field_finderIdentity = l61Var2;
        this.field_sourceType = i89;
        this.field_mentionSubtype = i96;
        this.field_followReason = ey0Var2;
        this.field_orderCount = i97;
        this.field_interactionCount = i98;
        this.field_memberProviderFinderusername = str31;
        this.field_forceUseContent = i99;
        this.field_rootCommentId = j67;
        this.field_svrReportInfo = str32;
        this.field_thankIconType = i100;
        this.field_help_promotion_info = u51Var2;
        this.field_svrMention = p82Var2;
        this.field_isSilentMention = i101;
        this.field_silentMentionEntityId = str33;
        this.field_aggregateTitle = str34;
        this.field_commentContentType = i102;
        this.field_commentContentInfo = z20Var2;
        this.field_jumpType = i103;
        this.field_jumpInfo = finderJumpInfo2;
    }

    public final void A(int i16) {
        this.field_commentContentType = i16;
    }

    public final void A0(String str) {
        this.field_thumbUrl = str;
    }

    public final void B(long j16) {
        this.field_commentId = j16;
    }

    public final void B0(int i16) {
        this.field_type = i16;
    }

    public final void C(ht0 ht0Var) {
        this.field_commentMentionedUser = ht0Var;
    }

    public final void C0(int i16) {
        this.field_userVersion = i16;
    }

    public final void D(FinderContact finderContact) {
        this.field_contact = finderContact;
    }

    public final void D0(String str) {
        this.field_username = str;
    }

    public final void E(String str) {
        this.field_content = str;
    }

    public final void F(int i16) {
        this.field_createTime = i16;
    }

    public final void G(String str) {
        this.field_description = str;
    }

    public final void H(int i16) {
        this.field_extFlag = i16;
    }

    public final void I(v82 v82Var) {
        this.field_extInfo = v82Var;
    }

    public final void J(long j16) {
        this.field_fansId = j16;
    }

    public final void K(l61 l61Var) {
        this.field_finderIdentity = l61Var;
    }

    public final void L(String str) {
        this.field_finderUserName = str;
    }

    public final void M(int i16) {
        this.field_flag = i16;
    }

    public final void N(long j16) {
        this.field_followExpireTime = j16;
    }

    public final void O(int i16) {
        this.field_followFlag = i16;
    }

    public final void P(long j16) {
        this.field_followId = j16;
    }

    public final void Q(ey0 ey0Var) {
        this.field_followReason = ey0Var;
    }

    public final void R(int i16) {
        this.field_forceUseContent = i16;
    }

    public final void S(String str) {
        this.field_headUrl = str;
    }

    public final void T(u51 u51Var) {
        this.field_help_promotion_info = u51Var;
    }

    public final void U(long j16) {
        this.field_id = j16;
    }

    public final void V(int i16) {
        this.field_interactionCount = i16;
    }

    public final void W(int i16) {
        this.field_isSilentMention = i16;
    }

    public final void X(FinderJumpInfo finderJumpInfo) {
        this.field_jumpInfo = finderJumpInfo;
    }

    public final void Y(int i16) {
        this.field_jumpType = i16;
    }

    public final void Z(long j16) {
        this.field_likeId = j16;
    }

    public final long a() {
        return this.field_commentId;
    }

    public final void a0(hw3 hw3Var) {
        this.field_likeInfo = hw3Var;
    }

    public final FinderContact b() {
        return this.field_contact;
    }

    public final void b0(int i16) {
        this.field_likeType = i16;
    }

    public final String c() {
        return this.field_content;
    }

    public final void c0(int i16) {
        this.field_mediaType = i16;
    }

    public final int d() {
        return this.field_createTime;
    }

    public final void d0(String str) {
        this.field_memberProviderFinderusername = str;
    }

    public final String e() {
        return this.field_description;
    }

    public final void e0(int i16) {
        this.field_mentionSubtype = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.field_headUrl, cVar.field_headUrl) && o.b(this.field_nickname, cVar.field_nickname) && this.field_type == cVar.field_type && o.b(this.field_content, cVar.field_content) && this.field_createTime == cVar.field_createTime && o.b(this.field_thumbUrl, cVar.field_thumbUrl) && this.field_id == cVar.field_id && this.field_objectId == cVar.field_objectId && this.field_commentId == cVar.field_commentId && this.field_flag == cVar.field_flag && o.b(this.field_refContent, cVar.field_refContent) && this.field_extFlag == cVar.field_extFlag && this.field_mediaType == cVar.field_mediaType && o.b(this.field_description, cVar.field_description) && o.b(this.field_notify, cVar.field_notify) && o.b(this.field_replayUsername, cVar.field_replayUsername) && o.b(this.field_replayNickname, cVar.field_replayNickname) && o.b(this.field_objectNonceId, cVar.field_objectNonceId) && this.field_userVersion == cVar.field_userVersion && o.b(this.field_username, cVar.field_username) && o.b(this.field_contact, cVar.field_contact) && o.b(this.field_replyContact, cVar.field_replyContact) && o.b(this.field_aggregatedContacts, cVar.field_aggregatedContacts) && this.field_followExpireTime == cVar.field_followExpireTime && o.b(this.field_clientMsgId, cVar.field_clientMsgId) && this.field_followId == cVar.field_followId && this.field_objectType == cVar.field_objectType && this.field_refVideoObjectId == cVar.field_refVideoObjectId && o.b(this.field_refVideoObjectNonceId, cVar.field_refVideoObjectNonceId) && this.field_likeId == cVar.field_likeId && this.field_fansId == cVar.field_fansId && o.b(this.field_authorContact, cVar.field_authorContact) && this.field_likeType == cVar.field_likeType && o.b(this.field_commentMentionedUser, cVar.field_commentMentionedUser) && this.field_relationType == cVar.field_relationType && o.b(this.field_extInfo, cVar.field_extInfo) && this.field_svrMentionId == cVar.field_svrMentionId && o.b(this.field_finderUserName, cVar.field_finderUserName) && this.field_followFlag == cVar.field_followFlag && o.b(this.field_likeInfo, cVar.field_likeInfo) && o.b(this.field_thankInfo, cVar.field_thankInfo) && this.field_businessType == cVar.field_businessType && o.b(this.field_finderIdentity, cVar.field_finderIdentity) && this.field_sourceType == cVar.field_sourceType && this.field_mentionSubtype == cVar.field_mentionSubtype && o.b(this.field_followReason, cVar.field_followReason) && this.field_orderCount == cVar.field_orderCount && this.field_interactionCount == cVar.field_interactionCount && o.b(this.field_memberProviderFinderusername, cVar.field_memberProviderFinderusername) && this.field_forceUseContent == cVar.field_forceUseContent && this.field_rootCommentId == cVar.field_rootCommentId && o.b(this.field_svrReportInfo, cVar.field_svrReportInfo) && this.field_thankIconType == cVar.field_thankIconType && o.b(this.field_help_promotion_info, cVar.field_help_promotion_info) && o.b(this.field_svrMention, cVar.field_svrMention) && this.field_isSilentMention == cVar.field_isSilentMention && o.b(this.field_silentMentionEntityId, cVar.field_silentMentionEntityId) && o.b(this.field_aggregateTitle, cVar.field_aggregateTitle) && this.field_commentContentType == cVar.field_commentContentType && o.b(this.field_commentContentInfo, cVar.field_commentContentInfo) && this.field_jumpType == cVar.field_jumpType && o.b(this.field_jumpInfo, cVar.field_jumpInfo);
    }

    public final int f() {
        return this.field_extFlag;
    }

    public final void f0(String str) {
        this.field_nickname = str;
    }

    public final l61 g() {
        return this.field_finderIdentity;
    }

    public final void g0(oc2 oc2Var) {
        this.field_notify = oc2Var;
    }

    public final String h() {
        return this.field_headUrl;
    }

    public final void h0(long j16) {
        this.field_objectId = j16;
    }

    public int hashCode() {
        String str = this.field_headUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.field_nickname;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.field_type)) * 31;
        String str3 = this.field_content;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.field_createTime)) * 31;
        String str4 = this.field_thumbUrl;
        int iHashCode4 = (((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Long.hashCode(this.field_id)) * 31) + Long.hashCode(this.field_objectId)) * 31) + Long.hashCode(this.field_commentId)) * 31) + Integer.hashCode(this.field_flag)) * 31;
        String str5 = this.field_refContent;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + Integer.hashCode(this.field_extFlag)) * 31) + Integer.hashCode(this.field_mediaType)) * 31;
        String str6 = this.field_description;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        oc2 oc2Var = this.field_notify;
        int iHashCode7 = (iHashCode6 + (oc2Var == null ? 0 : oc2Var.hashCode())) * 31;
        String str7 = this.field_replayUsername;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.field_replayNickname;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.field_objectNonceId;
        int iHashCode10 = (((iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31) + Integer.hashCode(this.field_userVersion)) * 31;
        String str10 = this.field_username;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        FinderContact finderContact = this.field_contact;
        int iHashCode12 = (iHashCode11 + (finderContact == null ? 0 : finderContact.hashCode())) * 31;
        FinderContact finderContact2 = this.field_replyContact;
        int iHashCode13 = (iHashCode12 + (finderContact2 == null ? 0 : finderContact2.hashCode())) * 31;
        r82 r82Var = this.field_aggregatedContacts;
        int iHashCode14 = (((iHashCode13 + (r82Var == null ? 0 : r82Var.hashCode())) * 31) + Long.hashCode(this.field_followExpireTime)) * 31;
        String str11 = this.field_clientMsgId;
        int iHashCode15 = (((((((iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31) + Long.hashCode(this.field_followId)) * 31) + Long.hashCode(this.field_objectType)) * 31) + Long.hashCode(this.field_refVideoObjectId)) * 31;
        String str12 = this.field_refVideoObjectNonceId;
        int iHashCode16 = (((((iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31) + Long.hashCode(this.field_likeId)) * 31) + Long.hashCode(this.field_fansId)) * 31;
        FinderContact finderContact3 = this.field_authorContact;
        int iHashCode17 = (((iHashCode16 + (finderContact3 == null ? 0 : finderContact3.hashCode())) * 31) + Integer.hashCode(this.field_likeType)) * 31;
        ht0 ht0Var = this.field_commentMentionedUser;
        int iHashCode18 = (((iHashCode17 + (ht0Var == null ? 0 : ht0Var.hashCode())) * 31) + Integer.hashCode(this.field_relationType)) * 31;
        v82 v82Var = this.field_extInfo;
        int iHashCode19 = (((iHashCode18 + (v82Var == null ? 0 : v82Var.hashCode())) * 31) + Long.hashCode(this.field_svrMentionId)) * 31;
        String str13 = this.field_finderUserName;
        int iHashCode20 = (((iHashCode19 + (str13 == null ? 0 : str13.hashCode())) * 31) + Integer.hashCode(this.field_followFlag)) * 31;
        hw3 hw3Var = this.field_likeInfo;
        int iHashCode21 = (iHashCode20 + (hw3Var == null ? 0 : hw3Var.hashCode())) * 31;
        x82 x82Var = this.field_thankInfo;
        int iHashCode22 = (((iHashCode21 + (x82Var == null ? 0 : x82Var.hashCode())) * 31) + Integer.hashCode(this.field_businessType)) * 31;
        l61 l61Var = this.field_finderIdentity;
        int iHashCode23 = (((((iHashCode22 + (l61Var == null ? 0 : l61Var.hashCode())) * 31) + Integer.hashCode(this.field_sourceType)) * 31) + Integer.hashCode(this.field_mentionSubtype)) * 31;
        ey0 ey0Var = this.field_followReason;
        int iHashCode24 = (((((iHashCode23 + (ey0Var == null ? 0 : ey0Var.hashCode())) * 31) + Integer.hashCode(this.field_orderCount)) * 31) + Integer.hashCode(this.field_interactionCount)) * 31;
        String str14 = this.field_memberProviderFinderusername;
        int iHashCode25 = (((((iHashCode24 + (str14 == null ? 0 : str14.hashCode())) * 31) + Integer.hashCode(this.field_forceUseContent)) * 31) + Long.hashCode(this.field_rootCommentId)) * 31;
        String str15 = this.field_svrReportInfo;
        int iHashCode26 = (((iHashCode25 + (str15 == null ? 0 : str15.hashCode())) * 31) + Integer.hashCode(this.field_thankIconType)) * 31;
        u51 u51Var = this.field_help_promotion_info;
        int iHashCode27 = (iHashCode26 + (u51Var == null ? 0 : u51Var.hashCode())) * 31;
        p82 p82Var = this.field_svrMention;
        int iHashCode28 = (((iHashCode27 + (p82Var == null ? 0 : p82Var.hashCode())) * 31) + Integer.hashCode(this.field_isSilentMention)) * 31;
        String str16 = this.field_silentMentionEntityId;
        int iHashCode29 = (iHashCode28 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.field_aggregateTitle;
        int iHashCode30 = (((iHashCode29 + (str17 == null ? 0 : str17.hashCode())) * 31) + Integer.hashCode(this.field_commentContentType)) * 31;
        z20 z20Var = this.field_commentContentInfo;
        int iHashCode31 = (((iHashCode30 + (z20Var == null ? 0 : z20Var.hashCode())) * 31) + Integer.hashCode(this.field_jumpType)) * 31;
        FinderJumpInfo finderJumpInfo = this.field_jumpInfo;
        return iHashCode31 + (finderJumpInfo != null ? finderJumpInfo.hashCode() : 0);
    }

    public final long i() {
        return this.field_id;
    }

    public final void i0(String str) {
        this.field_objectNonceId = str;
    }

    public final int j() {
        return this.field_mediaType;
    }

    public final void j0(long j16) {
        this.field_objectType = j16;
    }

    public final String k() {
        return this.field_nickname;
    }

    public final void k0(int i16) {
        this.field_orderCount = i16;
    }

    public final long l() {
        return this.field_objectId;
    }

    public final void l0(String str) {
        this.field_refContent = str;
    }

    public final String m() {
        return this.field_objectNonceId;
    }

    public final void m0(long j16) {
        this.field_refVideoObjectId = j16;
    }

    public final p82 n() {
        return this.field_svrMention;
    }

    public final void n0(String str) {
        this.field_refVideoObjectNonceId = str;
    }

    public final long o() {
        return this.field_svrMentionId;
    }

    public final void o0(int i16) {
        this.field_relationType = i16;
    }

    public final int p() {
        return this.field_type;
    }

    public final void p0(String str) {
        this.field_replayNickname = str;
    }

    public final String q() {
        return this.field_username;
    }

    public final void q0(String str) {
        this.field_replayUsername = str;
    }

    public final String r() {
        String str = this.field_thumbUrl;
        return str == null ? "" : str;
    }

    public final void r0(FinderContact finderContact) {
        this.field_replyContact = finderContact;
    }

    public final boolean s() {
        int i16 = this.field_extFlag;
        return (i16 & 2) > 0 || (i16 & 1) > 0;
    }

    public final void s0(long j16) {
        this.field_rootCommentId = j16;
    }

    public boolean t() {
        r82 r82Var = this.field_aggregatedContacts;
        if (r82Var != null) {
            o.d(r82Var);
            if (r82Var.getInteger(1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final void t0(String str) {
        this.field_silentMentionEntityId = str;
    }

    public String toString() {
        return "FinderLiveMention(field_headUrl=" + this.field_headUrl + ", field_nickname=" + this.field_nickname + ", field_type=" + this.field_type + ", field_content=" + this.field_content + ", field_createTime=" + this.field_createTime + ", field_thumbUrl=" + this.field_thumbUrl + ", field_id=" + this.field_id + ", field_objectId=" + this.field_objectId + ", field_commentId=" + this.field_commentId + ", field_flag=" + this.field_flag + ", field_refContent=" + this.field_refContent + ", field_extFlag=" + this.field_extFlag + ", field_mediaType=" + this.field_mediaType + ", field_description=" + this.field_description + ", field_notify=" + this.field_notify + ", field_replayUsername=" + this.field_replayUsername + ", field_replayNickname=" + this.field_replayNickname + ", field_objectNonceId=" + this.field_objectNonceId + ", field_userVersion=" + this.field_userVersion + ", field_username=" + this.field_username + ", field_contact=" + this.field_contact + ", field_replyContact=" + this.field_replyContact + ", field_aggregatedContacts=" + this.field_aggregatedContacts + ", field_followExpireTime=" + this.field_followExpireTime + ", field_clientMsgId=" + this.field_clientMsgId + ", field_followId=" + this.field_followId + ", field_objectType=" + this.field_objectType + ", field_refVideoObjectId=" + this.field_refVideoObjectId + ", field_refVideoObjectNonceId=" + this.field_refVideoObjectNonceId + ", field_likeId=" + this.field_likeId + ", field_fansId=" + this.field_fansId + ", field_authorContact=" + this.field_authorContact + ", field_likeType=" + this.field_likeType + ", field_commentMentionedUser=" + this.field_commentMentionedUser + ", field_relationType=" + this.field_relationType + ", field_extInfo=" + this.field_extInfo + ", field_svrMentionId=" + this.field_svrMentionId + ", field_finderUserName=" + this.field_finderUserName + ", field_followFlag=" + this.field_followFlag + ", field_likeInfo=" + this.field_likeInfo + ", field_thankInfo=" + this.field_thankInfo + ", field_businessType=" + this.field_businessType + ", field_finderIdentity=" + this.field_finderIdentity + ", field_sourceType=" + this.field_sourceType + ", field_mentionSubtype=" + this.field_mentionSubtype + ", field_followReason=" + this.field_followReason + ", field_orderCount=" + this.field_orderCount + ", field_interactionCount=" + this.field_interactionCount + ", field_memberProviderFinderusername=" + this.field_memberProviderFinderusername + ", field_forceUseContent=" + this.field_forceUseContent + ", field_rootCommentId=" + this.field_rootCommentId + ", field_svrReportInfo=" + this.field_svrReportInfo + ", field_thankIconType=" + this.field_thankIconType + ", field_help_promotion_info=" + this.field_help_promotion_info + ", field_svrMention=" + this.field_svrMention + ", field_isSilentMention=" + this.field_isSilentMention + ", field_silentMentionEntityId=" + this.field_silentMentionEntityId + ", field_aggregateTitle=" + this.field_aggregateTitle + ", field_commentContentType=" + this.field_commentContentType + ", field_commentContentInfo=" + this.field_commentContentInfo + ", field_jumpType=" + this.field_jumpType + ", field_jumpInfo=" + this.field_jumpInfo + ')';
    }

    public final void u(String str) {
        this.field_aggregateTitle = str;
    }

    public final void u0(int i16) {
        this.field_sourceType = i16;
    }

    public final void v(r82 r82Var) {
        this.field_aggregatedContacts = r82Var;
    }

    public final void v0(p82 p82Var) {
        this.field_svrMention = p82Var;
    }

    public final void w(FinderContact finderContact) {
        this.field_authorContact = finderContact;
    }

    public final void w0(long j16) {
        this.field_svrMentionId = j16;
    }

    public final void x(int i16) {
        this.field_businessType = i16;
    }

    public final void x0(String str) {
        this.field_svrReportInfo = str;
    }

    public final void y(String str) {
        this.field_clientMsgId = str;
    }

    public final void y0(int i16) {
        this.field_thankIconType = i16;
    }

    public final void z(z20 z20Var) {
        this.field_commentContentInfo = z20Var;
    }

    public final void z0(x82 x82Var) {
        this.field_thankInfo = x82Var;
    }
}
