package cm3;

import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import com.tencent.wcdb.core.Database;
import dz0.w6;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import rg0.j1;
import v55.c1;
import v55.y;
import yq4.e0;
import yq4.e1;
import yq4.h0;
import yq4.n0;

/* loaded from: classes9.dex */
public final class k {
    public k(kotlin.jvm.internal.i iVar) {
    }

    public static i c(k kVar, long j16, long j17, FinderObject finderObject, long j18, n0 n0Var, String str, boolean z16, int i16, Object obj) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        r64.a aVarHb;
        String strD;
        yq4.g gVar;
        n0 n0Var2 = (i16 & 16) != 0 ? null : n0Var;
        String str2 = (i16 & 32) != 0 ? null : str;
        boolean z17 = false;
        boolean z18 = (i16 & 64) != 0 ? false : z16;
        kVar.getClass();
        i iVar = new i();
        if (finderObject != null && (objectDesc = finderObject.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null && (aVarHb = ((w6) ((f5) bv4.n0.c(f5.class))).hb(finderMedia, j18, false)) != null) {
            aVarHb.f342884t += ".ring";
            iVar.f25279d = finderObject;
            iVar.f25278c = j17;
            iVar.f25277b = j16;
            iVar.f25281f = n0Var2;
            iVar.f25280e = str2;
            iVar.f25282g = Math.min(Database.DictDefaultMatchValue, j17 - j16);
            iVar.f25276a = aVarHb;
            c1 c1Var = c1.f378898a;
            y yVar = y.RepairerConfig_VOIP_RingBackAudio_Int;
            if (c1Var.i(yVar, 0) != 0 && c1Var.i(yVar, 0) == 1) {
                z17 = true;
            }
            if (z17) {
                strD = "A2";
            } else {
                strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderRingBackAudioFlag");
                if (strD == null) {
                    strD = "A0";
                }
            }
            aVarHb.f342882r = strD;
            String coverUrl = finderMedia.getCoverUrl();
            boolean z19 = x8.f182599a;
            if (coverUrl == null) {
                coverUrl = "";
            }
            String cover_url_token = finderMedia.getCover_url_token();
            if (cover_url_token == null) {
                cover_url_token = "";
            }
            String strConcat = coverUrl.concat(cover_url_token);
            o.g(strConcat, "<set-?>");
            iVar.f25286k = strConcat;
            iVar.m(true);
            String string = a3.f181960a.getResources().getString(R.string.f27);
            o.f(string, "getString(...)");
            iVar.f25283h = string;
            String string2 = a3.f181960a.getResources().getString(R.string.f28);
            o.f(string2, "getString(...)");
            iVar.f25285j = string2;
            String nickname = finderObject.getNickname();
            if (nickname != null) {
                iVar.f25285j = nickname;
            }
            iVar.f25289n = z18;
            iVar.f25290o = j18;
            String objectNonceId = finderObject.getObjectNonceId();
            if (objectNonceId == null) {
                objectNonceId = "";
            }
            iVar.f25291p = objectNonceId;
            if (n0Var2 != null && (gVar = n0Var2.f438786f) != null) {
                String str3 = gVar.f438736n;
                if (str3 == null) {
                    str3 = "";
                }
                iVar.f25301z = str3;
                String str4 = gVar.f438738p;
                if (str4 == null) {
                    str4 = "";
                }
                iVar.f25296u = str4;
                String str5 = gVar.f438740r;
                iVar.f25297v = str5 != null ? str5 : "";
                iVar.f25298w = gVar.f438739q;
                iVar.f25299x = gVar.f438735m;
                l.E.a(gVar, iVar);
            }
            iVar.f25293r = n0Var2 != null ? n0Var2.f438790m : null;
        }
        return iVar;
    }

    public static /* synthetic */ i h(k kVar, long j16, long j17, n0 n0Var, String str, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            str = null;
        }
        return kVar.g(j16, j17, n0Var, str);
    }

    public final void a(yq4.g gVar, i receiver) {
        o.g(gVar, "<this>");
        o.g(receiver, "receiver");
        String str = gVar.f438732g;
        f0 f0Var = null;
        if (str != null) {
            if (!(str.length() > 0)) {
                str = null;
            }
            if (str != null) {
                receiver.f25285j = str;
                String string = a3.f181960a.getString(R.string.i2u, str);
                o.f(string, "getString(...)");
                receiver.f25283h = string;
                String string2 = a3.f181960a.getString(R.string.f27);
                o.f(string2, "getString(...)");
                receiver.f25284i = string2;
                f0Var = f0.f319900a;
            }
        }
        if (f0Var == null) {
            String string3 = a3.f181960a.getString(R.string.f28);
            o.f(string3, "getString(...)");
            receiver.f25285j = string3;
            String string4 = a3.f181960a.getString(R.string.f27);
            o.f(string4, "getString(...)");
            receiver.f25283h = string4;
            String string5 = a3.f181960a.getString(R.string.f27);
            o.f(string5, "getString(...)");
            receiver.f25284i = string5;
        }
        h0 h0Var = gVar.f438745w;
        if (h0Var != null) {
            String str2 = h0Var.f438753d;
            String str3 = h0Var.f438754e;
            if (str2 == null || str3 == null) {
                return;
            }
            if (str2.length() > 0) {
                if (str3.length() > 0) {
                    receiver.l(str2 + " - " + str3);
                    receiver.f25284i = str2;
                    receiver.f25285j = str3;
                    receiver.f25300y = true;
                }
            }
        }
    }

    public final i b() {
        i iVar = new i();
        r64.a aVar = new r64.a("voip_default_sound", tl3.f0.f365501a.d(tl3.f0.f365505e), "", 0, 0);
        iVar.l(a3.f181960a.getResources().getText(R.string.i2q).toString());
        iVar.f25277b = 0L;
        iVar.f25278c = 4400L;
        iVar.f25282g = 4400L;
        aVar.f342869e = true;
        iVar.f25276a = aVar;
        e1 e1Var = new e1();
        e1Var.f438717d = "phonering.HE";
        iVar.f25293r = e1Var;
        return iVar;
    }

    public final i d(long j16, long j17, yq4.g detail, FinderObject finderObject) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        r64.a aVarHb;
        String strD;
        FinderContact contact;
        o.g(detail, "detail");
        yq4.f fVar = detail.f438729d;
        String headUrl = null;
        if (fVar == null) {
            return null;
        }
        long j18 = fVar.f438718d;
        String str = fVar.f438719e;
        if (str == null) {
            return null;
        }
        i iVar = new i();
        iVar.f25277b = j16;
        iVar.f25278c = j17;
        a(detail, iVar);
        iVar.f25290o = j18;
        iVar.f25291p = str;
        String str2 = detail.f438736n;
        if (str2 == null) {
            str2 = "";
        }
        iVar.f25301z = str2;
        if (finderObject != null && (contact = finderObject.getContact()) != null) {
            headUrl = contact.getHeadUrl();
        }
        if (headUrl == null) {
            headUrl = "";
        }
        iVar.f25295t = headUrl;
        String str3 = detail.f438738p;
        if (str3 == null) {
            str3 = "";
        }
        iVar.f25296u = str3;
        String str4 = detail.f438740r;
        if (str4 == null) {
            str4 = "";
        }
        iVar.f25297v = str4;
        iVar.f25298w = detail.f438739q;
        iVar.f25299x = detail.f438735m;
        r64.a aVar = iVar.f25276a;
        String str5 = "A2";
        if (aVar != null) {
            c1 c1Var = c1.f378898a;
            y yVar = y.RepairerConfig_VOIP_RingBackAudio_Int;
            if (c1Var.i(yVar, 0) != 0 && c1Var.i(yVar, 0) == 1) {
                strD = "A2";
            } else {
                strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderRingBackAudioFlag");
                if (strD == null) {
                    strD = "A0";
                }
            }
            aVar.f342882r = strD;
        }
        iVar.m(true);
        String str6 = detail.f438732g;
        if (str6 != null) {
            String str7 = iVar.f25285j + " \u00b7 " + str6;
            o.g(str7, "<set-?>");
            iVar.f25285j = str7;
        }
        String str8 = detail.f438731f;
        iVar.f25286k = str8 != null ? str8 : "";
        if (finderObject != null && (objectDesc = finderObject.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null && (aVarHb = ((w6) ((f5) bv4.n0.c(f5.class))).hb(finderMedia, j18, false)) != null) {
            aVarHb.f342884t += ".ring";
            c1 c1Var2 = c1.f378898a;
            y yVar2 = y.RepairerConfig_VOIP_RingBackAudio_Int;
            if (!(c1Var2.i(yVar2, 0) != 0 && c1Var2.i(yVar2, 0) == 1)) {
                String strD2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderRingBackAudioFlag");
                str5 = strD2 != null ? strD2 : "A0";
            }
            aVarHb.f342882r = str5;
            iVar.f25276a = aVarHb;
            iVar.f25279d = finderObject;
        }
        return iVar;
    }

    public final i e(yq4.g detail, n0 info) {
        String str;
        String strD;
        o.g(detail, "detail");
        o.g(info, "info");
        yq4.f fVar = detail.f438729d;
        if (fVar == null) {
            return b();
        }
        long j16 = fVar.f438718d;
        if (fVar == null || (str = fVar.f438719e) == null) {
            return b();
        }
        i iVar = new i();
        a(detail, iVar);
        iVar.f25290o = j16;
        iVar.f25291p = str;
        String str2 = detail.f438736n;
        if (str2 == null) {
            str2 = "";
        }
        iVar.f25301z = str2;
        String str3 = detail.f438738p;
        if (str3 == null) {
            str3 = "";
        }
        iVar.f25296u = str3;
        String str4 = detail.f438740r;
        if (str4 == null) {
            str4 = "";
        }
        iVar.f25297v = str4;
        iVar.f25298w = detail.f438739q;
        iVar.f25299x = detail.f438735m;
        r64.a aVar = iVar.f25276a;
        if (aVar != null) {
            c1 c1Var = c1.f378898a;
            y yVar = y.RepairerConfig_VOIP_RingBackAudio_Int;
            boolean z16 = false;
            if (c1Var.i(yVar, 0) != 0 && c1Var.i(yVar, 0) == 1) {
                z16 = true;
            }
            if (z16) {
                strD = "A2";
            } else {
                strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderRingBackAudioFlag");
                if (strD == null) {
                    strD = "A0";
                }
            }
            aVar.f342882r = strD;
        }
        iVar.m(true);
        iVar.f25293r = info.f438790m;
        String str5 = detail.f438731f;
        iVar.f25286k = str5 != null ? str5 : "";
        return iVar;
    }

    public final i f(String json) throws JSONException {
        o.g(json, "json");
        i iVar = new i();
        try {
            JSONObject jSONObject = new JSONObject(json);
            h hVar = i.D;
            r64.a aVar = new r64.a();
            String string = null;
            boolean z16 = false;
            boolean z17 = true;
            try {
            } catch (Exception e16) {
                m2.m("safeGetString", "", e16);
            }
            String string2 = jSONObject.has("mInfo") ? jSONObject.getString("mInfo") : null;
            if (string2 == null) {
                string2 = "";
            }
            iVar.f25276a = hVar.a(aVar, string2);
            long j16 = 0;
            try {
            } catch (Exception e17) {
                m2.m("safeGetInt", "", e17);
            }
            long j17 = jSONObject.has("mStartTime") ? jSONObject.getLong("mStartTime") : 0L;
            iVar.f25277b = j17;
            try {
            } catch (Exception e18) {
                m2.m("safeGetInt", "", e18);
            }
            long j18 = jSONObject.has("mEndTime") ? jSONObject.getLong("mEndTime") : 0L;
            iVar.f25278c = j18;
            try {
            } catch (Exception e19) {
                m2.m("safeGetString", "", e19);
            }
            String string3 = jSONObject.has("mHashCode") ? jSONObject.getString("mHashCode") : null;
            iVar.f25280e = string3;
            try {
            } catch (Exception e26) {
                m2.m("safeGetInt", "", e26);
            }
            long j19 = jSONObject.has("mDuration") ? jSONObject.getLong("mDuration") : 0L;
            iVar.f25282g = j19;
            try {
            } catch (Exception e27) {
                m2.m("safeGetString", "", e27);
            }
            String string4 = jSONObject.has("mShortSongName") ? jSONObject.getString("mShortSongName") : null;
            if (string4 == null) {
                string4 = "";
            }
            iVar.f25284i = string4;
            try {
            } catch (Exception e28) {
                m2.m("safeGetString", "", e28);
            }
            String string5 = jSONObject.has("mSongName") ? jSONObject.getString("mSongName") : null;
            if (string5 == null) {
                string5 = "";
            }
            iVar.f25283h = string5;
            try {
            } catch (Exception e29) {
                m2.m("safeGetString", "", e29);
            }
            String string6 = jSONObject.has("mSingerName") ? jSONObject.getString("mSingerName") : null;
            if (string6 == null) {
                string6 = "";
            }
            iVar.f25285j = string6;
            try {
            } catch (Exception e36) {
                m2.m("safeGetString", "", e36);
            }
            String string7 = jSONObject.has("cover") ? jSONObject.getString("cover") : null;
            if (string7 == null) {
                string7 = "";
            }
            iVar.f25286k = string7;
            try {
            } catch (Exception e37) {
                m2.m("safeGetString", "", e37);
            }
            String string8 = jSONObject.has(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID) ? jSONObject.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID) : null;
            if (string8 == null) {
                string8 = "";
            }
            iVar.f25287l = string8;
            f fVar = g.f25269d;
            try {
            } catch (Exception e38) {
                m2.m("safeGetInt", "", e38);
            }
            int i16 = jSONObject.has("ringtoneSource") ? jSONObject.getInt("ringtoneSource") : 0;
            iVar.f25288m = fVar.a(i16);
            try {
            } catch (Exception e39) {
                m2.m("safeGetInt", "", e39);
            }
            long j26 = jSONObject.has("finderObjectId") ? jSONObject.getLong("finderObjectId") : 0L;
            iVar.f25290o = j26;
            try {
            } catch (Exception e46) {
                m2.m("safeGetString", "", e46);
            }
            String string9 = jSONObject.has("finderNonceId") ? jSONObject.getString("finderNonceId") : null;
            if (string9 == null) {
                string9 = "";
            }
            iVar.f25291p = string9;
            try {
            } catch (Exception e47) {
                m2.m("safeGetInt", "", e47);
            }
            int i17 = jSONObject.has("musicSid") ? jSONObject.getInt("musicSid") : 0;
            iVar.f25292q = i17;
            e1 e1Var = new e1();
            try {
            } catch (Exception e48) {
                m2.m("safeGetString", "", e48);
            }
            String string10 = jSONObject.has("mVibrateInfo") ? jSONObject.getString("mVibrateInfo") : null;
            e1Var.f438717d = string10;
            iVar.f25293r = e1Var;
            try {
            } catch (Exception e49) {
                m2.m("safeGetBoolean", "", e49);
            }
            boolean z18 = jSONObject.has("unAvailable") ? jSONObject.getBoolean("unAvailable") : false;
            iVar.f25289n = z18;
            try {
                if (jSONObject.has("createTime")) {
                    j16 = jSONObject.getLong("createTime");
                }
            } catch (Exception e56) {
                m2.m("safeGetInt", "", e56);
            }
            iVar.f25294s = j16;
            try {
            } catch (Exception e57) {
                m2.m("safeGetString", "", e57);
            }
            String string11 = jSONObject.has("finderAuthorHeadUrl") ? jSONObject.getString("finderAuthorHeadUrl") : null;
            if (string11 == null) {
                string11 = "";
            }
            iVar.f25295t = string11;
            try {
            } catch (Exception e58) {
                m2.m("safeGetString", "", e58);
            }
            String string12 = jSONObject.has("finderAuthIconUrl") ? jSONObject.getString("finderAuthIconUrl") : null;
            if (string12 == null) {
                string12 = "";
            }
            iVar.f25296u = string12;
            try {
            } catch (Exception e59) {
                m2.m("safeGetString", "", e59);
            }
            String string13 = jSONObject.has("finderAuthProfession") ? jSONObject.getString("finderAuthProfession") : null;
            if (string13 == null) {
                string13 = "";
            }
            iVar.f25297v = string13;
            try {
            } catch (Exception e66) {
                m2.m("safeGetInt", "", e66);
            }
            int i18 = jSONObject.has("finderAuthProfessionType") ? jSONObject.getInt("finderAuthProfessionType") : 0;
            iVar.f25298w = i18;
            try {
            } catch (Exception e67) {
                m2.m("safeGetInt", "", e67);
            }
            int i19 = jSONObject.has("authProfessionType") ? jSONObject.getInt("authProfessionType") : 0;
            iVar.f25299x = i19;
            try {
            } catch (Exception e68) {
                m2.m("safeGetString", "", e68);
            }
            String string14 = jSONObject.has("singerFinderUserName") ? jSONObject.getString("singerFinderUserName") : null;
            if (string14 == null) {
                string14 = "";
            }
            iVar.A = string14;
            try {
            } catch (Exception e69) {
                m2.m("safeGetString", "", e69);
            }
            String string15 = jSONObject.has("singerBaikeURL") ? jSONObject.getString("singerBaikeURL") : null;
            if (string15 == null) {
                string15 = "";
            }
            iVar.B = string15;
            try {
                if (jSONObject.has("finderUserName")) {
                    string = jSONObject.getString("finderUserName");
                }
            } catch (Exception e76) {
                m2.m("safeGetString", "", e76);
            }
            if (string == null) {
                string = "";
            }
            iVar.f25301z = string;
            try {
                if (!jSONObject.has("hasBgm")) {
                    z17 = false;
                }
                if (z17) {
                    z16 = jSONObject.getBoolean("hasBgm");
                }
            } catch (Exception e77) {
                m2.m("safeGetBoolean", "", e77);
            }
            iVar.f25300y = z16;
        } catch (Exception unused) {
        }
        return iVar;
    }

    public final i g(long j16, long j17, n0 rawDetail, String str) {
        e0 e0Var;
        String str2;
        LinkedList linkedList;
        o.g(rawDetail, "rawDetail");
        yq4.f0 f0Var = rawDetail.f438785e;
        if (f0Var == null || (e0Var = f0Var.f438720d) == null) {
            return null;
        }
        int i16 = e0Var.f438716d;
        String str3 = "music_ringtone_" + i16;
        String strE = tl3.f0.f365501a.e(i16, str3);
        i iVar = new i();
        iVar.f25276a = new r64.a(str3, strE, f0Var.f438724h, 0, 0);
        iVar.f25277b = j16;
        yq4.f0 f0Var2 = rawDetail.f438785e;
        String str4 = f0Var2 != null ? f0Var2.f438723g : null;
        if (str4 == null) {
            str4 = "";
        }
        iVar.f25286k = str4;
        iVar.f25281f = rawDetail;
        iVar.f25278c = j17;
        iVar.f25280e = str;
        iVar.f25282g = f0Var.f438725i;
        yq4.f0 f0Var3 = rawDetail.f438785e;
        if (f0Var3 == null || (linkedList = f0Var3.f438722f) == null || (str2 = (String) ph5.n0.X(linkedList)) == null) {
            str2 = "";
        }
        iVar.f25285j = str2;
        yq4.f0 f0Var4 = rawDetail.f438785e;
        String str5 = f0Var4 != null ? f0Var4.f438721e : null;
        String str6 = str5 != null ? str5 : "";
        iVar.f25283h = str6;
        iVar.f25284i = str6;
        iVar.f25292q = i16;
        iVar.f25293r = rawDetail.f438790m;
        return iVar;
    }

    public final i i(n0 extRingBackDetail) {
        o.g(extRingBackDetail, "extRingBackDetail");
        int i16 = extRingBackDetail.f438784d;
        if (i16 == 1) {
            i iVarH = h(this, 0L, 0L, extRingBackDetail, null, 8, null);
            if (iVarH == null) {
                return null;
            }
            iVarH.f25281f = extRingBackDetail;
            return iVarH;
        }
        if (i16 != 2) {
            return b();
        }
        yq4.g gVar = extRingBackDetail.f438786f;
        if (gVar == null) {
            return null;
        }
        i iVarE = e(gVar, extRingBackDetail);
        iVarE.f25278c = 0L;
        iVarE.f25277b = 0L;
        iVarE.f25281f = extRingBackDetail;
        iVarE.f25293r = extRingBackDetail.f438790m;
        return iVarE;
    }
}
