package km2;

import ah0.b0;
import ah0.v;
import android.util.Base64;
import b32.g;
import b32.h;
import b32.s1;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.r9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderMediaExtra;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import d05.u;
import dz0.w6;
import fk2.k2;
import im2.s0;
import j42.k;
import j42.q0;
import j42.r;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import nt0.kc;
import nt0.w1;
import oh5.f0;
import oh5.l;
import oh5.n;
import org.json.JSONObject;
import rg0.j1;
import rj2.p;
import to2.c0;
import wq4.a72;
import wq4.az0;
import wq4.c40;
import wq4.dy0;
import wq4.e72;
import wq4.es0;
import wq4.ex0;
import wq4.f71;
import wq4.k04;
import wq4.lv0;
import wq4.my0;
import wq4.nc5;
import wq4.o04;
import wq4.oh2;
import wq4.p14;
import wq4.q04;
import wq4.rr2;
import wq4.sf2;
import wq4.sp0;
import wq4.sw0;
import wq4.td2;
import wq4.tp0;
import wq4.uu0;
import wq4.v04;
import wq4.vt2;
import wq4.wa6;
import wq4.z72;
import wq4.z82;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a */
    public static final b f291479a = new b();

    public final void a(StringBuilder sb6, String str, int i16) {
        String str2 = String.format("<value%d>", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        o.f(str2, "format(...)");
        sb6.append(str2);
        String str3 = String.format("<![CDATA[%s]]>", Arrays.copyOf(new Object[]{str}, 1));
        o.f(str3, "format(...)");
        sb6.append(str3);
        String str4 = String.format("</value%d>", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
        o.f(str4, "format(...)");
        sb6.append(str4);
    }

    public final void b(FinderObjectDesc finderObjectDesc) {
        LinkedList<String> cover_url_word;
        if (finderObjectDesc == null) {
            return;
        }
        finderObjectDesc.setImgFeedBgmInfo(null);
        finderObjectDesc.setFeedBgmInfo(null);
        finderObjectDesc.getMedia().clear();
        finderObjectDesc.setMediaType(0);
        FinderMediaExtra mediaExtra = finderObjectDesc.getMediaExtra();
        if (mediaExtra == null || (cover_url_word = mediaExtra.getCover_url_word()) == null) {
            return;
        }
        cover_url_word.clear();
    }

    public final void c(FinderObjectDesc finderObjectDesc, sw0 sw0Var) {
        if (finderObjectDesc == null) {
            return;
        }
        if (finderObjectDesc.getClient_draft_ext_info() == null) {
            finderObjectDesc.setClient_draft_ext_info(new es0());
        }
        es0 client_draft_ext_info = finderObjectDesc.getClient_draft_ext_info();
        if (client_draft_ext_info == null) {
            return;
        }
        client_draft_ext_info.set(1, sw0Var);
    }

    public final void d(LinkedList jumpInfoList, FinderObject fakeSvrObj) {
        o.g(jumpInfoList, "jumpInfoList");
        o.g(fakeSvrObj, "fakeSvrObj");
        if (jumpInfoList.isEmpty()) {
            fakeSvrObj.setAdFlag(0);
            return;
        }
        Iterator it = jumpInfoList.iterator();
        while (it.hasNext()) {
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) it.next();
            if (finderJumpInfo.getSource() == 0) {
                finderJumpInfo.setSource(1);
            }
        }
        fakeSvrObj.setAdFlag(4);
    }

    public final void e(FinderObject fakeSvrObj, LinkedList jumpInfoList) {
        LinkedList list;
        LinkedList list2;
        o.g(fakeSvrObj, "fakeSvrObj");
        o.g(jumpInfoList, "jumpInfoList");
        tp0 attachmentList = fakeSvrObj.getAttachmentList();
        if (attachmentList != null && (list2 = attachmentList.getList(0)) != null) {
            v.c0(list2, a.f291478d);
        }
        Iterator it = jumpInfoList.iterator();
        while (it.hasNext()) {
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) it.next();
            if (fakeSvrObj.getAttachmentList() == null) {
                tp0 tp0Var = new tp0();
                tp0Var.set(0, new LinkedList());
                fakeSvrObj.setAttachmentList(tp0Var);
            }
            tp0 attachmentList2 = fakeSvrObj.getAttachmentList();
            if (attachmentList2 != null && (list = attachmentList2.getList(0)) != null) {
                sp0 sp0Var = new sp0();
                sp0Var.set(0, 3);
                f71 f71Var = new f71();
                f71Var.set(0, finderJumpInfo);
                sp0Var.set(3, f71Var);
                list.add(sp0Var);
            }
        }
    }

    public final void f(FinderObjectDesc finderObjectDesc, long j16, lv0 lv0Var, LinkedList linkedList, int i16) {
        if (finderObjectDesc == null) {
            return;
        }
        if (finderObjectDesc.getClient_draft_ext_info() == null) {
            finderObjectDesc.setClient_draft_ext_info(new es0());
        }
        es0 client_draft_ext_info = finderObjectDesc.getClient_draft_ext_info();
        if (client_draft_ext_info != null) {
            client_draft_ext_info.set(2, Float.valueOf(j16));
        }
        es0 client_draft_ext_info2 = finderObjectDesc.getClient_draft_ext_info();
        if (client_draft_ext_info2 != null) {
            client_draft_ext_info2.set(3, lv0Var);
        }
        es0 client_draft_ext_info3 = finderObjectDesc.getClient_draft_ext_info();
        if (client_draft_ext_info3 != null) {
            client_draft_ext_info3.set(4, linkedList);
        }
        es0 client_draft_ext_info4 = finderObjectDesc.getClient_draft_ext_info();
        if (client_draft_ext_info4 == null) {
            return;
        }
        client_draft_ext_info4.set(17, Integer.valueOf(i16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(String username, FinderObject finderObject, int i16, ArrayList arrayList, int i17, boolean z16, FinderItem finderItem, LinkedList linkedList, long j16) {
        s1 s1VarB;
        String str;
        String str2;
        String str3;
        String str4;
        FinderContact finderContactI;
        finderObject.setObjectType(i16);
        finderObject.setId(0L);
        finderObject.setUsername(username);
        if (i16 == 6) {
            g gVar = h.f11556a;
            o.g(username, "username");
            s1VarB = new s1();
            s1VarB.field_username = username;
            s1VarB.field_nickname = w1.m();
        } else {
            s1VarB = h.f11556a.b(username);
        }
        if (s1VarB == null || (str = s1VarB.field_nickname) == null) {
            str = "";
        }
        finderObject.setNickname(str);
        finderObject.setCreatetime((int) (kc.a() / 1000));
        if (s1VarB != null) {
            finderContactI = b32.d.i(s1VarB);
        } else {
            FinderContact finderContact = new FinderContact();
            finderContact.setUsername(username);
            if (s1VarB == null || (str2 = s1VarB.field_nickname) == null) {
                str2 = "";
            }
            finderContact.setNickname(str2);
            if (s1VarB == null || (str3 = s1VarB.field_avatarUrl) == null) {
                str3 = "";
            }
            finderContact.setHeadUrl(str3);
            if (s1VarB == null || (str4 = s1VarB.field_signature) == null) {
                str4 = "";
            }
            finderContact.setSignature(str4);
            Object objM = j1.u().d().m(y2.USERINFO_MY_FINDER_LOCAL_COVER_IMG_STRING_SYNC, "");
            o.e(objM, "null cannot be cast to non-null type kotlin.String");
            finderContact.setCoverImgUrl((String) objM);
            finderContactI = finderContact;
        }
        finderObject.setContact(finderContactI);
        FinderContact contact = finderObject.getContact();
        if (contact != null) {
            contact.setOne_time_flag(contact.getOne_time_flag() | 1);
        }
        finderObject.setMentionedUserContact(new LinkedList<>());
        if (a20.f118939a.e() && arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k04 k04Var = (k04) it.next();
                if (k04Var.getInteger(5) != 5) {
                    finderObject.getMentionedUserContact().add(r.h(k04Var));
                }
            }
        }
        if (r.f(s1VarB)) {
            finderObject.setPermissionFlag(131);
        }
        finderObject.setDisplayidDiscarded("");
        finderObject.setRecommendReason("");
        finderObject.setSecondaryShowFlag(1);
        finderObject.setOriginalFlag(i17);
        finderObject.setShowOriginal((j16 & 1) == 1);
        if (((j16 & 2) > 0) != false) {
            if (finderObject.getObject_extend() == null) {
                finderObject.setObject_extend(new zd2());
            }
            zd2 object_extend = finderObject.getObject_extend();
            if (object_extend != null) {
                zd2 object_extend2 = finderObject.getObject_extend();
                object_extend.set(2, Integer.valueOf((object_extend2 != null ? object_extend2.getInteger(2) : 0) | 4));
            }
        }
        d(linkedList, finderObject);
        oh2 oh2Var = new oh2();
        oh2Var.set(4, Integer.valueOf(z16 ? 1 : 0));
        l lVarC3 = ((c0) u.f207372a.e(w6.class).a(c0.class)).C3();
        oh2Var.set(0, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        oh2Var.set(1, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        finderItem.field_postExtraData = oh2Var;
    }

    public final void h(FinderObjectDesc objectDesc, o04 o04Var, oh2 postExtra) {
        LinkedList linkedList;
        wa6 wa6Var;
        LinkedList list;
        o.g(objectDesc, "objectDesc");
        o.g(postExtra, "postExtra");
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((n) a20.Q6).getValue()).p()).intValue() == 0) {
            return;
        }
        q04 q04Var = (o04Var == null || (list = o04Var.getList(0)) == null) ? null : (q04) list.getFirst();
        if (q04Var == null) {
            return;
        }
        if (q04Var.getInteger(2) == 2 || q04Var.getInteger(2) == 4) {
            c40 c40Var = (c40) q04Var.getCustom(21);
            String str = (c40Var == null || (linkedList = c40Var.f396126d) == null || (wa6Var = (wa6) linkedList.getFirst()) == null) ? null : wa6Var.f413244d;
            String string = o04Var.getString(10);
            boolean z16 = true;
            if (string == null || string.length() == 0) {
                string = str == null || str.length() == 0 ? q04Var.getString(0) : str;
            }
            if (string != null && string.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                l lVarC = q04Var.getInteger(2) == 2 ? k.c(string) : k.f(string);
                if (lVarC != null) {
                    float fDoubleValue = (float) ((Number) lVarC.f319907d).doubleValue();
                    float fDoubleValue2 = (float) ((Number) lVarC.f319908e).doubleValue();
                    postExtra.set(3, Float.valueOf(fDoubleValue));
                    postExtra.set(2, Float.valueOf(fDoubleValue2));
                    es0 client_draft_ext_info = objectDesc.getClient_draft_ext_info();
                    if (client_draft_ext_info == null) {
                        client_draft_ext_info = new es0();
                    }
                    client_draft_ext_info.set(13, Float.valueOf(fDoubleValue));
                    client_draft_ext_info.set(12, Float.valueOf(fDoubleValue2));
                    objectDesc.setClient_draft_ext_info(client_draft_ext_info);
                }
            }
            m2.j("Finder.FinderPostDataLogic", "[fillGPSInfo] feedLatitude:" + postExtra.getFloat(3) + " feedLongitude:" + postExtra.getFloat(2) + " mediaPath:" + string + " originFilePath:" + o04Var.getString(10) + " trackPath:" + str + " url:" + q04Var.getString(0), null);
        }
    }

    public final void i(FinderObjectDesc finderObjectDesc, az0 az0Var) {
        if (finderObjectDesc != null) {
            if (az0Var == null) {
                az0Var = new az0();
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONObject jSONObject = new JSONObject();
                k2 k2Var = k2.f230402a;
                FinderFeedReportObject finderFeedReportObject = k2.f230403b;
                jSONObject.put("enterscene", finderFeedReportObject != null ? Integer.valueOf(finderFeedReportObject.getEnterScene()) : null);
                FinderFeedReportObject finderFeedReportObject2 = k2.f230403b;
                jSONObject.put("videosource", finderFeedReportObject2 != null ? Integer.valueOf(finderFeedReportObject2.getVideoSource()) : null);
                FinderFeedReportObject finderFeedReportObject3 = k2.f230403b;
                jSONObject.put("child_enterscene", finderFeedReportObject3 != null ? Integer.valueOf(finderFeedReportObject3.getChildEnterScene()) : null);
                FinderFeedReportObject finderFeedReportObject4 = k2.f230403b;
                jSONObject.put("commentScene", finderFeedReportObject4 != null ? Integer.valueOf(finderFeedReportObject4.getCommentScene()) : null);
                String string = jSONObject.toString();
                o.f(string, "toString(...)");
                Charset charset = wk5.c.f393260a;
                byte[] bytes = string.getBytes(charset);
                o.f(bytes, "getBytes(...)");
                byte[] bArrEncode = Base64.encode(bytes, 2);
                o.f(bArrEncode, "encode(...)");
                String str = new String(bArrEncode, charset);
                az0Var.set(1, str);
                m2.j("Finder.FinderPostDataLogic", "[fillGeneralReportInfo] client_info:" + string + " clientInfoBase64Str:" + str, null);
                Result.m311constructorimpl(f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            finderObjectDesc.setGeneralReportInfo(az0Var);
        }
    }

    public final void j(FinderObject finderObject, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (finderObject.getObject_extend() == null) {
            finderObject.setObject_extend(new zd2());
        }
        zd2 object_extend = finderObject.getObject_extend();
        if (object_extend == null) {
            return;
        }
        object_extend.set(34, str);
    }

    public final void k(FinderObject finderObject) {
        if (finderObject.getObject_extend() == null) {
            finderObject.setObject_extend(new zd2());
        }
        zd2 object_extend = finderObject.getObject_extend();
        if (object_extend == null) {
            return;
        }
        zd2 object_extend2 = finderObject.getObject_extend();
        object_extend.set(2, Integer.valueOf((object_extend2 != null ? object_extend2.getInteger(2) : 0) | 1));
    }

    public final void l(FinderObjectDesc finderObjectDesc, e72 e72Var) {
        if (finderObjectDesc == null) {
            return;
        }
        if (finderObjectDesc.getClient_draft_ext_info() == null) {
            finderObjectDesc.setClient_draft_ext_info(new es0());
        }
        es0 client_draft_ext_info = finderObjectDesc.getClient_draft_ext_info();
        if (client_draft_ext_info == null) {
            return;
        }
        client_draft_ext_info.set(9, e72Var);
    }

    public final void m(FinderObjectDesc finderObjectDesc, z72 z72Var) {
        if (finderObjectDesc == null) {
            return;
        }
        if (finderObjectDesc.getClient_draft_ext_info() == null) {
            finderObjectDesc.setClient_draft_ext_info(new es0());
        }
        es0 client_draft_ext_info = finderObjectDesc.getClient_draft_ext_info();
        if (client_draft_ext_info == null) {
            return;
        }
        client_draft_ext_info.set(7, z72Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(com.tencent.mm.protocal.protobuf.FinderObjectDesc r17, wq4.o04 r18, im2.s0 r19, wq4.td2 r20, wq4.oh2 r21, java.lang.String r22, int r23, wq4.a72 r24, wq4.ex0 r25, java.util.ArrayList r26, wq4.vt2 r27, wq4.uu0 r28, wq4.uu0 r29) {
        /*
            Method dump skipped, instructions count: 575
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: km2.b.n(com.tencent.mm.protocal.protobuf.FinderObjectDesc, wq4.o04, im2.s0, wq4.td2, wq4.oh2, java.lang.String, int, wq4.a72, wq4.ex0, java.util.ArrayList, wq4.vt2, wq4.uu0, wq4.uu0):void");
    }

    public final void o(FinderObjectDesc finderObjectDesc, td2 td2Var, String str, int i16, a72 a72Var, ex0 ex0Var, ArrayList arrayList, vt2 vt2Var, uu0 uu0Var, s0 s0Var) {
        finderObjectDesc.setEvent(td2Var);
        finderObjectDesc.setVideo_tmpl_info(vt2Var);
        FinderMediaExtra mediaExtra = finderObjectDesc.getMediaExtra();
        if (mediaExtra != null) {
            mediaExtra.setCover_url_word(uu0Var != null ? uu0Var.getList(0) : null);
            mediaExtra.setIs_realshoot(s0Var.P);
        }
        finderObjectDesc.setDescription(str);
        finderObjectDesc.setMediaType(i16);
        if (a72Var == null) {
            a72Var = new a72();
        }
        finderObjectDesc.setLocation(a72Var);
        if (ex0Var == null) {
            ex0Var = new ex0();
        }
        finderObjectDesc.setExtReading(ex0Var);
        HashMap map = new HashMap();
        if (a20.f118939a.e() && arrayList != null) {
            LinkedList<z82> linkedList = new LinkedList<>();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                k04 k04Var = (k04) it.next();
                if (k04Var.getInteger(5) != 5) {
                    z82 z82Var = new z82();
                    z82Var.set(0, k04Var.getString(0));
                    z82Var.set(1, Integer.valueOf(k04Var.getInteger(5)));
                    z82Var.set(2, k04Var.getString(2));
                    linkedList.add(z82Var);
                    String string = k04Var.getString(2);
                    if (string == null) {
                        string = "";
                    }
                    map.put(string, k04Var);
                }
            }
            finderObjectDesc.setMentionedUser(linkedList);
        }
        a20 a20Var = a20.f118939a;
        if (a20Var.b1() || a20Var.e()) {
            rr2 rr2Var = new rr2();
            rr2Var.set(0, f291479a.t(str, map));
            finderObjectDesc.setTopic(rr2Var);
        }
        ArrayList arrayList2 = s0Var.E;
        if (arrayList2 != null) {
            finderObjectDesc.getShort_title().clear();
            finderObjectDesc.getShort_title().addAll(arrayList2);
        }
        sf2 sf2Var = s0Var.F;
        if (sf2Var != null) {
            finderObjectDesc.setOriginal_info_desc(sf2Var);
        }
    }

    public final void p(FinderItem finderItem, ArrayList arrayList, s0 s0Var) {
        String string;
        v04 v04VarYa = finderItem.field_postinfo;
        if (v04VarYa == null) {
            v04VarYa = ((p) ((w00.e) n0.c(w00.e.class))).ya();
        }
        v04VarYa.set(6, Long.valueOf(kc.a()));
        if (arrayList != null) {
            v04VarYa.getList(11).clear();
            v04VarYa.getList(11).addAll(arrayList);
        }
        if (!x8.K0(s0Var.f271037m)) {
            nc5 nc5Var = new nc5();
            my0 my0Var = s0Var.f271036l;
            if (my0Var == null || (string = my0Var.getString(0)) == null) {
                string = "";
            }
            nc5Var.set(0, string);
            nc5Var.set(1, s0Var.f271038n);
            nc5Var.set(2, s0Var.f271037m);
            v04VarYa.set(12, nc5Var);
        }
        v04VarYa.set(19, s0Var.f271024J);
        v04VarYa.set(20, s0Var.K);
        v04VarYa.set(18, s0Var.G);
        v04VarYa.set(22, Integer.valueOf(s0Var.M));
        v04VarYa.set(23, s0Var.N);
        v04VarYa.set(24, null);
        v04VarYa.set(25, s0Var.Q);
        v04VarYa.set(27, s0Var.R);
        v04VarYa.set(28, s0Var.S);
        finderItem.setPostInfo(v04VarYa);
    }

    public final void q(FinderObjectDesc finderObjectDesc, p14 p14Var) {
        int i16;
        if (finderObjectDesc == null || p14Var == null) {
            return;
        }
        if (finderObjectDesc.getGeneral_follow_post_info() == null) {
            finderObjectDesc.setGeneral_follow_post_info(new dy0());
        }
        dy0 general_follow_post_info = finderObjectDesc.getGeneral_follow_post_info();
        if (general_follow_post_info != null) {
            general_follow_post_info.set(0, Long.valueOf(p14Var.getLong(0)));
        }
        dy0 general_follow_post_info2 = finderObjectDesc.getGeneral_follow_post_info();
        if (general_follow_post_info2 != null) {
            int integer = p14Var.getInteger(4);
            if (integer != 1) {
                i16 = 3;
                if (integer != 2) {
                    i16 = integer != 3 ? 0 : 2;
                }
            } else {
                i16 = 1;
            }
            general_follow_post_info2.set(1, Integer.valueOf(i16));
        }
        dy0 general_follow_post_info3 = finderObjectDesc.getGeneral_follow_post_info();
        if (general_follow_post_info3 != null) {
            general_follow_post_info3.set(2, Boolean.valueOf(p14Var.getInteger(5) == 0));
        }
        if (finderObjectDesc.getClient_draft_ext_info() == null) {
            finderObjectDesc.setClient_draft_ext_info(new es0());
        }
        if (p14Var.getInteger(4) == 1) {
            es0 client_draft_ext_info = finderObjectDesc.getClient_draft_ext_info();
            if (client_draft_ext_info != null) {
                client_draft_ext_info.set(5, v.t(p14Var.getLong(0)));
            }
            es0 client_draft_ext_info2 = finderObjectDesc.getClient_draft_ext_info();
            if (client_draft_ext_info2 != null) {
                client_draft_ext_info2.set(8, p14Var.getString(6));
            }
        }
        es0 client_draft_ext_info3 = finderObjectDesc.getClient_draft_ext_info();
        if (client_draft_ext_info3 == null) {
            return;
        }
        client_draft_ext_info3.set(6, Integer.valueOf(p14Var.getInteger(5)));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(com.tencent.mm.plugin.finder.storage.FinderItem r5, int r6, java.lang.String r7, im2.s0 r8, com.tencent.mm.protocal.protobuf.FinderObjectDesc r9, wq4.ex0 r10, int r11) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: km2.b.r(com.tencent.mm.plugin.finder.storage.FinderItem, int, java.lang.String, im2.s0, com.tencent.mm.protocal.protobuf.FinderObjectDesc, wq4.ex0, int):void");
    }

    public final FinderItem s(s0 data, boolean z16) {
        FinderItem finderItem;
        uu0 uu0Var;
        e72 e72Var;
        az0 az0Var;
        int i16;
        b bVar;
        FinderObjectDesc objectDesc;
        o.g(data, "data");
        int i17 = data.f271025a;
        String str = data.f271026b;
        o04 o04Var = data.f271027c;
        a72 a72Var = data.f271028d;
        ex0 ex0Var = data.f271029e;
        int i18 = data.f271030f;
        boolean z17 = data.f271031g;
        String str2 = data.f271032h;
        ArrayList arrayList = data.f271033i;
        int i19 = data.f271035k;
        td2 td2Var = data.f271040p;
        sw0 sw0Var = data.f271050z;
        LinkedList linkedList = data.f271042r;
        vt2 vt2Var = data.f271043s;
        long j16 = data.f271046v;
        uu0 uu0Var2 = data.C;
        uu0 uu0Var3 = data.D;
        e72 e72Var2 = data.f271044t;
        boolean z18 = data.f271034j;
        az0 az0Var2 = data.f271045u;
        int i26 = data.f271047w;
        FinderItem finderItem2 = data.f271041q;
        if (finderItem2 == null) {
            FinderItem finderItem3 = new FinderItem();
            FinderObject finderObject = new FinderObject();
            finderObject.setUrlValidDuration(Integer.MAX_VALUE);
            FinderObjectDesc finderObjectDesc = new FinderObjectDesc();
            finderObject.setObjectDesc(finderObjectDesc);
            g(data.f271049y, finderObject, i19, arrayList, i18, z17, finderItem3, linkedList, j16);
            oh2 field_postExtraData = finderItem3.field_postExtraData;
            o.f(field_postExtraData, "field_postExtraData");
            n(finderObjectDesc, o04Var, data, td2Var, field_postExtraData, str, i17, a72Var, ex0Var, arrayList, vt2Var, uu0Var2, uu0Var3);
            if (z18) {
                k(finderObject);
            }
            r(finderItem3, i17, str2, data, finderObjectDesc, ex0Var, 0);
            finderItem3.updateFinderObject(finderObject);
            i(finderObjectDesc, az0Var2);
            c(finderObjectDesc, sw0Var);
            long j17 = data.A;
            lv0 lv0Var = data.B;
            uu0 uu0Var4 = data.C;
            f(finderObjectDesc, j17, lv0Var, uu0Var4 != null ? uu0Var4.getList(1) : null, data.O);
            q(finderObjectDesc, data.G);
            m(finderObjectDesc, data.H);
            l(finderObjectDesc, e72Var2);
            e(finderObject, linkedList);
            p(finderItem3, arrayList, data);
            j(finderObject, data.L);
            oh2 field_postExtraData2 = finderItem3.field_postExtraData;
            o.f(field_postExtraData2, "field_postExtraData");
            h(finderObjectDesc, o04Var, field_postExtraData2);
            LinkedList<q04> list = o04Var != null ? o04Var.getList(0) : null;
            if (list == null) {
                list = new LinkedList<>();
            }
            finderItem3.setMediaExtList(list);
            finderItem3.field_watermarkFlag = i26;
            finderItem3.setPostWaiting();
            m2.j("Finder.FinderPostDataLogic", "finder send post " + b0.g(finderObject), null);
            return finderItem3;
        }
        String str3 = data.f271049y;
        FinderObject field_finderObject = finderItem2.field_finderObject;
        o.f(field_finderObject, "field_finderObject");
        g(str3, field_finderObject, i19, arrayList, i18, z17, finderItem2, linkedList, j16);
        if (finderItem2.field_finderObject.getObjectDesc() == null) {
            finderItem2.field_finderObject.setObjectDesc(new FinderObjectDesc());
        }
        if (o04Var != null) {
            FinderObjectDesc objectDesc2 = finderItem2.field_finderObject.getObjectDesc();
            o.d(objectDesc2);
            oh2 field_postExtraData3 = finderItem2.field_postExtraData;
            o.f(field_postExtraData3, "field_postExtraData");
            e72Var = e72Var2;
            az0Var = az0Var2;
            i16 = i26;
            finderItem = finderItem2;
            n(objectDesc2, o04Var, data, td2Var, field_postExtraData3, str, i17, a72Var, ex0Var, arrayList, vt2Var, uu0Var2, uu0Var3);
            if (z18) {
                FinderObject field_finderObject2 = finderItem.field_finderObject;
                o.f(field_finderObject2, "field_finderObject");
                bVar = this;
                uu0Var = uu0Var2;
                bVar.k(field_finderObject2);
            } else {
                bVar = this;
                uu0Var = uu0Var2;
            }
            LinkedList<q04> list2 = o04Var.getList(0);
            if (list2 == null) {
                list2 = new LinkedList<>();
            }
            finderItem.setMediaExtList(list2);
        } else {
            finderItem = finderItem2;
            uu0Var = uu0Var2;
            e72Var = e72Var2;
            az0Var = az0Var2;
            i16 = i26;
            bVar = this;
            FinderObjectDesc objectDesc3 = finderItem.field_finderObject.getObjectDesc();
            o.d(objectDesc3);
            o(objectDesc3, td2Var, str, i17, a72Var, ex0Var, arrayList, vt2Var, uu0Var, data);
        }
        bVar.i(finderItem.field_finderObject.getObjectDesc(), az0Var);
        bVar.c(finderItem.field_finderObject.getObjectDesc(), sw0Var);
        f(finderItem.field_finderObject.getObjectDesc(), data.A, data.B, uu0Var != null ? uu0Var.getList(1) : null, data.O);
        bVar.q(finderItem.field_finderObject.getObjectDesc(), data.G);
        bVar.m(finderItem.field_finderObject.getObjectDesc(), data.H);
        bVar.l(finderItem.field_finderObject.getObjectDesc(), e72Var);
        FinderObject field_finderObject3 = finderItem.field_finderObject;
        o.f(field_finderObject3, "field_finderObject");
        bVar.e(field_finderObject3, linkedList);
        bVar.p(finderItem, arrayList, data);
        FinderObject field_finderObject4 = finderItem.field_finderObject;
        o.f(field_finderObject4, "field_finderObject");
        bVar.j(field_finderObject4, data.L);
        FinderObject finderObject2 = finderItem.field_finderObject;
        if (finderObject2 != null && (objectDesc = finderObject2.getObjectDesc()) != null) {
            es0 client_draft_ext_info = objectDesc.getClient_draft_ext_info();
            float f16 = client_draft_ext_info != null ? client_draft_ext_info.getFloat(13) : 0.0f;
            es0 client_draft_ext_info2 = objectDesc.getClient_draft_ext_info();
            float f17 = client_draft_ext_info2 != null ? client_draft_ext_info2.getFloat(12) : 0.0f;
            oh2 oh2Var = finderItem.field_postExtraData;
            if (oh2Var != null) {
                oh2Var.set(3, Float.valueOf(f16));
            }
            oh2 oh2Var2 = finderItem.field_postExtraData;
            if (oh2Var2 != null) {
                oh2Var2.set(2, Float.valueOf(f17));
            }
            m2.j("Finder.FinderPostDataLogic", "[fillDraftGPSToPostExtra] feedLatitude:" + f16 + " feedLongitude:" + f17, null);
        }
        if (!z16) {
            r(finderItem, i17, str2, data, finderItem.field_finderObject.getObjectDesc(), ex0Var, 1);
        }
        finderItem.setPostWaiting();
        FinderObject field_finderObject5 = finderItem.field_finderObject;
        o.f(field_finderObject5, "field_finderObject");
        finderItem.setFeedObject(field_finderObject5);
        finderItem.field_watermarkFlag = i16;
        return finderItem;
    }

    public final String t(String curDesc, HashMap atContactMap) {
        int i16;
        String str;
        String str2;
        List list;
        Object obj;
        String str3;
        Object obj2;
        com.tencent.mm.plugin.finder.assist.n0 n0Var;
        r9 r9Var;
        o.g(curDesc, "curDesc");
        o.g(atContactMap, "atContactMap");
        String string = "";
        if (x8.K0(curDesc)) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("");
        List arrayList = new ArrayList();
        Object arrayList2 = new ArrayList();
        a20 a20Var = a20.f118939a;
        if (a20Var.e()) {
            arrayList2 = q0.h(curDesc, atContactMap, false, null).f319908e;
        }
        if (a20Var.b1()) {
            arrayList = q0.g(curDesc, (ArrayList) arrayList2, null);
        }
        sb6.append("<finder>");
        String str4 = "<valuecount>%d</valuecount>";
        if (arrayList.isEmpty() && ((ArrayList) arrayList2).isEmpty()) {
            String str5 = String.format("<valuecount>%d</valuecount>", Arrays.copyOf(new Object[]{1}, 1));
            o.f(str5, "format(...)");
            sb6.append(str5);
            a(sb6, curDesc, 0);
            i16 = 1;
        } else {
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i17 < curDesc.length()) {
                if (arrayList.isEmpty()) {
                    str = string;
                    str2 = str4;
                } else {
                    int size = arrayList.size();
                    str2 = str4;
                    int i26 = 0;
                    while (true) {
                        if (i26 >= size) {
                            str = string;
                            break;
                        }
                        int i27 = size;
                        r9Var = (r9) arrayList.get(i26);
                        str = string;
                        int i28 = r9Var.f97044a - 1;
                        if (i28 == i17) {
                            break;
                        }
                        if (i28 > i17) {
                            break;
                        }
                        i26++;
                        string = str;
                        size = i27;
                    }
                    r9Var = null;
                    if (r9Var != null) {
                        arrayList.remove(r9Var);
                        int i29 = r9Var.f97044a - 1;
                        int i36 = r9Var.f97045b + i29 + 1;
                        if (i29 >= i18) {
                            if (i29 > i18) {
                                String strSubstring = curDesc.substring(i18, i29);
                                o.f(strSubstring, "substring(...)");
                                a(sb6, strSubstring, i19);
                                i19++;
                            }
                            String strSubstring2 = curDesc.substring(i29, i36);
                            o.f(strSubstring2, "substring(...)");
                            String strConcat = strSubstring2.concat("#");
                            String str6 = String.format("<value%d>", Arrays.copyOf(new Object[]{Integer.valueOf(i19)}, 1));
                            o.f(str6, "format(...)");
                            sb6.append(str6);
                            String str7 = String.format("<![CDATA[%s]]>", Arrays.copyOf(new Object[]{strConcat}, 1));
                            o.f(str7, "format(...)");
                            String str8 = String.format("<topic>%s</topic>", Arrays.copyOf(new Object[]{str7}, 1));
                            o.f(str8, "format(...)");
                            sb6.append(str8);
                            String str9 = String.format("</value%d>", Arrays.copyOf(new Object[]{Integer.valueOf(i19)}, 1));
                            o.f(str9, "format(...)");
                            sb6.append(str9);
                            i19++;
                            i17 = i36;
                            i18 = i17;
                            str4 = str2;
                            string = str;
                        } else {
                            m2.e("Finder.FinderPostDataLogic", "topicStart:" + i29 + ", startIndex:" + i18, null);
                        }
                    }
                }
                ArrayList arrayList3 = (ArrayList) arrayList2;
                if (arrayList3.isEmpty()) {
                    list = arrayList;
                    obj = arrayList2;
                } else {
                    int size2 = arrayList3.size();
                    int i37 = 0;
                    while (true) {
                        list = arrayList;
                        if (i37 >= size2) {
                            obj = arrayList2;
                            break;
                        }
                        Object obj3 = arrayList3.get(i37);
                        obj = arrayList2;
                        o.f(obj3, "get(...)");
                        com.tencent.mm.plugin.finder.assist.n0 n0Var2 = (com.tencent.mm.plugin.finder.assist.n0) obj3;
                        int i38 = n0Var2.f96926a;
                        if (i38 == i17) {
                            n0Var = n0Var2;
                            break;
                        }
                        if (i38 > i17) {
                            break;
                        }
                        i37++;
                        arrayList = list;
                        arrayList2 = obj;
                    }
                    n0Var = null;
                    if (n0Var != null) {
                        arrayList3.remove(n0Var);
                        int i39 = n0Var.f96926a;
                        if (i39 >= i18) {
                            if (i39 > i18) {
                                String strSubstring3 = curDesc.substring(i18, i39);
                                o.f(strSubstring3, "substring(...)");
                                a(sb6, strSubstring3, i19);
                                i19++;
                            }
                            i18 = n0Var.f96927b;
                            String strSubstring4 = curDesc.substring(i39, i18);
                            o.f(strSubstring4, "substring(...)");
                            int i46 = i19 + 1;
                            a(sb6, strSubstring4.concat("\u2005"), i19);
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(str);
                            sb7.append(i46 - 1);
                            sb7.append(',');
                            i19 = i46;
                            str4 = str2;
                            arrayList = list;
                            arrayList2 = obj;
                            string = sb7.toString();
                            i17 = i18;
                        } else {
                            str3 = str;
                            obj2 = null;
                            m2.e("Finder.FinderPostDataLogic", "topicStart:" + i39 + ", startIndex:" + i18, null);
                            i17++;
                            string = str3;
                            str4 = str2;
                            arrayList = list;
                            arrayList2 = obj;
                        }
                    }
                }
                str3 = str;
                obj2 = null;
                i17++;
                string = str3;
                str4 = str2;
                arrayList = list;
                arrayList2 = obj;
            }
            String str10 = string;
            String str11 = str4;
            if (i18 < curDesc.length()) {
                String strSubstring5 = curDesc.substring(i18, curDesc.length());
                o.f(strSubstring5, "substring(...)");
                a(sb6, strSubstring5, i19);
                i19++;
            }
            if (!x8.K0(str10)) {
                sb6.append("<style>");
                sb6.append("<at>");
                String strSubstring6 = str10.substring(0, str10.length() - 1);
                o.f(strSubstring6, "substring(...)");
                sb6.append(strSubstring6);
                sb6.append("</at>");
                sb6.append("</style>");
            }
            i16 = 1;
            String str12 = String.format(str11, Arrays.copyOf(new Object[]{Integer.valueOf(i19)}, 1));
            o.f(str12, "format(...)");
            sb6.append(str12);
        }
        String str13 = String.format("<version>%d</version>", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, i16));
        o.f(str13, "format(...)");
        sb6.append(str13);
        sb6.append("</finder>");
        String string2 = sb6.toString();
        o.f(string2, "toString(...)");
        return string2;
    }
}
