package b64;

import e64.o0;
import e64.z;
import ht4.e0;
import ja0.i0;
import java.util.Arrays;
import java.util.LinkedList;
import nt0.kc;

/* loaded from: classes10.dex */
public final class f extends g64.a implements i0 {

    /* renamed from: q2 */
    public static final e0 f12813q2 = g64.a.initAutoDBInfo(g64.a.class);

    /* renamed from: r2 */
    public static final int f12814r2 = 2;

    /* renamed from: h2 */
    public z f12815h2;

    /* renamed from: i2 */
    public int f12816i2;

    /* renamed from: j2 */
    public LinkedList f12817j2;

    /* renamed from: k2 */
    public int f12818k2;

    /* renamed from: l2 */
    public e64.r f12819l2;

    /* renamed from: m2 */
    public int f12820m2;

    /* renamed from: n2 */
    public boolean f12821n2;

    /* renamed from: o2 */
    public o0 f12822o2;

    /* renamed from: p2 */
    public int f12823p2;

    /* JADX WARN: Removed duplicated region for block: B:59:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int D0(java.lang.String r4, e64.b0 r5, boolean r6) {
        /*
            r3 = this;
            java.lang.String r0 = "newStatusId"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.String r0 = "newInfo"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = r3.field_StatusID
            boolean r4 = android.text.TextUtils.equals(r0, r4)
            if (r4 != 0) goto L16
            r4 = 7
            return r4
        L16:
            r4 = 1
            r0 = 0
            if (r6 == 0) goto L2a
            java.lang.String r1 = r3.field_MediaThumbUrl
            if (r1 == 0) goto L27
            boolean r1 = wk5.n0.K(r1)
            if (r1 == 0) goto L25
            goto L27
        L25:
            r1 = r0
            goto L28
        L27:
            r1 = r4
        L28:
            if (r1 == 0) goto L2c
        L2a:
            if (r6 != 0) goto L2e
        L2c:
            r1 = r4
            goto L2f
        L2e:
            r1 = r0
        L2f:
            if (r1 == 0) goto L3d
            java.lang.String r1 = r3.field_MediaThumbUrl
            java.lang.String r2 = r5.f219021m
            boolean r1 = android.text.TextUtils.equals(r1, r2)
            if (r1 != 0) goto L3d
            r1 = r4
            goto L3e
        L3d:
            r1 = r0
        L3e:
            if (r6 == 0) goto L50
            java.lang.String r2 = r3.field_MediaUrl
            if (r2 == 0) goto L4d
            boolean r2 = wk5.n0.K(r2)
            if (r2 == 0) goto L4b
            goto L4d
        L4b:
            r2 = r0
            goto L4e
        L4d:
            r2 = r4
        L4e:
            if (r2 == 0) goto L54
        L50:
            if (r6 != 0) goto L53
            goto L54
        L53:
            r4 = r0
        L54:
            if (r4 == 0) goto L64
            java.lang.String r4 = r3.field_MediaUrl
            java.lang.String r5 = r5.f219019h
            boolean r4 = android.text.TextUtils.equals(r4, r5)
            if (r4 != 0) goto L64
            r4 = r1 | 2
            r1 = r4 | 4
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: b64.f.D0(java.lang.String, e64.b0, boolean):int");
    }

    public final z E0() {
        byte[] bArr = this.field_EmojiInfo;
        boolean z16 = false;
        if (bArr != null && this.f12816i2 == bArr.hashCode()) {
            z16 = true;
        }
        if (z16) {
            z zVar = this.f12815h2;
            return zVar == null ? new z() : zVar;
        }
        z zVar2 = new z();
        byte[] bArr2 = this.field_EmojiInfo;
        if (bArr2 != null) {
            zVar2.parseFrom(bArr2);
            this.f12816i2 = bArr2.hashCode();
        }
        this.f12815h2 = zVar2;
        return zVar2;
    }

    public final long F0() {
        Long l16 = this.field_option;
        if (l16 == null) {
            return 0L;
        }
        return l16.longValue();
    }

    public final e64.r G0() {
        byte[] bArr;
        if (this.f12819l2 != null && (bArr = this.field_PrivateInfo) != null && this.f12820m2 == bArr.hashCode()) {
            return this.f12819l2;
        }
        byte[] field_PrivateInfo = this.field_PrivateInfo;
        if (field_PrivateInfo != null) {
            kotlin.jvm.internal.o.f(field_PrivateInfo, "field_PrivateInfo");
            if (!(field_PrivateInfo.length == 0)) {
                com.tencent.mm.protobuf.f from = new e64.r().parseFrom(this.field_PrivateInfo);
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.PrivateInfo");
                this.f12819l2 = (e64.r) from;
                this.f12820m2 = this.field_PrivateInfo.hashCode();
            }
        }
        return this.f12819l2;
    }

    public o0 I0(boolean z16) {
        if (!z16) {
            byte[] bArr = this.field_TopicInfo;
            boolean z17 = false;
            if (bArr != null && this.f12823p2 == bArr.hashCode()) {
                z17 = true;
            }
            if (z17) {
                o0 o0Var = this.f12822o2;
                return o0Var == null ? new o0() : o0Var;
            }
        }
        o0 o0Var2 = new o0();
        byte[] bArr2 = this.field_TopicInfo;
        if (bArr2 != null) {
            o0Var2.parseFrom(bArr2);
            this.f12823p2 = bArr2.hashCode();
        }
        this.f12822o2 = o0Var2;
        return o0Var2;
    }

    public boolean J0() {
        return (F0() & 1) != 0;
    }

    public final boolean K0() {
        return this.field_ExpireTime <= kc.e();
    }

    public final boolean L0() {
        return (F0() & 128) != 0;
    }

    public final boolean O0() {
        String str = this.field_StatusID;
        return (str == null || str.length() == 0) || this.f12821n2;
    }

    public final boolean P0() {
        return this.field_state == f12814r2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!kotlin.jvm.internal.o.b(fVar.field_StatusID, this.field_StatusID) || !kotlin.jvm.internal.o.b(fVar.field_UserName, this.field_UserName) || !kotlin.jvm.internal.o.b(fVar.field_TopicId, this.field_TopicId) || !kotlin.jvm.internal.o.b(fVar.field_SourceID, this.field_SourceID) || !Arrays.equals(fVar.field_TopicInfo, this.field_TopicInfo) || !Arrays.equals(fVar.field_ClusterShowInfo, this.field_ClusterShowInfo) || !kotlin.jvm.internal.o.b(fVar.field_IconID, this.field_IconID) || !kotlin.jvm.internal.o.b(fVar.field_Description, this.field_Description) || fVar.field_MediaType != this.field_MediaType || !kotlin.jvm.internal.o.b(fVar.field_MediaUrl, this.field_MediaUrl) || !kotlin.jvm.internal.o.b(fVar.field_MediaAESKey, this.field_MediaAESKey) || !kotlin.jvm.internal.o.b(fVar.field_MediaThumbUrl, this.field_MediaThumbUrl) || !kotlin.jvm.internal.o.b(fVar.field_MediaThumbAESKey, this.field_MediaThumbAESKey) || !kotlin.jvm.internal.o.b(fVar.field_PoiID, this.field_PoiID) || !kotlin.jvm.internal.o.b(fVar.field_PoiName, this.field_PoiName)) {
            return false;
        }
        if (fVar.field_Longitude == this.field_Longitude) {
            return ((fVar.field_Latitude > this.field_Latitude ? 1 : (fVar.field_Latitude == this.field_Latitude ? 0 : -1)) == 0) && fVar.field_Visibility == this.field_Visibility && fVar.field_CreateTime == this.field_CreateTime && fVar.field_ExpireTime == this.field_ExpireTime && fVar.field_LikeCount == this.field_LikeCount && fVar.field_CommentCount == this.field_CommentCount && fVar.field_state == this.field_state && kotlin.jvm.internal.o.b(fVar.field_backgroundId, this.field_backgroundId) && kotlin.jvm.internal.o.b(fVar.field_option, this.field_option) && fVar.field_mediaWidth == this.field_mediaWidth && fVar.field_mediaHeight == this.field_mediaHeight && kotlin.jvm.internal.o.b(fVar.field_visibilityInfo, this.field_visibilityInfo) && fVar.field_sceneType == this.field_sceneType && Arrays.equals(fVar.field_EmojiInfo, this.field_EmojiInfo) && kotlin.jvm.internal.o.b(fVar.field_City, this.field_City) && Arrays.equals(fVar.field_statusExtInfoOriBytes, this.field_statusExtInfoOriBytes) && Arrays.equals(fVar.field_PrivateInfo, this.field_PrivateInfo) && Arrays.equals(fVar.field_PublicInfo, this.field_PublicInfo) && fVar.field_HasHb == this.field_HasHb;
        }
        return false;
    }

    @Override // g64.a, ht4.f0
    public e0 getDBInfo() {
        e0 _dbInfo = f12813q2;
        kotlin.jvm.internal.o.f(_dbInfo, "_dbInfo");
        return _dbInfo;
    }

    public String toString() {
        LinkedList linkedList;
        LinkedList linkedList2;
        StringBuilder sb6 = new StringBuilder("[ TSItem() statusId:");
        sb6.append(this.field_StatusID);
        sb6.append(" ,TopicId:");
        sb6.append(this.field_TopicId);
        sb6.append(",sourceId:");
        sb6.append(this.field_SourceID);
        sb6.append(",IconID:");
        sb6.append(this.field_IconID);
        sb6.append(",MediaType:");
        sb6.append(this.field_MediaType);
        sb6.append(",mediaUrl:");
        sb6.append(this.field_MediaUrl);
        sb6.append(",thumb:");
        sb6.append(this.field_MediaThumbUrl);
        sb6.append("state:");
        sb6.append(this.field_state);
        sb6.append(",bid:");
        sb6.append(this.field_backgroundId);
        sb6.append(",likeCont:");
        sb6.append(this.field_LikeCount);
        sb6.append(",CommentCont:");
        sb6.append(this.field_CommentCount);
        sb6.append(",mwidth");
        sb6.append(this.field_mediaWidth);
        sb6.append(",mheight");
        sb6.append(this.field_mediaHeight);
        sb6.append(",etime:");
        sb6.append(this.field_ExpireTime);
        sb6.append(", contentScore:");
        sb6.append(this.field_contentScore);
        sb6.append(", isLocal=");
        sb6.append(O0());
        sb6.append(", visibility=");
        sb6.append(this.field_Visibility);
        sb6.append(", whiteListCount:");
        e64.r rVarG0 = G0();
        Integer numValueOf = null;
        sb6.append((rVarG0 == null || (linkedList2 = rVarG0.f219321g) == null) ? null : Integer.valueOf(linkedList2.size()));
        sb6.append(", whiteUserCount:");
        e64.r rVarG02 = G0();
        if (rVarG02 != null && (linkedList = rVarG02.f219320f) != null) {
            numValueOf = Integer.valueOf(linkedList.size());
        }
        sb6.append(numValueOf);
        sb6.append("]\n");
        return sb6.toString();
    }

    public final f y0() {
        f fVar = new f();
        fVar.field_UserName = this.field_UserName;
        fVar.field_StatusID = this.field_StatusID;
        fVar.field_TopicId = this.field_TopicId;
        fVar.field_SourceID = this.field_SourceID;
        fVar.field_TopicInfo = this.field_TopicInfo;
        fVar.field_ClusterShowInfo = this.field_ClusterShowInfo;
        fVar.field_IconID = this.field_IconID;
        fVar.field_Description = this.field_Description;
        fVar.field_MediaType = this.field_MediaType;
        fVar.field_MediaUrl = this.field_MediaUrl;
        fVar.field_MediaAESKey = this.field_MediaAESKey;
        fVar.field_MediaThumbUrl = this.field_MediaThumbUrl;
        fVar.field_MediaThumbAESKey = this.field_MediaThumbAESKey;
        fVar.field_PoiID = this.field_PoiID;
        fVar.field_PoiName = this.field_PoiName;
        fVar.field_Longitude = this.field_Longitude;
        fVar.field_Latitude = this.field_Latitude;
        fVar.field_Visibility = this.field_Visibility;
        fVar.field_CreateTime = this.field_CreateTime;
        fVar.field_ExpireTime = this.field_ExpireTime;
        fVar.field_LikeCount = this.field_LikeCount;
        fVar.field_CommentCount = this.field_CommentCount;
        fVar.field_state = this.field_state;
        fVar.field_backgroundId = this.field_backgroundId;
        fVar.field_option = this.field_option;
        fVar.field_mediaWidth = this.field_mediaWidth;
        fVar.field_mediaHeight = this.field_mediaHeight;
        fVar.field_visibilityInfo = this.field_visibilityInfo;
        fVar.field_referenceUserName = this.field_referenceUserName;
        fVar.field_referenceTextStatusId = this.field_referenceTextStatusId;
        fVar.field_referenceCount = this.field_referenceCount;
        fVar.field_sceneType = this.field_sceneType;
        fVar.field_duplicateUserName = this.field_duplicateUserName;
        fVar.field_duplicateTextStatusId = this.field_duplicateTextStatusId;
        fVar.field_EmojiInfo = this.field_EmojiInfo;
        fVar.field_City = this.field_City;
        fVar.field_statusExtInfoOriBytes = this.field_statusExtInfoOriBytes;
        fVar.field_PrivateInfo = this.field_PrivateInfo;
        fVar.field_PublicInfo = this.field_PublicInfo;
        fVar.field_HasHb = this.field_HasHb;
        return fVar;
    }
}
