package b32;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import gl.d4;
import gl.u3;
import java.io.IOException;
import java.util.Map;
import pp2.ua;
import wq4.a6;
import wq4.au0;
import wq4.g71;
import wq4.jr0;
import wq4.o51;
import wq4.tf2;
import wq4.uf1;
import wq4.uq5;

/* loaded from: classes9.dex */
public final class s1 extends u3 implements ua, Cloneable {
    public boolean A2;
    public int B2;
    public String C2;
    public String D2;

    /* renamed from: x2 */
    public boolean f11637x2;

    /* renamed from: y2 */
    public int f11638y2;

    /* renamed from: z2 */
    public String f11639z2;
    public static final ht4.e0 E2 = u3.initAutoDBInfo(s1.class);
    public static final int F2 = 2;
    public static final int G2 = 1;
    public static final int H2 = -265713450;
    public static final int I2 = 70690926;
    public static final int J2 = -428646058;
    public static final int K2 = 351608024;
    public static final int L2 = -882710593;
    public static final int M2 = 1073584312;
    public static final int N2 = 1595250522;
    public static final int O2 = -826755845;
    public static final int P2 = -2027044322;
    public static final int Q2 = -351789940;
    public static final int R2 = 293230747;
    public static final int S2 = 1431937654;
    public static final int T2 = -1306498449;
    public static final int U2 = 2137566429;
    public static final int V2 = 2137657887;
    public static final int W2 = -1306589907;
    public static final int X2 = -295931082;
    public static final int Y2 = -1163811001;
    public static final int Z2 = -110338125;

    /* renamed from: a3 */
    public static final int f11611a3 = 1484490136;

    /* renamed from: b3 */
    public static final int f11612b3 = 870321150;

    /* renamed from: c3 */
    public static final int f11613c3 = -886171617;

    /* renamed from: d3 */
    public static final int f11614d3 = -858047904;

    /* renamed from: e3 */
    public static final int f11615e3 = -914110772;

    /* renamed from: f3 */
    public static final int f11616f3 = 981051588;

    /* renamed from: g3 */
    public static final int f11617g3 = -525049583;

    /* renamed from: h3 */
    public static final int f11618h3 = -2069988553;

    /* renamed from: i3 */
    public static final int f11619i3 = 1009690709;

    /* renamed from: j3 */
    public static final int f11620j3 = 1043196382;

    /* renamed from: k3 */
    public static final int f11621k3 = -1669771759;

    /* renamed from: l3 */
    public static final int f11622l3 = -896505829;

    /* renamed from: m3 */
    public static final int f11623m3 = -1220540395;

    /* renamed from: n3 */
    public static final int f11624n3 = 1683851177;

    /* renamed from: o3 */
    public static final int f11625o3 = 952905519;

    /* renamed from: p3 */
    public static final int f11626p3 = -295787145;

    /* renamed from: q3 */
    public static final int f11627q3 = 100947691;

    /* renamed from: r3 */
    public static final int f11628r3 = 339324311;

    /* renamed from: s3 */
    public static final int f11629s3 = -192250423;

    /* renamed from: t3 */
    public static final int f11630t3 = -888513882;

    /* renamed from: u3 */
    public static final int f11631u3 = 108705909;

    /* renamed from: v3 */
    public static final int f11632v3 = -351778248;

    /* renamed from: w3 */
    public static final int f11633w3 = 1219723417;

    /* renamed from: x3 */
    public static final int f11634x3 = -779346762;

    /* renamed from: y3 */
    public static final int f11635y3 = -1010010610;

    /* renamed from: z3 */
    public static final int f11636z3 = 733727930;
    public static final Class[] A3 = {o51.class, jr0.class, a6.class, uq5.class, uf1.class, tf2.class, au0.class, FinderAuthInfo.class, g71.class};
    public static final Map B3 = ph5.c1.j(new oh5.l("authInfo", FinderAuthInfo.class), new oh5.l("extInfo", au0.class), new oh5.l("originalInfo", tf2.class), new oh5.l("badgeInfoList", jr0.class), new oh5.l("settlementInfo", uq5.class), new oh5.l("agencyCollaborateInfo", a6.class), new oh5.l("bindInfoList", jr0.class), new oh5.l("guestInfo", o51.class), new oh5.l("jumpInfoList", g71.class));

    public s1(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        this.f11637x2 = true;
        this.f11638y2 = this.field_follow_Flag;
        this.f11639z2 = this.field_avatarUrl;
        this.C2 = "";
        this.D2 = "";
        this.field_username = username;
    }

    public static /* synthetic */ d3 W0(s1 s1Var, d3 d3Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            d3Var = new d3();
        }
        s1Var.V0(d3Var);
        return d3Var;
    }

    public final FinderAuthInfo D0() {
        return this.field_authInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String E0() {
        /*
            r9 = this;
            wq4.jr0 r0 = r9.field_bindInfoList
            r1 = 2
            java.lang.String r2 = ""
            r3 = 0
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L50
            java.util.LinkedList r0 = r0.getList(r5)
            if (r0 == 0) goto L50
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r6 = r0.hasNext()
            r7 = 4
            if (r6 == 0) goto L2e
            java.lang.Object r6 = r0.next()
            r8 = r6
            wq4.ir0 r8 = (wq4.ir0) r8
            int r8 = r8.getInteger(r5)
            if (r8 != r7) goto L2a
            r8 = r4
            goto L2b
        L2a:
            r8 = r5
        L2b:
            if (r8 == 0) goto L14
            goto L2f
        L2e:
            r6 = r3
        L2f:
            wq4.ir0 r6 = (wq4.ir0) r6
            if (r6 == 0) goto L50
            com.tencent.mm.protobuf.f r0 = r6.getCustom(r7)
            wq4.nr0 r0 = (wq4.nr0) r0
            if (r0 == 0) goto L50
            java.util.LinkedList r0 = r0.getList(r5)
            if (r0 == 0) goto L50
            java.lang.Object r0 = ph5.n0.X(r0)
            wq4.mj r0 = (wq4.mj) r0
            if (r0 == 0) goto L50
            java.lang.String r0 = r0.getString(r1)
            if (r0 == 0) goto L50
            goto L51
        L50:
            r0 = r2
        L51:
            int r6 = r0.length()
            if (r6 <= 0) goto L59
            r6 = r4
            goto L5a
        L59:
            r6 = r5
        L5a:
            if (r6 == 0) goto L5d
            return r0
        L5d:
            wq4.jr0 r0 = r9.field_bindInfoList
            if (r0 == 0) goto La3
            java.util.LinkedList r0 = r0.getList(r5)
            if (r0 == 0) goto La3
            java.util.Iterator r0 = r0.iterator()
        L6b:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L84
            java.lang.Object r6 = r0.next()
            r7 = r6
            wq4.ir0 r7 = (wq4.ir0) r7
            int r7 = r7.getInteger(r5)
            if (r7 != r4) goto L80
            r7 = r4
            goto L81
        L80:
            r7 = r5
        L81:
            if (r7 == 0) goto L6b
            goto L85
        L84:
            r6 = r3
        L85:
            wq4.ir0 r6 = (wq4.ir0) r6
            if (r6 == 0) goto La3
            com.tencent.mm.protobuf.f r0 = r6.getCustom(r4)
            wq4.nr0 r0 = (wq4.nr0) r0
            if (r0 == 0) goto La3
            java.util.LinkedList r0 = r0.getList(r5)
            if (r0 == 0) goto La3
            java.lang.Object r0 = ph5.n0.X(r0)
            wq4.mj r0 = (wq4.mj) r0
            if (r0 == 0) goto La3
            java.lang.String r3 = r0.getString(r1)
        La3:
            if (r3 != 0) goto La6
            goto La7
        La6:
            r2 = r3
        La7:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.s1.E0():java.lang.String");
    }

    public final long F0(Cursor cursor, int i16, String str, String str2) {
        byte[] blob;
        boolean z16;
        try {
            return cursor.getLong(i16);
        } catch (Exception e16) {
            if (!Q0(e16.getMessage()) || (blob = cursor.getBlob(i16)) == null) {
                return 0L;
            }
            if (!(!(blob.length == 0))) {
                return 0L;
            }
            com.tencent.mm.protobuf.f from = null;
            for (Class cls : A3) {
                try {
                    from = ((com.tencent.mm.protobuf.e) cls.newInstance()).parseFrom(blob);
                    z16 = true;
                } catch (Exception unused) {
                    z16 = false;
                }
                if (z16) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(this.D2);
                    sb6.append("index=");
                    sb6.append(i16);
                    sb6.append(" cursorColName=");
                    sb6.append(str);
                    sb6.append(" matchColName=");
                    sb6.append(str2);
                    sb6.append(" className=");
                    String name = from != null ? from.getClass().getName() : null;
                    if (name == null) {
                        name = "";
                    }
                    sb6.append(name);
                    sb6.append(" byteToString=");
                    sb6.append(new com.tencent.mm.protobuf.g(blob, 0, blob.length));
                    sb6.append(" \n");
                    this.D2 = sb6.toString();
                    return 0L;
                }
            }
            return 0L;
        }
    }

    public String G0() {
        String str = this.field_nickname;
        return str == null ? "" : str;
    }

    public String I0() {
        String str = this.field_rawAvatarUrl;
        if (str == null || str.length() == 0) {
            return getAvatarUrl();
        }
        String field_rawAvatarUrl = this.field_rawAvatarUrl;
        kotlin.jvm.internal.o.f(field_rawAvatarUrl, "field_rawAvatarUrl");
        return field_rawAvatarUrl;
    }

    public String J0() {
        String str = this.field_rawNickname;
        if (str == null || str.length() == 0) {
            return G0();
        }
        String field_rawNickname = this.field_rawNickname;
        kotlin.jvm.internal.o.f(field_rawNickname, "field_rawNickname");
        return field_rawNickname;
    }

    public int K0() {
        au0 au0Var = this.field_extInfo;
        if (au0Var != null) {
            return au0Var.getInteger(3);
        }
        return 0;
    }

    public String L0() {
        String str = this.field_signature;
        return str == null ? "" : str;
    }

    public String O0() {
        String str = this.field_username;
        return str == null ? "" : str;
    }

    public final boolean P0() {
        return this.field_spamStatus == 1;
    }

    public final boolean Q0(String str) {
        return !(str == null || str.length() == 0) && wk5.n0.A(str, "Unable to convert BLOB to long", false, 2, null);
    }

    public final String R0() {
        return "username:" + this.field_username + " nick:" + this.field_nickname + " signature:" + this.field_signature + " version:" + this.field_version + " follow_flag:" + this.field_follow_Flag + " head:" + this.field_avatarUrl + " converImg:" + this.field_coverImg + " spam:" + this.field_spamStatus + ", originalFlag:" + this.field_originalFlag + ", liveAnchorFlag:" + this.field_liveAnchorStatusFlag + ", liveSwitchFlag:" + this.field_liveSwitchFlag;
    }

    public final String S0() {
        return "username:" + this.field_username + " nick:" + this.field_nickname + " signature:" + this.field_signature + " version:" + this.field_version + " follow_flag:" + this.field_follow_Flag + "  converImg:" + this.field_coverImg + " spam:" + this.field_spamStatus;
    }

    public final d3 V0(d3 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        contact.U1(J0());
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = a3.f181960a;
        String strJ0 = J0();
        ((w90.e) xVar).getClass();
        contact.C2 = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strJ0);
        contact.c2(O0());
        contact.h3(this.field_signature);
        contact.f61774x2 = this.systemRowid;
        contact.N2((int) (this.field_updateTime / 1000));
        au0 au0Var = this.field_extInfo;
        String string = au0Var != null ? au0Var.getString(2) : null;
        if (string == null) {
            string = "";
        }
        contact.O2(string);
        contact.g3(K0());
        au0 au0Var2 = this.field_extInfo;
        String string2 = au0Var2 != null ? au0Var2.getString(1) : null;
        contact.c3(string2 != null ? string2 : "");
        return contact;
    }

    public Object clone() {
        return super.clone();
    }

    @Override // gl.u3, ht4.f0
    public void convertFrom(Cursor cursor) {
        try {
            super.convertFrom(cursor);
        } catch (Exception e16) {
            m2.e("LocalFinderContact", "convertFrom e: " + e16, null);
            if (Q0(e16.getMessage())) {
                String[] columnNames = cursor != null ? cursor.getColumnNames() : null;
                if (columnNames == null) {
                    return;
                }
                int length = columnNames.length;
                for (int i16 = 0; i16 < length; i16++) {
                    String str = columnNames[i16];
                    int iHashCode = str.hashCode();
                    if (H2 == iHashCode) {
                        this.field_username = cursor.getString(i16);
                        this.C2 += "field_username=" + this.field_username + ' ';
                    } else if (I2 == iHashCode) {
                        this.field_nickname = cursor.getString(i16);
                        this.C2 += "field_nickname=" + this.field_nickname + ' ';
                    } else if (J2 == iHashCode) {
                        this.field_avatarUrl = cursor.getString(i16);
                        this.C2 += "field_avatarUrl=" + this.field_avatarUrl + ' ';
                    } else if (K2 == iHashCode) {
                        this.field_version = F0(cursor, i16, str, ProviderConstants.API_COLNAME_FEATURE_VERSION);
                        this.C2 += "field_version=" + this.field_version + ' ';
                    } else if (L2 == iHashCode) {
                        this.field_firstPageMD5 = cursor.getString(i16);
                        this.C2 += "field_firstPageMD5=" + this.field_firstPageMD5 + ' ';
                    } else if (M2 == iHashCode) {
                        this.field_signature = cursor.getString(i16);
                        this.C2 += "field_signature=" + this.field_signature + ' ';
                    } else if (N2 == iHashCode) {
                        this.field_follow_Flag = cursor.getInt(i16);
                        this.C2 += "field_follow_Flag=" + this.field_follow_Flag + ' ';
                    } else if (O2 == iHashCode) {
                        this.field_pyInitial = cursor.getString(i16);
                        this.C2 += "field_pyInitial=" + this.field_pyInitial + ' ';
                    } else if (P2 == iHashCode) {
                        this.field_followTime = cursor.getInt(i16);
                        this.C2 += "field_followTime=" + this.field_followTime + ' ';
                    } else if (Q2 == iHashCode) {
                        this.field_coverImg = cursor.getString(i16);
                        this.C2 += "field_coverImg=" + this.field_coverImg + ' ';
                    } else if (R2 == iHashCode) {
                        this.field_spamStatus = cursor.getInt(i16);
                        this.C2 += "field_spamStatus=" + this.field_spamStatus + ' ';
                    } else if (S2 == iHashCode) {
                        try {
                            byte[] blob = cursor.getBlob(i16);
                            if (blob != null && blob.length > 0) {
                                com.tencent.mm.protobuf.f from = new FinderAuthInfo().parseFrom(blob);
                                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAuthInfo");
                                this.field_authInfo = (FinderAuthInfo) from;
                            }
                        } catch (IOException e17) {
                            m2.e("LocalFinderContact", e17.getMessage(), null);
                        }
                    } else if (T2 == iHashCode) {
                        try {
                            byte[] blob2 = cursor.getBlob(i16);
                            if (blob2 != null && blob2.length > 0) {
                                com.tencent.mm.protobuf.f from2 = new au0().parseFrom(blob2);
                                kotlin.jvm.internal.o.e(from2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderContactExtraInfo");
                                this.field_extInfo = (au0) from2;
                            }
                        } catch (IOException e18) {
                            m2.e("LocalFinderContact", e18.getMessage(), null);
                        }
                    } else if (U2 == iHashCode) {
                        this.field_originalFlag = cursor.getInt(i16);
                        this.C2 += "field_originalFlag=" + this.field_originalFlag + ' ';
                    } else if (f11632v3 == iHashCode) {
                        this.field_coverUrl = cursor.getString(i16);
                        this.C2 += "field_coverUrl=" + this.field_coverUrl + ' ';
                    } else if (f11633w3 == iHashCode) {
                        this.field_coverEntranceFlag = cursor.getInt(i16);
                        this.C2 += "field_coverEntranceFlag=" + this.field_coverEntranceFlag + ' ';
                    } else if (V2 == iHashCode) {
                        try {
                            byte[] blob3 = cursor.getBlob(i16);
                            if (blob3 != null && blob3.length > 0) {
                                com.tencent.mm.protobuf.f from3 = new tf2().parseFrom(blob3);
                                kotlin.jvm.internal.o.e(from3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderOriginalInfo");
                                this.field_originalInfo = (tf2) from3;
                            }
                        } catch (IOException e19) {
                            m2.e("LocalFinderContact", e19.getMessage(), null);
                        }
                    } else if (W2 == iHashCode) {
                        this.field_extFlag = cursor.getInt(i16);
                        this.C2 += "field_extFlag=" + this.field_extFlag + ' ';
                    } else if (X2 == iHashCode) {
                        this.field_updateTime = F0(cursor, i16, str, d4.COL_UPDATETIME);
                        this.C2 += "field_updateTime=" + this.field_updateTime + ' ';
                    } else if (Y2 == iHashCode) {
                        this.field_retryCount = cursor.getInt(i16);
                        this.C2 += "field_retryCount=" + this.field_retryCount + ' ';
                    } else if (Z2 == iHashCode) {
                        this.field_originalEntranceFlag = cursor.getInt(i16);
                        this.C2 += "field_originalEntranceFlag=" + this.field_originalEntranceFlag + ' ';
                    } else if (f11611a3 == iHashCode) {
                        this.field_liveCoverImg = cursor.getString(i16);
                        this.C2 += "field_liveCoverImg=" + this.field_liveCoverImg + ' ';
                    } else if (f11612b3 == iHashCode) {
                        this.field_liveStatus = cursor.getInt(i16);
                        this.C2 += "field_liveStatus=" + this.field_liveStatus + ' ';
                    } else if (f11613c3 == iHashCode) {
                        this.field_liveAnchorStatusFlag = F0(cursor, i16, str, "liveAnchorStatusFlag");
                        this.C2 += "field_liveAnchorStatusFlag=" + this.field_liveAnchorStatusFlag + ' ';
                    } else if (f11614d3 == iHashCode) {
                        this.field_friendFollowCount = cursor.getInt(i16);
                        this.C2 += "field_friendFollowCount=" + this.field_friendFollowCount + ' ';
                    } else if (f11615e3 == iHashCode) {
                        this.field_liveSwitchFlag = F0(cursor, i16, str, "liveSwitchFlag");
                        this.C2 += "field_liveSwitchFlag=" + this.field_liveSwitchFlag + ' ';
                    } else if (f11616f3 == iHashCode) {
                        this.field_liveAlias = cursor.getString(i16);
                        this.C2 += "field_liveAlias=" + this.field_liveAlias + ' ';
                    } else if (f11617g3 == iHashCode) {
                        this.field_rewardTotalAmountInWecoin = F0(cursor, i16, str, "rewardTotalAmountInWecoin");
                        this.C2 += "field_rewardTotalAmountInWecoin=" + this.field_rewardTotalAmountInWecoin + ' ';
                    } else if (f11618h3 == iHashCode) {
                        this.field_personalMsgUpdateTime = F0(cursor, i16, str, "personalMsgUpdateTime");
                        this.C2 += "field_personalMsgUpdateTime=" + this.field_personalMsgUpdateTime + ' ';
                    } else if (f11619i3 == iHashCode) {
                        this.field_v5username = cursor.getString(i16);
                        this.C2 += "field_v5username=" + this.field_v5username + ' ';
                    } else if (f11620j3 == iHashCode) {
                        this.field_vestNickname = cursor.getString(i16);
                        this.C2 += "field_vestNickname=" + this.field_vestNickname + ' ';
                    } else if (f11621k3 == iHashCode) {
                        this.field_feedCount = cursor.getInt(i16);
                        this.C2 += "field_feedCount=" + this.field_feedCount + ' ';
                    } else if (f11622l3 == iHashCode) {
                        this.field_source = cursor.getInt(i16);
                        this.C2 += "field_source=" + this.field_source + ' ';
                    } else if (f11623m3 == iHashCode) {
                        this.field_liveMicSetting = F0(cursor, i16, str, "liveMicSetting");
                        this.C2 += "field_liveMicSetting=" + this.field_liveMicSetting + ' ';
                    } else if (f11624n3 == iHashCode) {
                        this.field_liveMicSettingSwitch = F0(cursor, i16, str, "liveMicSettingSwitch");
                        this.C2 += "field_liveMicSettingSwitch=" + this.field_liveMicSettingSwitch + ' ';
                    } else if (f11625o3 == iHashCode) {
                        try {
                            byte[] blob4 = cursor.getBlob(i16);
                            if (blob4 != null && blob4.length > 0) {
                                com.tencent.mm.protobuf.f from4 = new uf1().parseFrom(blob4);
                                kotlin.jvm.internal.o.e(from4, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveBadgeInfoList");
                                this.field_badgeInfoList = (uf1) from4;
                            }
                        } catch (IOException e26) {
                            m2.e("LocalFinderContact", e26.getMessage(), null);
                        }
                    } else if (f11626p3 == iHashCode) {
                        try {
                            byte[] blob5 = cursor.getBlob(i16);
                            if (blob5 != null && blob5.length > 0) {
                                com.tencent.mm.protobuf.f from5 = new uq5().parseFrom(blob5);
                                kotlin.jvm.internal.o.e(from5, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.SettleToAgencyRelateInfo");
                                this.field_settlementInfo = (uq5) from5;
                            }
                        } catch (IOException e27) {
                            m2.e("LocalFinderContact", e27.getMessage(), null);
                        }
                    } else if (f11627q3 == iHashCode) {
                        try {
                            byte[] blob6 = cursor.getBlob(i16);
                            if (blob6 != null && blob6.length > 0) {
                                com.tencent.mm.protobuf.f from6 = new a6().parseFrom(blob6);
                                kotlin.jvm.internal.o.e(from6, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.AgencyCollaborateInfo");
                                this.field_agencyCollaborateInfo = (a6) from6;
                            }
                        } catch (IOException e28) {
                            m2.e("LocalFinderContact", e28.getMessage(), null);
                        }
                    } else if (f11628r3 == iHashCode) {
                        this.field_user_mode = cursor.getInt(i16);
                        this.C2 += "field_user_mode=" + this.field_feedCount + ' ';
                    } else if (f11629s3 == iHashCode) {
                        try {
                            byte[] blob7 = cursor.getBlob(i16);
                            if (blob7 != null && blob7.length > 0) {
                                com.tencent.mm.protobuf.f from7 = new jr0().parseFrom(blob7);
                                kotlin.jvm.internal.o.e(from7, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderBindInfoList");
                                this.field_bindInfoList = (jr0) from7;
                            }
                        } catch (IOException e29) {
                            m2.e("LocalFinderContact", e29.getMessage(), null);
                        }
                    } else if (f11630t3 == iHashCode) {
                        try {
                            byte[] blob8 = cursor.getBlob(i16);
                            if (blob8 != null && blob8.length > 0) {
                                com.tencent.mm.protobuf.f from8 = new o51().parseFrom(blob8);
                                kotlin.jvm.internal.o.e(from8, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGuestInfo");
                                this.field_guestInfo = (o51) from8;
                            }
                        } catch (IOException e36) {
                            m2.e("LocalFinderContact", e36.getMessage(), null);
                        }
                    } else if (f11636z3 == iHashCode) {
                        try {
                            byte[] blob9 = cursor.getBlob(i16);
                            if (blob9 != null && blob9.length > 0) {
                                com.tencent.mm.protobuf.f from9 = new g71().parseFrom(blob9);
                                kotlin.jvm.internal.o.e(from9, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderJumpInfoList");
                                this.field_jumpInfoList = (g71) from9;
                            }
                        } catch (IOException e37) {
                            m2.e("LocalFinderContact", e37.getMessage(), null);
                        }
                    } else if (f11634x3 == iHashCode) {
                        this.field_rawNickname = cursor.getString(i16);
                        this.C2 += "field_rawNickname=" + this.field_rawNickname + ' ';
                    } else if (f11635y3 == iHashCode) {
                        this.field_rawAvatarUrl = cursor.getString(i16);
                        this.C2 += "field_rawAvatarUrl=" + this.field_rawAvatarUrl + ' ';
                    } else if (f11631u3 == iHashCode) {
                        this.systemRowid = F0(cursor, i16, str, "rowid");
                        this.C2 += "systemRowid=" + this.systemRowid + ' ';
                    }
                }
                if (this.D2.length() > 0) {
                    ah0.v.J(null, new q1(this, e16, length));
                }
            }
        }
    }

    @Override // gl.u3, ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValuesConvertTo = super.convertTo();
        if (contentValuesConvertTo.size() > 0) {
            ah0.v.J(null, new r1(contentValuesConvertTo));
        }
        return contentValuesConvertTo;
    }

    public String getAvatarUrl() {
        String str = this.field_avatarUrl;
        return str == null ? "" : str;
    }

    @Override // gl.u3, ht4.f0
    public ht4.e0 getDBInfo() {
        return E2;
    }

    public String toString() {
        return R0();
    }

    public final s1 y0() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            kotlin.jvm.internal.o.e(objClone, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.api.LocalFinderContact");
            return (s1) objClone;
        } catch (Exception e16) {
            m2.e("LocalFinderContact", "clone Contact error. e: " + e16, null);
            return null;
        }
    }

    public s1() {
        this.f11637x2 = true;
        this.f11638y2 = this.field_follow_Flag;
        this.f11639z2 = this.field_avatarUrl;
        this.C2 = "";
        this.D2 = "";
    }
}
