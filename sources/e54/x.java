package e54;

import android.database.Cursor;
import android.util.Base64;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.textstatus.ui.z1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import e64.b0;
import e64.o0;
import java.util.HashMap;
import java.util.Map;
import nt0.kc;
import r44.f0;
import r53.b4;
import s44.r1;

/* loaded from: classes10.dex */
public final class x implements b4, j1 {

    /* renamed from: d */
    public static final x f218689d = new x();

    /* renamed from: e */
    public static final int f218690e;

    /* renamed from: f */
    public static final HashMap f218691f;

    /* renamed from: g */
    public static final oh5.g f218692g;

    /* renamed from: h */
    public static final oh5.g f218693h;

    /* renamed from: i */
    public static final oh5.g f218694i;

    /* renamed from: m */
    public static final oh5.g f218695m;

    /* renamed from: n */
    public static final oh5.g f218696n;

    /* renamed from: o */
    public static final oh5.g f218697o;

    static {
        int dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cn);
        int dimensionPixelSize2 = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cq);
        int dimensionPixelSize3 = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cs);
        int dimensionPixelSize4 = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.cz);
        a3.f181960a.getResources().getDimensionPixelSize(R.dimen.d1);
        int dimensionPixelSize5 = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.d7);
        f218690e = dimensionPixelSize5;
        HashMap map = new HashMap();
        map.put(1, Integer.valueOf(dimensionPixelSize3));
        map.put(2, Integer.valueOf(dimensionPixelSize2));
        map.put(3, Integer.valueOf(dimensionPixelSize));
        HashMap map2 = new HashMap();
        map2.put(1, Integer.valueOf(dimensionPixelSize5));
        map2.put(2, Integer.valueOf(dimensionPixelSize4));
        map2.put(3, Integer.valueOf(dimensionPixelSize3));
        f218691f = map2;
        f218692g = oh5.h.a(r.f218683d);
        f218693h = oh5.h.a(u.f218686d);
        f218694i = oh5.h.a(w.f218688d);
        oh5.h.a(t.f218685d);
        f218695m = oh5.h.a(i.f218682d);
        f218696n = oh5.h.a(v.f218687d);
        f218697o = oh5.h.a(s.f218684d);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) throws NumberFormatException {
        j54.a aVarD;
        b64.f fVarR;
        b64.j jVar;
        if (map != null) {
            m2.j("MicroMsg.TextStatus.TextStatusInfoManager", "subtype:" + str + ", values:" + map, null);
            for (Map.Entry entry : map.entrySet()) {
                m2.j("MicroMsg.TextStatus.TextStatusInfoManager", "[onNewXmlReceived] " + ((String) entry.getKey()) + ": value:" + ((String) entry.getValue()), null);
            }
            if (r1.e(str, false) == 2 || str == null) {
                return;
            }
            switch (str.hashCode()) {
                case -1813338250:
                    if (str.equals("textstatuslike")) {
                        String str2 = (String) map.get(".sysmsg.textstatuslike.HashUserName");
                        String str3 = (String) map.get(".sysmsg.textstatuslike.TextStatusID");
                        String str4 = (String) map.get(".sysmsg.textstatuslike.LikeID");
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = (String) map.get(".sysmsg.textstatuslike.Version");
                        int i16 = str5 != null ? Integer.parseInt(str5) : 0;
                        String str6 = (String) map.get(".sysmsg.textstatuslike.LikeCountVersion");
                        int i17 = str6 != null ? Integer.parseInt(str6) : 0;
                        m2.j("MicroMsg.TextStatus.TextStatusInfoManager", "dealTextStatusLike:textStatusId:%s version:%s likeCountVersion:%s likeId:%s hashUserName:%s", Integer.valueOf(i16), Integer.valueOf(i17), str3, str4, str2);
                        if (!(str3 == null || str3.length() == 0)) {
                            if (!(str2 == null || str2.length() == 0)) {
                                j54.a aVarD2 = h54.o.f259209a.d(r44.u.f342024d);
                                String str7 = (String) map.get(".sysmsg.textstatuslike.DeleteFlag");
                                int i18 = str7 != null ? Integer.parseInt(str7) : 0;
                                f0 f0Var = f0.f341985a;
                                b64.g gVarA = f0Var.A(str2, str3);
                                b64.f fVarR2 = aVarD2.r(str3);
                                if (i18 != 1 || gVarA == null) {
                                    if (i18 != 1 && fVarR2 != null) {
                                        if (gVarA == null) {
                                            gVarA = new b64.g();
                                        }
                                        gVarA.field_HashUserName = str2;
                                        gVarA.field_TextStatusId = str3;
                                        String str8 = (String) map.get(".sysmsg.textstatuslike.Type");
                                        gVarA.field_Type = str8 != null ? Integer.parseInt(str8) : 0;
                                        gVarA.field_LikeId = str4;
                                        String str9 = (String) map.get(".sysmsg.textstatuslike.Notify");
                                        gVarA.field_Notify = str9 != null ? Integer.parseInt(str9) : 0;
                                        String str10 = (String) map.get(".sysmsg.textstatuslike.CreateTime");
                                        gVarA.field_CreateTime = str10 != null ? Integer.parseInt(str10) : 0;
                                        gVarA.field_DisplayName = (String) map.get(".sysmsg.textstatuslike.NickName");
                                        gVarA.field_HeadImgUrl = (String) map.get(".sysmsg.textstatuslike.HeadImgUrl");
                                        gVarA.field_Description = fVarR2.field_Description;
                                        gVarA.field_thumbUrl = fVarR2.field_MediaThumbUrl;
                                        Long field_option = fVarR2.field_option;
                                        kotlin.jvm.internal.o.f(field_option, "field_option");
                                        gVarA.field_Option = field_option.longValue();
                                        gVarA.field_TopicInfo = fVarR2.field_TopicInfo;
                                        if (((int) gVarA.systemRowid) == -1) {
                                            f0Var.G(gVarA);
                                            if (gVarA.field_Notify == 1) {
                                                f0Var.h();
                                            }
                                        } else if (i16 == 0 || i16 > gVarA.field_Version) {
                                            gVarA.field_Version = i16;
                                            f0Var.g(gVarA);
                                            if (gVarA.field_Notify == 1) {
                                                f0Var.h();
                                            }
                                        } else {
                                            m2.s("MicroMsg.TextStatus.TextStatusInfoManager", "dealTextStatusLike: likeMsg update. version:%s field_Version:%s", Integer.valueOf(i16), Integer.valueOf(gVarA.field_Version));
                                        }
                                        ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                                        f64.o.f(f64.o.f226133a, ke0.a.g().l(352280) ? 5L : 6L, null, null, 0L, null, 0L, 62, null);
                                    }
                                } else if (i16 == 0 || i16 > gVarA.field_Version) {
                                    gVarA.field_Version = i16;
                                    f0Var.d(gVarA);
                                } else {
                                    m2.s("MicroMsg.TextStatus.TextStatusInfoManager", "dealTextStatusLike: likeMsg delete. version:%s field_Version:%s", Integer.valueOf(i16), Integer.valueOf(gVarA.field_Version));
                                }
                                if (fVarR2 != null) {
                                    if (i17 == 0 || i17 > fVarR2.field_LikeCountVersion) {
                                        fVarR2.field_LikeCount = x8.O((String) map.get(".sysmsg.textstatuslike.LikeCount"), 0);
                                        fVarR2.field_LikeCountVersion = i17;
                                        f0Var.H().f(fVarR2);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    break;
                case -1306850335:
                    if (str.equals("modtextstatus")) {
                        b(map);
                        break;
                    }
                    break;
                case -384935220:
                    if (str.equals("textstatusreference")) {
                        String userName = (String) map.get(".sysmsg.textstatusreference.UserName");
                        String textStatusId = (String) map.get(".sysmsg.textstatusreference.TextStatusID");
                        String str11 = (String) map.get(".sysmsg.textstatusreference.CreateTime");
                        int i19 = str11 != null ? Integer.parseInt(str11) : 0;
                        String str12 = (String) map.get(".sysmsg.textstatusreference.ReferenceCount");
                        int i26 = str12 != null ? Integer.parseInt(str12) : 0;
                        String str13 = (String) map.get(".sysmsg.textstatusreference.ShowType");
                        int i27 = str13 != null ? Integer.parseInt(str13) : 0;
                        if (!(textStatusId == null || textStatusId.length() == 0)) {
                            if (!(userName == null || userName.length() == 0) && (fVarR = (aVarD = h54.o.f259209a.d(r44.u.f342024d)).r(textStatusId)) != null) {
                                b64.k kVarQ = q();
                                kVarQ.getClass();
                                kotlin.jvm.internal.o.g(textStatusId, "textStatusId");
                                kotlin.jvm.internal.o.g(userName, "userName");
                                x8.n(textStatusId);
                                x8.n(userName);
                                Cursor cursorJ = kVarQ.f12827d.j("select rowid, * from TextStatusReference where TextStatusId = ? and UserName = ? ", new String[]{textStatusId, userName});
                                kotlin.jvm.internal.o.f(cursorJ, "rawQuery(...)");
                                if (cursorJ.moveToFirst()) {
                                    jVar = new b64.j();
                                    jVar.convertFrom(cursorJ);
                                } else {
                                    jVar = null;
                                }
                                cursorJ.close();
                                if (jVar == null) {
                                    jVar = new b64.j();
                                }
                                jVar.field_UserName = userName;
                                jVar.field_TextStatusId = textStatusId;
                                jVar.field_CreateTime = i19;
                                jVar.field_ShowType = i27;
                                jVar.field_thumbUrl = fVarR.field_MediaThumbUrl;
                                jVar.field_TopicInfo = fVarR.field_TopicInfo;
                                jVar.field_Description = fVarR.field_Description;
                                if (((int) jVar.systemRowid) == -1) {
                                    q().insert(jVar);
                                } else {
                                    q().update(jVar, new String[0]);
                                }
                                long jT = rg0.j1.u().d().t(y2.USERINFO_TEXT_STATUS_LAST_MARK_READ_TIME_LONG_SYNC, 0L);
                                boolean z16 = z1.f164476d > 0;
                                if (Math.abs(System.currentTimeMillis() - jT) > 0 && !z16) {
                                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                                    ke0.a.g().p(352280, true);
                                }
                                b64.f fVarR3 = aVarD.r(textStatusId);
                                if (fVarR3 != null) {
                                    fVarR3.field_referenceCount = i26;
                                    aVarD.f(fVarR3);
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 1048566785:
                    if (str.equals("textstatusiconconfigrefresh")) {
                        p64.i.a().O(2);
                        break;
                    }
                    break;
                case 1715205664:
                    if (str.equals("textstatuscomment")) {
                        f(map);
                        break;
                    }
                    break;
            }
        }
    }

    public final void b(Map values) throws NumberFormatException {
        kotlin.jvm.internal.o.g(values, "values");
        String str = (String) values.get(".sysmsg.modtextstatus.UserName");
        String str2 = (String) values.get(".sysmsg.modtextstatus.TextStatusID");
        String str3 = (String) values.get(".sysmsg.modtextstatus.TextStatusExtInfo");
        String str4 = (String) values.get(".sysmsg.modtextstatus.ProfileSeq");
        long j16 = str4 != null ? Long.parseLong(str4) : 0L;
        String str5 = (String) values.get(".sysmsg.modtextstatus.PrivateInfoVersion");
        float f16 = 0.0f;
        try {
            String str6 = (String) values.get(".sysmsg.modtextstatus.Scores.ContentScore");
            if (str6 != null) {
                f16 = Float.parseFloat(str6);
            }
        } catch (Exception unused) {
            m2.j("MicroMsg.TextStatus.TextStatusInfoManager", "[dealModTextStatus] 0.0 parse fail, contentScore string = 0.0", null);
        }
        float f17 = f16;
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.TextStatus.TextStatusInfoManager", "dealModTextStatus: userName nil", null);
            return;
        }
        if (str2 == null || str2.length() == 0) {
            m2.j("MicroMsg.TextStatus.TextStatusInfoManager", "dealModTextStatus: delete " + str + ", " + j16, null);
            f0.f341985a.H().l(str);
            return;
        }
        long j17 = str5 == null || str5.length() == 0 ? 0L : Long.parseLong(str5);
        StringBuilder sb6 = new StringBuilder("dealModTextStatus update >> privateInfoVersion:");
        sb6.append(j17);
        sb6.append(", seq:");
        sb6.append(j16);
        sb6.append(", extInfoIsEmpty:");
        sb6.append(str3 == null || str3.length() == 0);
        m2.j("MicroMsg.TextStatus.TextStatusInfoManager", sb6.toString(), null);
        if (str3 != null && str3.length() != 0) {
            z16 = false;
        }
        if (z16) {
            m2.j("MicroMsg.TextStatus.TextStatusInfoManager", "dealModTextStatus: only extinfo but empty", null);
            f0.f341985a.H().l(str);
        } else {
            b0 b0Var = new b0();
            b0Var.parseFrom(Base64.decode(str3, 0));
            r44.b.p(f0.f341985a, str, str2, b0Var, 4, null, j16, f17, null, null, false, o41.a.CTRL_INDEX, null);
        }
    }

    public final void f(Map values) {
        kotlin.jvm.internal.o.g(values, "values");
        if (r1.i()) {
            String str = (String) values.get(".sysmsg.statuscomment.from_username");
            String str2 = (String) values.get(".sysmsg.statuscomment.status_id");
            String str3 = (String) values.get(".sysmsg.statuscomment.comment_id");
            String str4 = (String) values.get(".sysmsg.statuscomment.root_comment_id");
            if (str4 == null) {
                str4 = "";
            }
            String str5 = (String) values.get(".sysmsg.statuscomment.comment_ts_ms");
            long j16 = str5 != null ? Long.parseLong(str5) : 0L;
            int iE = j16 > 0 ? (int) (j16 / 1000) : kc.e();
            String str6 = (String) values.get(".sysmsg.statuscomment.comment_content");
            String str7 = (String) values.get(".sysmsg.statuscomment.operation_type");
            int i16 = str7 != null ? Integer.parseInt(str7) : 0;
            String str8 = (String) values.get(".sysmsg.statuscomment.feed_owner_username");
            String str9 = (String) values.get(".sysmsg.statuscomment.comment_count");
            int i17 = str9 != null ? Integer.parseInt(str9) : 0;
            m2.j("MicroMsg.TextStatus.TextStatusInfoManager", "dealTextStatusComment: fromUserName:" + str + " textStatusId:" + str2 + " commentId:" + str3 + " operationType:" + i16 + " createTime" + iE + ' ', null);
            if (str3 == null || str3.length() == 0) {
                return;
            }
            if (str == null || str.length() == 0) {
                return;
            }
            b64.f fVarR = str2 != null ? h54.o.f259209a.d(r44.u.f342024d).r(str2) : null;
            if (i16 == 2) {
                if (str4.length() == 0) {
                    f0.f341985a.J(str3);
                } else {
                    f0.f341985a.J(str3);
                }
            } else if (i16 != 2 && fVarR != null) {
                b64.d dVar = new b64.d();
                dVar.field_FromUserName = str;
                dVar.field_TextStatusId = str2;
                dVar.field_CreateTime = iE;
                dVar.field_CommentContent = str6;
                dVar.field_CommentId = str3;
                dVar.field_RootCommentId = str4;
                dVar.field_TextStatusOwnerUserName = str8;
                dVar.field_Description = fVarR.field_Description;
                Long field_option = fVarR.field_option;
                kotlin.jvm.internal.o.f(field_option, "field_option");
                dVar.field_Option = field_option.longValue();
                dVar.field_thumbUrl = fVarR.field_MediaThumbUrl;
                dVar.field_TopicInfo = null;
                dVar.field_Read = 0;
                dVar.field_DeleteInMsgList = 0;
                dVar.field_HasBeenDeleted = 0;
                if (!kotlin.jvm.internal.o.b(str, tf1.a.a())) {
                    f0 f0Var = f0.f341985a;
                    f0Var.s(dVar);
                    f0Var.h();
                }
            }
            if (fVarR != null) {
                fVarR.field_CommentCount = i17;
                f0.f341985a.H().f(fVarR);
            }
        }
    }

    public final void l(b64.f fVar, b0 info) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        kotlin.jvm.internal.o.g(info, "info");
        fVar.field_Description = info.f219014J;
        o0 o0Var = info.f219018g;
        fVar.field_IconID = o0Var != null ? o0Var.f219264e : null;
        fVar.field_TopicId = o0Var != null ? o0Var.f219263d : null;
        fVar.field_ClusterId = o0Var != null ? o0Var.f219272p : null;
        fVar.field_MediaType = info.f219017f;
        fVar.field_MediaUrl = info.f219019h;
        fVar.field_MediaAESKey = info.f219020i;
        fVar.field_MediaThumbUrl = info.f219021m;
        fVar.field_MediaThumbAESKey = info.f219022n;
        fVar.field_PoiID = info.f219027s;
        fVar.field_PoiName = info.f219028t;
        fVar.field_Latitude = info.f219016e;
        fVar.field_Longitude = info.f219015d;
        fVar.field_Visibility = info.f219023o;
        fVar.field_ExpireTime = info.f219026r;
        fVar.field_CreateTime = info.f219025q;
        fVar.field_backgroundId = info.f219032x;
        fVar.field_option = Long.valueOf(info.f219029u);
        fVar.field_mediaWidth = info.f219030v;
        fVar.field_mediaHeight = info.f219031w;
        fVar.field_referenceUserName = info.C;
        fVar.field_referenceTextStatusId = info.D;
        fVar.field_duplicateUserName = info.F;
        fVar.field_duplicateTextStatusId = info.G;
        fVar.field_City = info.Q;
        fVar.field_sceneType = info.E;
        o0 o0Var2 = info.f219018g;
        fVar.field_TopicInfo = o0Var2 != null ? o0Var2.toByteArray() : null;
        e64.z zVar = info.K;
        fVar.field_EmojiInfo = zVar != null ? zVar.toByteArray() : null;
        fVar.field_statusExtInfoOriBytes = info.toByteArray();
        fVar.field_HasHb = info.T ? 1 : 0;
    }

    public final c54.a n() {
        return (c54.a) ((oh5.n) f218695m).getValue();
    }

    public final xu4.a0 o() {
        return (xu4.a0) ((oh5.n) f218692g).getValue();
    }

    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
    }

    public final c54.b p() {
        return (c54.b) ((oh5.n) f218697o).getValue();
    }

    public final b64.k q() {
        return (b64.k) ((oh5.n) f218693h).getValue();
    }

    public final c54.d r() {
        return (c54.d) ((oh5.n) f218696n).getValue();
    }

    public final b64.s s() {
        return (b64.s) ((oh5.n) f218694i).getValue();
    }

    public final void t() {
        rg0.j1.u().d().x(y2.USERINFO_TEXT_STATUS_LASTTIME_CONV_UNREAD_INT, Integer.valueOf(c54.a.R0(n(), 0, 1, null)));
    }
}
